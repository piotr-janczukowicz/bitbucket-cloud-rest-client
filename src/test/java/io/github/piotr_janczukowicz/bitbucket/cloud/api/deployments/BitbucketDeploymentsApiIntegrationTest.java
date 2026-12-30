package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class BitbucketDeploymentsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketDeploymentsApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketDeploymentsApi(BitbucketCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<BitbucketDeploymentsApi> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            request.accept(new BitbucketDeploymentsApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void listRepositoryDeployKeys_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedDeployKeys page = BitbucketPaginatedDeployKeysBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedDeployKeys())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/deploy-keys",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketDeployKey> items = call(
                api -> api.listRepositoryDeployKeys("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/deploy-keys");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/deploy-keys", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/deploy-keys");
    }

    @Test
    void listRepositoryDeployKeys_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/repositories/workspace/repo_slug/deploy-keys?page=2";
        final BitbucketPaginatedDeployKeys last = BitbucketPaginatedDeployKeysBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedDeployKeys())
                .next(null)
                .build();
        final BitbucketPaginatedDeployKeys first =
                BitbucketPaginatedDeployKeysBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/deploy-keys",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketDeployKey> items = call(
                api -> api.listRepositoryDeployKeys("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/deploy-keys", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/deploy-keys", "page", "2");
    }

    @Test
    void createRepositoryDeployKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/deploy-keys",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketDeployKey.class, "deploy-key.json")));

        final BitbucketDeployKey result = call(api -> api.createRepositoryDeployKey(
                "workspace", "repo_slug", DeploymentsCatalogFixtures.createRepositoryDeployKeyPayload()));

        assertThat(result).isEqualTo(DeploymentsCatalogFixtures.deployKey());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/deploy-keys");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug/deploy-keys",
                BitbucketApiStubSupport.json(DeploymentsCatalogFixtures.createRepositoryDeployKeyPayload()));
        HTTP.verifyHeader(
                POST, "/2.0/repositories/workspace/repo_slug/deploy-keys", "Content-Type", "application/json");
    }

    @Test
    void createRepositoryDeployKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug/deploy-keys", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketDeploymentsApi, Object> request = api -> api.createRepositoryDeployKey(
                "workspace", "repo_slug", DeploymentsCatalogFixtures.createRepositoryDeployKeyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/deploy-keys");
    }

    @Test
    void getRepositoryDeployKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/deploy-keys/key_id",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketDeployKey.class, "deploy-key.json")));

        final Optional<BitbucketDeployKey> result =
                call(api -> api.getRepositoryDeployKey("workspace", "repo_slug", "key_id"));

        assertThat(result).contains(DeploymentsCatalogFixtures.deployKey());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/deploy-keys/key_id");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/deploy-keys/key_id");
    }

    @Test
    void getRepositoryDeployKey_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/repositories/workspace/repo_slug/deploy-keys/key_id", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketDeployKey> result =
                call(api -> api.getRepositoryDeployKey("workspace", "repo_slug", "key_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/deploy-keys/key_id");
    }

    @Test
    void updateRepositoryDeployKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/deploy-keys/key_id",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketDeployKey.class, "deploy-key.json")));

        final BitbucketDeployKey result = call(api -> api.updateRepositoryDeployKey(
                "workspace", "repo_slug", "key_id", DeploymentsCatalogFixtures.updateRepositoryDeployKeyPayload()));

        assertThat(result).isEqualTo(DeploymentsCatalogFixtures.deployKey());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/deploy-keys/key_id");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/deploy-keys/key_id",
                BitbucketApiStubSupport.json(DeploymentsCatalogFixtures.updateRepositoryDeployKeyPayload()));
        HTTP.verifyHeader(
                PUT, "/2.0/repositories/workspace/repo_slug/deploy-keys/key_id", "Content-Type", "application/json");
    }

    @Test
    void updateRepositoryDeployKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/2.0/repositories/workspace/repo_slug/deploy-keys/key_id", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketDeploymentsApi, Object> request = api -> api.updateRepositoryDeployKey(
                "workspace", "repo_slug", "key_id", DeploymentsCatalogFixtures.updateRepositoryDeployKeyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/deploy-keys/key_id");
    }

    @Test
    void deleteRepositoryDeployKey_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/deploy-keys/key_id",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteRepositoryDeployKey("workspace", "repo_slug", "key_id"));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/deploy-keys/key_id");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug/deploy-keys/key_id");
    }

    @Test
    void deleteRepositoryDeployKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE, "/2.0/repositories/workspace/repo_slug/deploy-keys/key_id", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketDeploymentsApi> request =
                api -> api.deleteRepositoryDeployKey("workspace", "repo_slug", "key_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/deploy-keys/key_id");
    }

    @Test
    void listDeploymentsForRepository_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedDeployments page = BitbucketPaginatedDeploymentsBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedDeployments())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/deployments",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketDeployment> items = call(api ->
                api.listDeploymentsForRepository("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/deployments");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/deployments", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/deployments");
    }

    @Test
    void listDeploymentsForRepository_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/repositories/workspace/repo_slug/deployments?page=2";
        final BitbucketPaginatedDeployments last = BitbucketPaginatedDeploymentsBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedDeployments())
                .next(null)
                .build();
        final BitbucketPaginatedDeployments first =
                BitbucketPaginatedDeploymentsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/deployments",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketDeployment> items = call(api ->
                api.listDeploymentsForRepository("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/deployments", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/deployments", "page", "2");
    }

    @Test
    void getDeploymentForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/deployments/deployment_uuid",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketDeployment.class, "deployment.json")));

        final Optional<BitbucketDeployment> result =
                call(api -> api.getDeploymentForRepository("workspace", "repo_slug", "deployment_uuid"));

        assertThat(result).contains(DeploymentsCatalogFixtures.deployment());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/deployments/deployment_uuid");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/deployments/deployment_uuid");
    }

    @Test
    void getDeploymentForRepository_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/deployments/deployment_uuid",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketDeployment> result =
                call(api -> api.getDeploymentForRepository("workspace", "repo_slug", "deployment_uuid"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/deployments/deployment_uuid");
    }

    @Test
    void listEnvironmentsForRepository_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedEnvironments page = BitbucketPaginatedEnvironmentsBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedEnvironments())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/environments",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketDeploymentEnvironment> items = call(api ->
                api.listEnvironmentsForRepository("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/environments");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/environments", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/environments");
    }

    @Test
    void listEnvironmentsForRepository_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/repositories/workspace/repo_slug/environments?page=2";
        final BitbucketPaginatedEnvironments last = BitbucketPaginatedEnvironmentsBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedEnvironments())
                .next(null)
                .build();
        final BitbucketPaginatedEnvironments first =
                BitbucketPaginatedEnvironmentsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/environments",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketDeploymentEnvironment> items = call(api ->
                api.listEnvironmentsForRepository("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/environments", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/environments", "page", "2");
    }

    @Test
    void createEnvironment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/environments",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketDeploymentEnvironment.class, "deployment-environment.json")));

        final BitbucketDeploymentEnvironment result = call(api ->
                api.createEnvironment("workspace", "repo_slug", DeploymentsCatalogFixtures.createEnvironmentPayload()));

        assertThat(result).isEqualTo(DeploymentsCatalogFixtures.deploymentEnvironment());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/environments");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug/environments",
                BitbucketApiStubSupport.json(DeploymentsCatalogFixtures.createEnvironmentPayload()));
        HTTP.verifyHeader(
                POST, "/2.0/repositories/workspace/repo_slug/environments", "Content-Type", "application/json");
    }

    @Test
    void createEnvironment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug/environments", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketDeploymentsApi, Object> request = api ->
                api.createEnvironment("workspace", "repo_slug", DeploymentsCatalogFixtures.createEnvironmentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/environments");
    }

    @Test
    void getEnvironmentForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/environments/environment_uuid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketDeploymentEnvironment.class, "deployment-environment.json")));

        final Optional<BitbucketDeploymentEnvironment> result =
                call(api -> api.getEnvironmentForRepository("workspace", "repo_slug", "environment_uuid"));

        assertThat(result).contains(DeploymentsCatalogFixtures.deploymentEnvironment());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/environments/environment_uuid");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/environments/environment_uuid");
    }

    @Test
    void getEnvironmentForRepository_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/environments/environment_uuid",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketDeploymentEnvironment> result =
                call(api -> api.getEnvironmentForRepository("workspace", "repo_slug", "environment_uuid"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/environments/environment_uuid");
    }

    @Test
    void deleteEnvironmentForRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/environments/environment_uuid",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteEnvironmentForRepository("workspace", "repo_slug", "environment_uuid"));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/environments/environment_uuid");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug/environments/environment_uuid");
    }

    @Test
    void deleteEnvironmentForRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/environments/environment_uuid",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketDeploymentsApi> request =
                api -> api.deleteEnvironmentForRepository("workspace", "repo_slug", "environment_uuid");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/environments/environment_uuid");
    }

    @Test
    void updateEnvironmentForRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/environments/environment_uuid/changes",
                BitbucketApiStubSupport.noContent());

        run(api -> api.updateEnvironmentForRepository("workspace", "repo_slug", "environment_uuid"));

        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/environments/environment_uuid/changes");
        HTTP.verifyAbsentBody(POST, "/2.0/repositories/workspace/repo_slug/environments/environment_uuid/changes");
    }

    @Test
    void updateEnvironmentForRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/environments/environment_uuid/changes",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketDeploymentsApi> request =
                api -> api.updateEnvironmentForRepository("workspace", "repo_slug", "environment_uuid");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/environments/environment_uuid/changes");
    }

    @Test
    void listProjectDeployKeys_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedProjectDeployKeys page = BitbucketPaginatedProjectDeployKeysBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedProjectDeployKeys())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects/project_key/deploy-keys",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketProjectDeployKey> items = call(
                api -> api.listProjectDeployKeys("workspace", "project_key").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/projects/project_key/deploy-keys");
        HTTP.verifyQueryParam(GET, "/2.0/workspaces/workspace/projects/project_key/deploy-keys", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/projects/project_key/deploy-keys");
    }

    @Test
    void listProjectDeployKeys_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/workspaces/workspace/projects/project_key/deploy-keys?page=2";
        final BitbucketPaginatedProjectDeployKeys last = BitbucketPaginatedProjectDeployKeysBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedProjectDeployKeys())
                .next(null)
                .build();
        final BitbucketPaginatedProjectDeployKeys first = BitbucketPaginatedProjectDeployKeysBuilder.builder(last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects/project_key/deploy-keys",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketProjectDeployKey> items = call(
                api -> api.listProjectDeployKeys("workspace", "project_key").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/projects/project_key/deploy-keys", 2);
        HTTP.verifyQueryParam(GET, "/2.0/workspaces/workspace/projects/project_key/deploy-keys", "page", "2");
    }

    @Test
    void createProjectDeployKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/workspaces/workspace/projects/project_key/deploy-keys",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketProjectDeployKey.class, "project-deploy-key.json")));

        final BitbucketProjectDeployKey result = call(api -> api.createProjectDeployKey(
                "workspace", "project_key", DeploymentsCatalogFixtures.createProjectDeployKeyPayload()));

        assertThat(result).isEqualTo(DeploymentsCatalogFixtures.projectDeployKey());
        HTTP.verifyRequested(POST, "/2.0/workspaces/workspace/projects/project_key/deploy-keys");
        HTTP.verifyBody(
                POST,
                "/2.0/workspaces/workspace/projects/project_key/deploy-keys",
                BitbucketApiStubSupport.json(DeploymentsCatalogFixtures.createProjectDeployKeyPayload()));
        HTTP.verifyHeader(
                POST, "/2.0/workspaces/workspace/projects/project_key/deploy-keys", "Content-Type", "application/json");
    }

    @Test
    void createProjectDeployKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/2.0/workspaces/workspace/projects/project_key/deploy-keys", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketDeploymentsApi, Object> request = api -> api.createProjectDeployKey(
                "workspace", "project_key", DeploymentsCatalogFixtures.createProjectDeployKeyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/workspaces/workspace/projects/project_key/deploy-keys");
    }

    @Test
    void getProjectDeployKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects/project_key/deploy-keys/key_id",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketProjectDeployKey.class, "project-deploy-key.json")));

        final Optional<BitbucketProjectDeployKey> result =
                call(api -> api.getProjectDeployKey("workspace", "project_key", "key_id"));

        assertThat(result).contains(DeploymentsCatalogFixtures.projectDeployKey());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/projects/project_key/deploy-keys/key_id");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/projects/project_key/deploy-keys/key_id");
    }

    @Test
    void getProjectDeployKey_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects/project_key/deploy-keys/key_id",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketProjectDeployKey> result =
                call(api -> api.getProjectDeployKey("workspace", "project_key", "key_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/projects/project_key/deploy-keys/key_id");
    }

    @Test
    void deleteProjectDeployKey_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/workspaces/workspace/projects/project_key/deploy-keys/key_id",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteProjectDeployKey("workspace", "project_key", "key_id"));

        HTTP.verifyRequested(DELETE, "/2.0/workspaces/workspace/projects/project_key/deploy-keys/key_id");
        HTTP.verifyAbsentBody(DELETE, "/2.0/workspaces/workspace/projects/project_key/deploy-keys/key_id");
    }

    @Test
    void deleteProjectDeployKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/workspaces/workspace/projects/project_key/deploy-keys/key_id",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketDeploymentsApi> request =
                api -> api.deleteProjectDeployKey("workspace", "project_key", "key_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/workspaces/workspace/projects/project_key/deploy-keys/key_id");
    }
}
