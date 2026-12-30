package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipeline;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineVariable;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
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
class BitbucketPipelinesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketPipelinesApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketPipelinesApi(BitbucketCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<BitbucketPipelinesApi> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            request.accept(new BitbucketPipelinesApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void listDeploymentVariables_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedDeploymentVariables page = BitbucketPaginatedDeploymentVariablesBuilder.builder(
                        PipelinesCatalogFixtures.paginatedDeploymentVariables())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketDeploymentVariable> items =
                call(api -> api.listDeploymentVariables("workspace", "repo_slug", "environment_uuid")
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(
                GET,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables");
        HTTP.verifyQueryParam(
                GET,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables",
                "pagelen",
                "100");
        HTTP.verifyAbsentBody(
                GET,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables");
    }

    @Test
    void listDeploymentVariables_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables?page=2";
        final BitbucketPaginatedDeploymentVariables last = BitbucketPaginatedDeploymentVariablesBuilder.builder(
                        PipelinesCatalogFixtures.paginatedDeploymentVariables())
                .next(null)
                .build();
        final BitbucketPaginatedDeploymentVariables first = BitbucketPaginatedDeploymentVariablesBuilder.builder(last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketDeploymentVariable> items =
                call(api -> api.listDeploymentVariables("workspace", "repo_slug", "environment_uuid")
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(
                GET,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables",
                2);
        HTTP.verifyQueryParam(
                GET,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables",
                "page",
                "2");
    }

    @Test
    void createDeploymentVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketDeploymentVariable.class, "deployment-variable.json")));

        final BitbucketDeploymentVariable result = call(api -> api.createDeploymentVariable(
                "workspace",
                "repo_slug",
                "environment_uuid",
                PipelinesCatalogFixtures.createDeploymentVariablePayload()));

        assertThat(result).isEqualTo(PipelinesCatalogFixtures.deploymentVariable());
        HTTP.verifyRequested(
                POST,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.createDeploymentVariablePayload()));
        HTTP.verifyHeader(
                POST,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables",
                "Content-Type",
                "application/json");
    }

    @Test
    void createDeploymentVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.createDeploymentVariable(
                "workspace",
                "repo_slug",
                "environment_uuid",
                PipelinesCatalogFixtures.createDeploymentVariablePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(
                POST,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables");
    }

    @Test
    void updateDeploymentVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables/variable_uuid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketDeploymentVariable.class, "deployment-variable.json")));

        final BitbucketDeploymentVariable result = call(api -> api.updateDeploymentVariable(
                "workspace",
                "repo_slug",
                "environment_uuid",
                "variable_uuid",
                PipelinesCatalogFixtures.updateDeploymentVariablePayload()));

        assertThat(result).isEqualTo(PipelinesCatalogFixtures.deploymentVariable());
        HTTP.verifyRequested(
                PUT,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables/variable_uuid");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables/variable_uuid",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.updateDeploymentVariablePayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables/variable_uuid",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateDeploymentVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables/variable_uuid",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.updateDeploymentVariable(
                "workspace",
                "repo_slug",
                "environment_uuid",
                "variable_uuid",
                PipelinesCatalogFixtures.updateDeploymentVariablePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables/variable_uuid");
    }

    @Test
    void deleteDeploymentVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables/variable_uuid",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteDeploymentVariable("workspace", "repo_slug", "environment_uuid", "variable_uuid"));

        HTTP.verifyRequested(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables/variable_uuid");
        HTTP.verifyAbsentBody(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables/variable_uuid");
    }

    @Test
    void deleteDeploymentVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables/variable_uuid",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPipelinesApi> request =
                api -> api.deleteDeploymentVariable("workspace", "repo_slug", "environment_uuid", "variable_uuid");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables/variable_uuid");
    }

    @Test
    void listPipelinesForRepository_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedPipelines page = BitbucketPaginatedPipelinesBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelines())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketPipeline> items = call(
                api -> api.listPipelinesForRepository("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pipelines", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pipelines", "creator.uuid");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pipelines", "target.ref_type");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pipelines", "target.ref_name");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pipelines", "target.branch");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pipelines", "target.commit.hash");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pipelines", "target.selector.pattern");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pipelines", "target.selector.type");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pipelines", "created_on");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pipelines", "trigger_type");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pipelines", "status");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pipelines", "sort");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pipelines", "page");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pipelines");
    }

    @Test
    void listPipelinesForRepository_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/repositories/workspace/repo_slug/pipelines?page=2";
        final BitbucketPaginatedPipelines last = BitbucketPaginatedPipelinesBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelines())
                .next(null)
                .build();
        final BitbucketPaginatedPipelines first =
                BitbucketPaginatedPipelinesBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketPipeline> items = call(
                api -> api.listPipelinesForRepository("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pipelines", "page", "2");
    }

    @Test
    void createPipelineForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketPipeline.class, "pipeline.json")));

        final BitbucketPipeline result = call(api -> api.createPipelineForRepository(
                "workspace", "repo_slug", PipelinesCatalogFixtures.createPipelineForRepositoryPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pipeline());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pipelines");
        HTTP.verifyNoQueryParam(POST, "/2.0/repositories/workspace/repo_slug/pipelines", "merge_defaults");
        HTTP.verifyNoQueryParam(POST, "/2.0/repositories/workspace/repo_slug/pipelines", "target_branch_to_create");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.createPipelineForRepositoryPayload()));
        HTTP.verifyHeader(POST, "/2.0/repositories/workspace/repo_slug/pipelines", "Content-Type", "application/json");
    }

    @Test
    void createPipelineForRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug/pipelines", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.createPipelineForRepository(
                "workspace", "repo_slug", PipelinesCatalogFixtures.createPipelineForRepositoryPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pipelines");
    }

    @Test
    void listRepositoryPipelineCaches_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedPipelineCaches page = BitbucketPaginatedPipelineCachesBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelineCaches())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/caches",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketPipelineCache> items = call(api ->
                api.listRepositoryPipelineCaches("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines-config/caches");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pipelines-config/caches", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pipelines-config/caches");
    }

    @Test
    void listRepositoryPipelineCaches_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/pipelines-config/caches?page=2";
        final BitbucketPaginatedPipelineCaches last = BitbucketPaginatedPipelineCachesBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelineCaches())
                .next(null)
                .build();
        final BitbucketPaginatedPipelineCaches first =
                BitbucketPaginatedPipelineCachesBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/caches",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketPipelineCache> items = call(api ->
                api.listRepositoryPipelineCaches("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines-config/caches", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pipelines-config/caches", "page", "2");
    }

    @Test
    void deleteRepositoryPipelineCaches_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/caches",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteRepositoryPipelineCaches(
                "workspace", "repo_slug", BitbucketDeleteRepositoryPipelineCachesFilter.of("name")));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/pipelines-config/caches");
        HTTP.verifyQueryParam(DELETE, "/2.0/repositories/workspace/repo_slug/pipelines-config/caches", "name", "name");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug/pipelines-config/caches");
    }

    @Test
    void deleteRepositoryPipelineCaches_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/caches",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPipelinesApi> request = api -> api.deleteRepositoryPipelineCaches(
                "workspace", "repo_slug", BitbucketDeleteRepositoryPipelineCachesFilter.of("name"));

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/pipelines-config/caches");
    }

    @Test
    void deleteRepositoryPipelineCache_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/caches/cache_uuid",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteRepositoryPipelineCache("workspace", "repo_slug", "cache_uuid"));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/pipelines-config/caches/cache_uuid");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug/pipelines-config/caches/cache_uuid");
    }

    @Test
    void deleteRepositoryPipelineCache_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/caches/cache_uuid",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPipelinesApi> request =
                api -> api.deleteRepositoryPipelineCache("workspace", "repo_slug", "cache_uuid");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/pipelines-config/caches/cache_uuid");
    }

    @Test
    void getRepositoryPipelineCacheContentUri_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/caches/cache_uuid/content-uri",
                BitbucketApiStubSupport.okJson(FileUtils.readString(
                        BitbucketPipelineCacheContentUri.class, "pipeline-cache-content-uri.json")));

        final Optional<BitbucketPipelineCacheContentUri> result =
                call(api -> api.getRepositoryPipelineCacheContentUri("workspace", "repo_slug", "cache_uuid"));

        assertThat(result).contains(PipelinesCatalogFixtures.pipelineCacheContentUri());
        HTTP.verifyRequested(
                GET, "/2.0/repositories/workspace/repo_slug/pipelines-config/caches/cache_uuid/content-uri");
        HTTP.verifyAbsentBody(
                GET, "/2.0/repositories/workspace/repo_slug/pipelines-config/caches/cache_uuid/content-uri");
    }

    @Test
    void getRepositoryPipelineCacheContentUri_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/caches/cache_uuid/content-uri",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketPipelineCacheContentUri> result =
                call(api -> api.getRepositoryPipelineCacheContentUri("workspace", "repo_slug", "cache_uuid"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/2.0/repositories/workspace/repo_slug/pipelines-config/caches/cache_uuid/content-uri");
    }

    @Test
    void listRepositoryRunners_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedPipelineRunners page = BitbucketPaginatedPipelineRunnersBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelineRunners())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/runners",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketPipelineRunner> items =
                call(api -> api.listRepositoryRunners("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines-config/runners");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pipelines-config/runners", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pipelines-config/runners");
    }

    @Test
    void listRepositoryRunners_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/pipelines-config/runners?page=2";
        final BitbucketPaginatedPipelineRunners last = BitbucketPaginatedPipelineRunnersBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelineRunners())
                .next(null)
                .build();
        final BitbucketPaginatedPipelineRunners first = BitbucketPaginatedPipelineRunnersBuilder.builder(last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/runners",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketPipelineRunner> items =
                call(api -> api.listRepositoryRunners("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines-config/runners", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pipelines-config/runners", "page", "2");
    }

    @Test
    void createRepositoryRunner_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/runners",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineRunner.class, "pipeline-runner.json")));

        final BitbucketPipelineRunner result = call(api -> api.createRepositoryRunner(
                "workspace", "repo_slug", PipelinesCatalogFixtures.createRepositoryRunnerPayload()));

        assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelineRunner());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pipelines-config/runners");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/runners",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.createRepositoryRunnerPayload()));
        HTTP.verifyHeader(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/runners",
                "Content-Type",
                "application/json");
    }

    @Test
    void createRepositoryRunner_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/runners",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.createRepositoryRunner(
                "workspace", "repo_slug", PipelinesCatalogFixtures.createRepositoryRunnerPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pipelines-config/runners");
    }

    @Test
    void getRepositoryRunner_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/runners/runner_uuid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineRunner.class, "pipeline-runner.json")));

        final Optional<BitbucketPipelineRunner> result =
                call(api -> api.getRepositoryRunner("workspace", "repo_slug", "runner_uuid"));

        assertThat(result).contains(PipelinesCatalogFixtures.pipelineRunner());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines-config/runners/runner_uuid");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pipelines-config/runners/runner_uuid");
    }

    @Test
    void getRepositoryRunner_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/runners/runner_uuid",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketPipelineRunner> result =
                call(api -> api.getRepositoryRunner("workspace", "repo_slug", "runner_uuid"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines-config/runners/runner_uuid");
    }

    @Test
    void updateRepositoryRunner_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/runners/runner_uuid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineRunner.class, "pipeline-runner.json")));

        final BitbucketPipelineRunner result = call(api -> api.updateRepositoryRunner(
                "workspace", "repo_slug", "runner_uuid", PipelinesCatalogFixtures.updateRepositoryRunnerPayload()));

        assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelineRunner());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/pipelines-config/runners/runner_uuid");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/runners/runner_uuid",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.updateRepositoryRunnerPayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/runners/runner_uuid",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateRepositoryRunner_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/runners/runner_uuid",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.updateRepositoryRunner(
                "workspace", "repo_slug", "runner_uuid", PipelinesCatalogFixtures.updateRepositoryRunnerPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/pipelines-config/runners/runner_uuid");
    }

    @Test
    void deleteRepositoryRunner_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/runners/runner_uuid",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteRepositoryRunner("workspace", "repo_slug", "runner_uuid"));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/pipelines-config/runners/runner_uuid");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug/pipelines-config/runners/runner_uuid");
    }

    @Test
    void deleteRepositoryRunner_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pipelines-config/runners/runner_uuid",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPipelinesApi> request =
                api -> api.deleteRepositoryRunner("workspace", "repo_slug", "runner_uuid");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/pipelines-config/runners/runner_uuid");
    }

    @Test
    void getPipelineForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketPipeline.class, "pipeline.json")));

        final Optional<BitbucketPipeline> result =
                call(api -> api.getPipelineForRepository("workspace", "repo_slug", "pipeline_uuid"));

        assertThat(result).contains(CommonCatalogFixtures.pipeline());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid");
    }

    @Test
    void getPipelineForRepository_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketPipeline> result =
                call(api -> api.getPipelineForRepository("workspace", "repo_slug", "pipeline_uuid"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid");
    }

    @Test
    void listPipelineStepsForRepository_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedPipelineSteps page = BitbucketPaginatedPipelineStepsBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelineSteps())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketPipelineStep> items =
                call(api -> api.listPipelineStepsForRepository("workspace", "repo_slug", "pipeline_uuid")
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps");
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps");
    }

    @Test
    void listPipelineStepsForRepository_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps?page=2";
        final BitbucketPaginatedPipelineSteps last = BitbucketPaginatedPipelineStepsBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelineSteps())
                .next(null)
                .build();
        final BitbucketPaginatedPipelineSteps first =
                BitbucketPaginatedPipelineStepsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketPipelineStep> items =
                call(api -> api.listPipelineStepsForRepository("workspace", "repo_slug", "pipeline_uuid")
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps", "page", "2");
    }

    @Test
    void getPipelineStepForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineStep.class, "pipeline-step.json")));

        final Optional<BitbucketPipelineStep> result =
                call(api -> api.getPipelineStepForRepository("workspace", "repo_slug", "pipeline_uuid", "step_uuid"));

        assertThat(result).contains(PipelinesCatalogFixtures.pipelineStep());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid");
    }

    @Test
    void getPipelineStepForRepository_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketPipelineStep> result =
                call(api -> api.getPipelineStepForRepository("workspace", "repo_slug", "pipeline_uuid", "step_uuid"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid");
    }

    @Test
    void getPipelineStepLogForRepository_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/log",
                BitbucketApiStubSupport.okJson("echo hi"));

        final String text = call(
                api -> api.getPipelineStepLogForRepository("workspace", "repo_slug", "pipeline_uuid", "step_uuid"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/log");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/log");
        HTTP.verifyHeader(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/log",
                "Accept",
                "text/plain, */*;q=0.1");
    }

    @Test
    void getPipelineContainerLog_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/logs/log_uuid",
                BitbucketApiStubSupport.okJson("echo hi"));

        final String text = call(
                api -> api.getPipelineContainerLog("workspace", "repo_slug", "pipeline_uuid", "step_uuid", "log_uuid"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(
                GET, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/logs/log_uuid");
        HTTP.verifyAbsentBody(
                GET, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/logs/log_uuid");
        HTTP.verifyHeader(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/logs/log_uuid",
                "Accept",
                "text/plain, */*;q=0.1");
    }

    @Test
    void startPipelineStepForRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/start",
                BitbucketApiStubSupport.noContent());

        run(api -> api.startPipelineStepForRepository("workspace", "repo_slug", "pipeline_uuid", "step_uuid"));

        HTTP.verifyRequested(
                POST, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/start");
        HTTP.verifyAbsentBody(
                POST, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/start");
    }

    @Test
    void startPipelineStepForRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/start",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPipelinesApi> request =
                api -> api.startPipelineStepForRepository("workspace", "repo_slug", "pipeline_uuid", "step_uuid");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/start");
    }

    @Test
    void getPipelineTestReports_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/test_reports",
                BitbucketApiStubSupport.okJson("echo hi"));

        final String text =
                call(api -> api.getPipelineTestReports("workspace", "repo_slug", "pipeline_uuid", "step_uuid"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(
                GET, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/test_reports");
        HTTP.verifyAbsentBody(
                GET, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/test_reports");
        HTTP.verifyHeader(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/test_reports",
                "Accept",
                "application/json, */*;q=0.1");
    }

    @Test
    void getPipelineTestReportTestCases_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/test_reports/test_cases",
                BitbucketApiStubSupport.okJson("echo hi"));

        final String text =
                call(api -> api.getPipelineTestReportTestCases("workspace", "repo_slug", "pipeline_uuid", "step_uuid"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/test_reports/test_cases");
        HTTP.verifyAbsentBody(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/test_reports/test_cases");
        HTTP.verifyHeader(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/test_reports/test_cases",
                "Accept",
                "application/json, */*;q=0.1");
    }

    @Test
    void getPipelineTestReportTestCaseReasons_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/test_reports/test_cases/test_case_uuid/test_case_reasons",
                BitbucketApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.getPipelineTestReportTestCaseReasons(
                "workspace", "repo_slug", "pipeline_uuid", "step_uuid", "test_case_uuid"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/test_reports/test_cases/test_case_uuid/test_case_reasons");
        HTTP.verifyAbsentBody(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/test_reports/test_cases/test_case_uuid/test_case_reasons");
        HTTP.verifyHeader(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/test_reports/test_cases/test_case_uuid/test_case_reasons",
                "Accept",
                "application/json, */*;q=0.1");
    }

    @Test
    void stopPipeline_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/stopPipeline",
                BitbucketApiStubSupport.noContent());

        run(api -> api.stopPipeline("workspace", "repo_slug", "pipeline_uuid"));

        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/stopPipeline");
        HTTP.verifyAbsentBody(POST, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/stopPipeline");
    }

    @Test
    void stopPipeline_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/stopPipeline",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPipelinesApi> request =
                api -> api.stopPipeline("workspace", "repo_slug", "pipeline_uuid");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/stopPipeline");
    }

    @Test
    void getRepositoryPipelineConfig_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines_config",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelinesConfig.class, "pipelines-config.json")));

        final Optional<BitbucketPipelinesConfig> result =
                call(api -> api.getRepositoryPipelineConfig("workspace", "repo_slug"));

        assertThat(result).contains(PipelinesCatalogFixtures.pipelinesConfig());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config");
    }

    @Test
    void getRepositoryPipelineConfig_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketPipelinesConfig> result =
                call(api -> api.getRepositoryPipelineConfig("workspace", "repo_slug"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config");
    }

    @Test
    void updateRepositoryPipelineConfig_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelinesConfig.class, "pipelines-config.json")));

        final BitbucketPipelinesConfig result = call(api -> api.updateRepositoryPipelineConfig(
                "workspace", "repo_slug", PipelinesCatalogFixtures.updateRepositoryPipelineConfigPayload()));

        assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelinesConfig());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/pipelines_config");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.updateRepositoryPipelineConfigPayload()));
        HTTP.verifyHeader(
                PUT, "/2.0/repositories/workspace/repo_slug/pipelines_config", "Content-Type", "application/json");
    }

    @Test
    void updateRepositoryPipelineConfig_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/2.0/repositories/workspace/repo_slug/pipelines_config", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.updateRepositoryPipelineConfig(
                "workspace", "repo_slug", PipelinesCatalogFixtures.updateRepositoryPipelineConfigPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/pipelines_config");
    }

    @Test
    void updateRepositoryBuildNumber_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/build_number",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineBuildNumber.class, "pipeline-build-number.json")));

        final BitbucketPipelineBuildNumber result = call(api -> api.updateRepositoryBuildNumber(
                "workspace", "repo_slug", PipelinesCatalogFixtures.updateRepositoryBuildNumberPayload()));

        assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelineBuildNumber());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/pipelines_config/build_number");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/build_number",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.updateRepositoryBuildNumberPayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/build_number",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateRepositoryBuildNumber_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/build_number",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.updateRepositoryBuildNumber(
                "workspace", "repo_slug", PipelinesCatalogFixtures.updateRepositoryBuildNumberPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/pipelines_config/build_number");
    }

    @Test
    void listRepositoryPipelineSchedules_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedPipelineSchedules page = BitbucketPaginatedPipelineSchedulesBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelineSchedules())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketPipelineSchedule> items = call(api ->
                api.listRepositoryPipelineSchedules("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules");
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules");
    }

    @Test
    void listRepositoryPipelineSchedules_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules?page=2";
        final BitbucketPaginatedPipelineSchedules last = BitbucketPaginatedPipelineSchedulesBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelineSchedules())
                .next(null)
                .build();
        final BitbucketPaginatedPipelineSchedules first = BitbucketPaginatedPipelineSchedulesBuilder.builder(last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketPipelineSchedule> items = call(api ->
                api.listRepositoryPipelineSchedules("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules", "page", "2");
    }

    @Test
    void createRepositoryPipelineSchedule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineSchedule.class, "pipeline-schedule.json")));

        final BitbucketPipelineSchedule result = call(api -> api.createRepositoryPipelineSchedule(
                "workspace", "repo_slug", PipelinesCatalogFixtures.createRepositoryPipelineSchedulePayload()));

        assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelineSchedule());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.createRepositoryPipelineSchedulePayload()));
        HTTP.verifyHeader(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules",
                "Content-Type",
                "application/json");
    }

    @Test
    void createRepositoryPipelineSchedule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.createRepositoryPipelineSchedule(
                "workspace", "repo_slug", PipelinesCatalogFixtures.createRepositoryPipelineSchedulePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules");
    }

    @Test
    void getRepositoryPipelineSchedule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineSchedule.class, "pipeline-schedule.json")));

        final Optional<BitbucketPipelineSchedule> result =
                call(api -> api.getRepositoryPipelineSchedule("workspace", "repo_slug", "schedule_uuid"));

        assertThat(result).contains(PipelinesCatalogFixtures.pipelineSchedule());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid");
    }

    @Test
    void getRepositoryPipelineSchedule_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketPipelineSchedule> result =
                call(api -> api.getRepositoryPipelineSchedule("workspace", "repo_slug", "schedule_uuid"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid");
    }

    @Test
    void updateRepositoryPipelineSchedule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineSchedule.class, "pipeline-schedule.json")));

        final BitbucketPipelineSchedule result = call(api -> api.updateRepositoryPipelineSchedule(
                "workspace",
                "repo_slug",
                "schedule_uuid",
                PipelinesCatalogFixtures.updateRepositoryPipelineSchedulePayload()));

        assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelineSchedule());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.updateRepositoryPipelineSchedulePayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateRepositoryPipelineSchedule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.updateRepositoryPipelineSchedule(
                "workspace",
                "repo_slug",
                "schedule_uuid",
                PipelinesCatalogFixtures.updateRepositoryPipelineSchedulePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid");
    }

    @Test
    void deleteRepositoryPipelineSchedule_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteRepositoryPipelineSchedule("workspace", "repo_slug", "schedule_uuid"));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid");
    }

    @Test
    void deleteRepositoryPipelineSchedule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPipelinesApi> request =
                api -> api.deleteRepositoryPipelineSchedule("workspace", "repo_slug", "schedule_uuid");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid");
    }

    @Test
    void listRepositoryPipelineScheduleExecutions_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedPipelineScheduleExecutions page =
                BitbucketPaginatedPipelineScheduleExecutionsBuilder.builder(
                                PipelinesCatalogFixtures.paginatedPipelineScheduleExecutions())
                        .next(null)
                        .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid/executions",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketPipelineScheduleExecution> items =
                call(api -> api.listRepositoryPipelineScheduleExecutions("workspace", "repo_slug", "schedule_uuid")
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(
                GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid/executions");
        HTTP.verifyQueryParam(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid/executions",
                "pagelen",
                "100");
        HTTP.verifyAbsentBody(
                GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid/executions");
    }

    @Test
    void listRepositoryPipelineScheduleExecutions_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid/executions?page=2";
        final BitbucketPaginatedPipelineScheduleExecutions last =
                BitbucketPaginatedPipelineScheduleExecutionsBuilder.builder(
                                PipelinesCatalogFixtures.paginatedPipelineScheduleExecutions())
                        .next(null)
                        .build();
        final BitbucketPaginatedPipelineScheduleExecutions first =
                BitbucketPaginatedPipelineScheduleExecutionsBuilder.builder(last)
                        .next(next)
                        .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid/executions",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketPipelineScheduleExecution> items =
                call(api -> api.listRepositoryPipelineScheduleExecutions("workspace", "repo_slug", "schedule_uuid")
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(
                GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid/executions", 2);
        HTTP.verifyQueryParam(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid/executions",
                "page",
                "2");
    }

    @Test
    void getRepositoryPipelineSshKeyPair_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/key_pair",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineSshKeyPair.class, "pipeline-ssh-key-pair.json")));

        final Optional<BitbucketPipelineSshKeyPair> result =
                call(api -> api.getRepositoryPipelineSshKeyPair("workspace", "repo_slug"));

        assertThat(result).contains(PipelinesCatalogFixtures.pipelineSshKeyPair());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/key_pair");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/key_pair");
    }

    @Test
    void getRepositoryPipelineSshKeyPair_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/key_pair",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketPipelineSshKeyPair> result =
                call(api -> api.getRepositoryPipelineSshKeyPair("workspace", "repo_slug"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/key_pair");
    }

    @Test
    void updateRepositoryPipelineKeyPair_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/key_pair",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineSshKeyPair.class, "pipeline-ssh-key-pair.json")));

        final BitbucketPipelineSshKeyPair result = call(api -> api.updateRepositoryPipelineKeyPair(
                "workspace", "repo_slug", PipelinesCatalogFixtures.updateRepositoryPipelineKeyPairPayload()));

        assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelineSshKeyPair());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/key_pair");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/key_pair",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.updateRepositoryPipelineKeyPairPayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/key_pair",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateRepositoryPipelineKeyPair_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/key_pair",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.updateRepositoryPipelineKeyPair(
                "workspace", "repo_slug", PipelinesCatalogFixtures.updateRepositoryPipelineKeyPairPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/key_pair");
    }

    @Test
    void deleteRepositoryPipelineKeyPair_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/key_pair",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteRepositoryPipelineKeyPair("workspace", "repo_slug"));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/key_pair");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/key_pair");
    }

    @Test
    void deleteRepositoryPipelineKeyPair_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/key_pair",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPipelinesApi> request =
                api -> api.deleteRepositoryPipelineKeyPair("workspace", "repo_slug");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/key_pair");
    }

    @Test
    void listRepositoryPipelineKnownHosts_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedPipelineKnownHosts page = BitbucketPaginatedPipelineKnownHostsBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelineKnownHosts())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketPipelineKnownHost> items = call(api ->
                api.listRepositoryPipelineKnownHosts("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts");
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts");
    }

    @Test
    void listRepositoryPipelineKnownHosts_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts?page=2";
        final BitbucketPaginatedPipelineKnownHosts last = BitbucketPaginatedPipelineKnownHostsBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelineKnownHosts())
                .next(null)
                .build();
        final BitbucketPaginatedPipelineKnownHosts first = BitbucketPaginatedPipelineKnownHostsBuilder.builder(last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketPipelineKnownHost> items = call(api ->
                api.listRepositoryPipelineKnownHosts("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts", 2);
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts", "page", "2");
    }

    @Test
    void createRepositoryPipelineKnownHost_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineKnownHost.class, "pipeline-known-host.json")));

        final BitbucketPipelineKnownHost result = call(api -> api.createRepositoryPipelineKnownHost(
                "workspace", "repo_slug", PipelinesCatalogFixtures.createRepositoryPipelineKnownHostPayload()));

        assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelineKnownHost());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.createRepositoryPipelineKnownHostPayload()));
        HTTP.verifyHeader(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts",
                "Content-Type",
                "application/json");
    }

    @Test
    void createRepositoryPipelineKnownHost_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.createRepositoryPipelineKnownHost(
                "workspace", "repo_slug", PipelinesCatalogFixtures.createRepositoryPipelineKnownHostPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts");
    }

    @Test
    void getRepositoryPipelineKnownHost_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts/known_host_uuid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineKnownHost.class, "pipeline-known-host.json")));

        final Optional<BitbucketPipelineKnownHost> result =
                call(api -> api.getRepositoryPipelineKnownHost("workspace", "repo_slug", "known_host_uuid"));

        assertThat(result).contains(PipelinesCatalogFixtures.pipelineKnownHost());
        HTTP.verifyRequested(
                GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts/known_host_uuid");
        HTTP.verifyAbsentBody(
                GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts/known_host_uuid");
    }

    @Test
    void getRepositoryPipelineKnownHost_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts/known_host_uuid",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketPipelineKnownHost> result =
                call(api -> api.getRepositoryPipelineKnownHost("workspace", "repo_slug", "known_host_uuid"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts/known_host_uuid");
    }

    @Test
    void updateRepositoryPipelineKnownHost_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts/known_host_uuid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineKnownHost.class, "pipeline-known-host.json")));

        final BitbucketPipelineKnownHost result = call(api -> api.updateRepositoryPipelineKnownHost(
                "workspace",
                "repo_slug",
                "known_host_uuid",
                PipelinesCatalogFixtures.updateRepositoryPipelineKnownHostPayload()));

        assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelineKnownHost());
        HTTP.verifyRequested(
                PUT, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts/known_host_uuid");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts/known_host_uuid",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.updateRepositoryPipelineKnownHostPayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts/known_host_uuid",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateRepositoryPipelineKnownHost_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts/known_host_uuid",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.updateRepositoryPipelineKnownHost(
                "workspace",
                "repo_slug",
                "known_host_uuid",
                PipelinesCatalogFixtures.updateRepositoryPipelineKnownHostPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts/known_host_uuid");
    }

    @Test
    void deleteRepositoryPipelineKnownHost_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts/known_host_uuid",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteRepositoryPipelineKnownHost("workspace", "repo_slug", "known_host_uuid"));

        HTTP.verifyRequested(
                DELETE, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts/known_host_uuid");
        HTTP.verifyAbsentBody(
                DELETE, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts/known_host_uuid");
    }

    @Test
    void deleteRepositoryPipelineKnownHost_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts/known_host_uuid",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPipelinesApi> request =
                api -> api.deleteRepositoryPipelineKnownHost("workspace", "repo_slug", "known_host_uuid");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts/known_host_uuid");
    }

    @Test
    void listRepositoryPipelineVariables_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedPipelineVariables page = BitbucketPaginatedPipelineVariablesBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelineVariables())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/variables",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketPipelineVariable> items = call(api ->
                api.listRepositoryPipelineVariables("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/variables");
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/variables", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/variables");
    }

    @Test
    void listRepositoryPipelineVariables_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/pipelines_config/variables?page=2";
        final BitbucketPaginatedPipelineVariables last = BitbucketPaginatedPipelineVariablesBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelineVariables())
                .next(null)
                .build();
        final BitbucketPaginatedPipelineVariables first = BitbucketPaginatedPipelineVariablesBuilder.builder(last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/variables",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketPipelineVariable> items = call(api ->
                api.listRepositoryPipelineVariables("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/variables", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/variables", "page", "2");
    }

    @Test
    void createRepositoryPipelineVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/variables",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = call(api -> api.createRepositoryPipelineVariable(
                "workspace", "repo_slug", PipelinesCatalogFixtures.createRepositoryPipelineVariablePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pipelines_config/variables");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/variables",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.createRepositoryPipelineVariablePayload()));
        HTTP.verifyHeader(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/variables",
                "Content-Type",
                "application/json");
    }

    @Test
    void createRepositoryPipelineVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/variables",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.createRepositoryPipelineVariable(
                "workspace", "repo_slug", PipelinesCatalogFixtures.createRepositoryPipelineVariablePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pipelines_config/variables");
    }

    @Test
    void getRepositoryPipelineVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/variables/variable_uuid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final Optional<BitbucketPipelineVariable> result =
                call(api -> api.getRepositoryPipelineVariable("workspace", "repo_slug", "variable_uuid"));

        assertThat(result).contains(CommonCatalogFixtures.pipelineVariable());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/variables/variable_uuid");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/variables/variable_uuid");
    }

    @Test
    void getRepositoryPipelineVariable_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/variables/variable_uuid",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketPipelineVariable> result =
                call(api -> api.getRepositoryPipelineVariable("workspace", "repo_slug", "variable_uuid"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pipelines_config/variables/variable_uuid");
    }

    @Test
    void updateRepositoryPipelineVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/variables/variable_uuid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = call(api -> api.updateRepositoryPipelineVariable(
                "workspace",
                "repo_slug",
                "variable_uuid",
                PipelinesCatalogFixtures.updateRepositoryPipelineVariablePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/pipelines_config/variables/variable_uuid");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/variables/variable_uuid",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.updateRepositoryPipelineVariablePayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/variables/variable_uuid",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateRepositoryPipelineVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/variables/variable_uuid",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.updateRepositoryPipelineVariable(
                "workspace",
                "repo_slug",
                "variable_uuid",
                PipelinesCatalogFixtures.updateRepositoryPipelineVariablePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/pipelines_config/variables/variable_uuid");
    }

    @Test
    void deleteRepositoryPipelineVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/variables/variable_uuid",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteRepositoryPipelineVariable("workspace", "repo_slug", "variable_uuid"));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/pipelines_config/variables/variable_uuid");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug/pipelines_config/variables/variable_uuid");
    }

    @Test
    void deleteRepositoryPipelineVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pipelines_config/variables/variable_uuid",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPipelinesApi> request =
                api -> api.deleteRepositoryPipelineVariable("workspace", "repo_slug", "variable_uuid");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/pipelines_config/variables/variable_uuid");
    }

    @Test
    void listPipelineVariablesForTeam_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedPipelineVariables page = BitbucketPaginatedPipelineVariablesBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelineVariables())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/teams/username/pipelines_config/variables",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketPipelineVariable> items =
                call(api -> api.listPipelineVariablesForTeam("username").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/teams/username/pipelines_config/variables");
        HTTP.verifyQueryParam(GET, "/2.0/teams/username/pipelines_config/variables", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/teams/username/pipelines_config/variables");
    }

    @Test
    void listPipelineVariablesForTeam_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/teams/username/pipelines_config/variables?page=2";
        final BitbucketPaginatedPipelineVariables last = BitbucketPaginatedPipelineVariablesBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelineVariables())
                .next(null)
                .build();
        final BitbucketPaginatedPipelineVariables first = BitbucketPaginatedPipelineVariablesBuilder.builder(last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/teams/username/pipelines_config/variables",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketPipelineVariable> items =
                call(api -> api.listPipelineVariablesForTeam("username").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/teams/username/pipelines_config/variables", 2);
        HTTP.verifyQueryParam(GET, "/2.0/teams/username/pipelines_config/variables", "page", "2");
    }

    @Test
    void createPipelineVariableForTeam_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/teams/username/pipelines_config/variables",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = call(api -> api.createPipelineVariableForTeam(
                "username", PipelinesCatalogFixtures.createPipelineVariableForTeamPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
        HTTP.verifyRequested(POST, "/2.0/teams/username/pipelines_config/variables");
        HTTP.verifyBody(
                POST,
                "/2.0/teams/username/pipelines_config/variables",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.createPipelineVariableForTeamPayload()));
        HTTP.verifyHeader(POST, "/2.0/teams/username/pipelines_config/variables", "Content-Type", "application/json");
    }

    @Test
    void createPipelineVariableForTeam_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/teams/username/pipelines_config/variables", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.createPipelineVariableForTeam(
                "username", PipelinesCatalogFixtures.createPipelineVariableForTeamPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/teams/username/pipelines_config/variables");
    }

    @Test
    void createPipelineVariableForTeamWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/teams/username/pipelines_config/variables",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = call(api -> api.createPipelineVariableForTeam("username"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
        HTTP.verifyRequested(POST, "/2.0/teams/username/pipelines_config/variables");
        HTTP.verifyAbsentBody(POST, "/2.0/teams/username/pipelines_config/variables");
    }

    @Test
    void createPipelineVariableForTeamWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/teams/username/pipelines_config/variables", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.createPipelineVariableForTeam("username");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/teams/username/pipelines_config/variables");
    }

    @Test
    void getPipelineVariableForTeam_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/teams/username/pipelines_config/variables/variable_uuid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final Optional<BitbucketPipelineVariable> result =
                call(api -> api.getPipelineVariableForTeam("username", "variable_uuid"));

        assertThat(result).contains(CommonCatalogFixtures.pipelineVariable());
        HTTP.verifyRequested(GET, "/2.0/teams/username/pipelines_config/variables/variable_uuid");
        HTTP.verifyAbsentBody(GET, "/2.0/teams/username/pipelines_config/variables/variable_uuid");
    }

    @Test
    void getPipelineVariableForTeam_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/teams/username/pipelines_config/variables/variable_uuid",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketPipelineVariable> result =
                call(api -> api.getPipelineVariableForTeam("username", "variable_uuid"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/teams/username/pipelines_config/variables/variable_uuid");
    }

    @Test
    void updatePipelineVariableForTeam_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/teams/username/pipelines_config/variables/variable_uuid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = call(api -> api.updatePipelineVariableForTeam(
                "username", "variable_uuid", PipelinesCatalogFixtures.updatePipelineVariableForTeamPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
        HTTP.verifyRequested(PUT, "/2.0/teams/username/pipelines_config/variables/variable_uuid");
        HTTP.verifyBody(
                PUT,
                "/2.0/teams/username/pipelines_config/variables/variable_uuid",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.updatePipelineVariableForTeamPayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/teams/username/pipelines_config/variables/variable_uuid",
                "Content-Type",
                "application/json");
    }

    @Test
    void updatePipelineVariableForTeam_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/teams/username/pipelines_config/variables/variable_uuid",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.updatePipelineVariableForTeam(
                "username", "variable_uuid", PipelinesCatalogFixtures.updatePipelineVariableForTeamPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/teams/username/pipelines_config/variables/variable_uuid");
    }

    @Test
    void deletePipelineVariableForTeam_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/teams/username/pipelines_config/variables/variable_uuid",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deletePipelineVariableForTeam("username", "variable_uuid"));

        HTTP.verifyRequested(DELETE, "/2.0/teams/username/pipelines_config/variables/variable_uuid");
        HTTP.verifyAbsentBody(DELETE, "/2.0/teams/username/pipelines_config/variables/variable_uuid");
    }

    @Test
    void deletePipelineVariableForTeam_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/teams/username/pipelines_config/variables/variable_uuid",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPipelinesApi> request =
                api -> api.deletePipelineVariableForTeam("username", "variable_uuid");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/teams/username/pipelines_config/variables/variable_uuid");
    }

    @Test
    void listPipelineVariablesForUser_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedPipelineVariables page = BitbucketPaginatedPipelineVariablesBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelineVariables())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/users/selected_user/pipelines_config/variables",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketPipelineVariable> items =
                call(api -> api.listPipelineVariablesForUser("selected_user").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/users/selected_user/pipelines_config/variables");
        HTTP.verifyQueryParam(GET, "/2.0/users/selected_user/pipelines_config/variables", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/users/selected_user/pipelines_config/variables");
    }

    @Test
    void listPipelineVariablesForUser_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/users/selected_user/pipelines_config/variables?page=2";
        final BitbucketPaginatedPipelineVariables last = BitbucketPaginatedPipelineVariablesBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelineVariables())
                .next(null)
                .build();
        final BitbucketPaginatedPipelineVariables first = BitbucketPaginatedPipelineVariablesBuilder.builder(last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/users/selected_user/pipelines_config/variables",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketPipelineVariable> items =
                call(api -> api.listPipelineVariablesForUser("selected_user").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/users/selected_user/pipelines_config/variables", 2);
        HTTP.verifyQueryParam(GET, "/2.0/users/selected_user/pipelines_config/variables", "page", "2");
    }

    @Test
    void createPipelineVariableForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/users/selected_user/pipelines_config/variables",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = call(api -> api.createPipelineVariableForUser(
                "selected_user", PipelinesCatalogFixtures.createPipelineVariableForUserPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
        HTTP.verifyRequested(POST, "/2.0/users/selected_user/pipelines_config/variables");
        HTTP.verifyBody(
                POST,
                "/2.0/users/selected_user/pipelines_config/variables",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.createPipelineVariableForUserPayload()));
        HTTP.verifyHeader(
                POST, "/2.0/users/selected_user/pipelines_config/variables", "Content-Type", "application/json");
    }

    @Test
    void createPipelineVariableForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/users/selected_user/pipelines_config/variables", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.createPipelineVariableForUser(
                "selected_user", PipelinesCatalogFixtures.createPipelineVariableForUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/users/selected_user/pipelines_config/variables");
    }

    @Test
    void createPipelineVariableForUserWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/users/selected_user/pipelines_config/variables",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = call(api -> api.createPipelineVariableForUser("selected_user"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
        HTTP.verifyRequested(POST, "/2.0/users/selected_user/pipelines_config/variables");
        HTTP.verifyAbsentBody(POST, "/2.0/users/selected_user/pipelines_config/variables");
    }

    @Test
    void createPipelineVariableForUserWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/users/selected_user/pipelines_config/variables", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request =
                api -> api.createPipelineVariableForUser("selected_user");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/users/selected_user/pipelines_config/variables");
    }

    @Test
    void getPipelineVariableForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/users/selected_user/pipelines_config/variables/variable_uuid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final Optional<BitbucketPipelineVariable> result =
                call(api -> api.getPipelineVariableForUser("selected_user", "variable_uuid"));

        assertThat(result).contains(CommonCatalogFixtures.pipelineVariable());
        HTTP.verifyRequested(GET, "/2.0/users/selected_user/pipelines_config/variables/variable_uuid");
        HTTP.verifyAbsentBody(GET, "/2.0/users/selected_user/pipelines_config/variables/variable_uuid");
    }

    @Test
    void getPipelineVariableForUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/users/selected_user/pipelines_config/variables/variable_uuid",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketPipelineVariable> result =
                call(api -> api.getPipelineVariableForUser("selected_user", "variable_uuid"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/users/selected_user/pipelines_config/variables/variable_uuid");
    }

    @Test
    void updatePipelineVariableForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/users/selected_user/pipelines_config/variables/variable_uuid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = call(api -> api.updatePipelineVariableForUser(
                "selected_user", "variable_uuid", PipelinesCatalogFixtures.updatePipelineVariableForUserPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
        HTTP.verifyRequested(PUT, "/2.0/users/selected_user/pipelines_config/variables/variable_uuid");
        HTTP.verifyBody(
                PUT,
                "/2.0/users/selected_user/pipelines_config/variables/variable_uuid",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.updatePipelineVariableForUserPayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/users/selected_user/pipelines_config/variables/variable_uuid",
                "Content-Type",
                "application/json");
    }

    @Test
    void updatePipelineVariableForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/users/selected_user/pipelines_config/variables/variable_uuid",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.updatePipelineVariableForUser(
                "selected_user", "variable_uuid", PipelinesCatalogFixtures.updatePipelineVariableForUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/users/selected_user/pipelines_config/variables/variable_uuid");
    }

    @Test
    void deletePipelineVariableForUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/users/selected_user/pipelines_config/variables/variable_uuid",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deletePipelineVariableForUser("selected_user", "variable_uuid"));

        HTTP.verifyRequested(DELETE, "/2.0/users/selected_user/pipelines_config/variables/variable_uuid");
        HTTP.verifyAbsentBody(DELETE, "/2.0/users/selected_user/pipelines_config/variables/variable_uuid");
    }

    @Test
    void deletePipelineVariableForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/users/selected_user/pipelines_config/variables/variable_uuid",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPipelinesApi> request =
                api -> api.deletePipelineVariableForUser("selected_user", "variable_uuid");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/users/selected_user/pipelines_config/variables/variable_uuid");
    }

    @Test
    void getOidcConfiguration_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/pipelines-config/identity/oidc/.well-known/openid-configuration",
                BitbucketApiStubSupport.okJson(FileUtils.readString(
                        BitbucketGetOidcConfigurationResponse.class, "get-oidc-configuration-response.json")));

        final Optional<BitbucketGetOidcConfigurationResponse> result =
                call(api -> api.getOidcConfiguration("workspace"));

        assertThat(result).contains(PipelinesCatalogFixtures.getOidcConfigurationResponse());
        HTTP.verifyRequested(
                GET, "/2.0/workspaces/workspace/pipelines-config/identity/oidc/.well-known/openid-configuration");
        HTTP.verifyAbsentBody(
                GET, "/2.0/workspaces/workspace/pipelines-config/identity/oidc/.well-known/openid-configuration");
    }

    @Test
    void getOidcConfiguration_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/pipelines-config/identity/oidc/.well-known/openid-configuration",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketGetOidcConfigurationResponse> result =
                call(api -> api.getOidcConfiguration("workspace"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/2.0/workspaces/workspace/pipelines-config/identity/oidc/.well-known/openid-configuration");
    }

    @Test
    void getOidcKeys_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/pipelines-config/identity/oidc/keys.json",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketGetOidcKeysResponse.class, "get-oidc-keys-response.json")));

        final Optional<BitbucketGetOidcKeysResponse> result = call(api -> api.getOidcKeys("workspace"));

        assertThat(result).contains(PipelinesCatalogFixtures.getOidcKeysResponse());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/pipelines-config/identity/oidc/keys.json");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/pipelines-config/identity/oidc/keys.json");
    }

    @Test
    void getOidcKeys_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/pipelines-config/identity/oidc/keys.json",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketGetOidcKeysResponse> result = call(api -> api.getOidcKeys("workspace"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/pipelines-config/identity/oidc/keys.json");
    }

    @Test
    void listWorkspaceRunners_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedPipelineRunners page = BitbucketPaginatedPipelineRunnersBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelineRunners())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/pipelines-config/runners",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketPipelineRunner> items =
                call(api -> api.listWorkspaceRunners("workspace").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/pipelines-config/runners");
        HTTP.verifyQueryParam(GET, "/2.0/workspaces/workspace/pipelines-config/runners", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/pipelines-config/runners");
    }

    @Test
    void listWorkspaceRunners_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/workspaces/workspace/pipelines-config/runners?page=2";
        final BitbucketPaginatedPipelineRunners last = BitbucketPaginatedPipelineRunnersBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelineRunners())
                .next(null)
                .build();
        final BitbucketPaginatedPipelineRunners first = BitbucketPaginatedPipelineRunnersBuilder.builder(last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/pipelines-config/runners",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketPipelineRunner> items =
                call(api -> api.listWorkspaceRunners("workspace").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/pipelines-config/runners", 2);
        HTTP.verifyQueryParam(GET, "/2.0/workspaces/workspace/pipelines-config/runners", "page", "2");
    }

    @Test
    void createWorkspaceRunner_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/workspaces/workspace/pipelines-config/runners",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineRunner.class, "pipeline-runner.json")));

        final BitbucketPipelineRunner result = call(
                api -> api.createWorkspaceRunner("workspace", PipelinesCatalogFixtures.createWorkspaceRunnerPayload()));

        assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelineRunner());
        HTTP.verifyRequested(POST, "/2.0/workspaces/workspace/pipelines-config/runners");
        HTTP.verifyBody(
                POST,
                "/2.0/workspaces/workspace/pipelines-config/runners",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.createWorkspaceRunnerPayload()));
        HTTP.verifyHeader(
                POST, "/2.0/workspaces/workspace/pipelines-config/runners", "Content-Type", "application/json");
    }

    @Test
    void createWorkspaceRunner_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/workspaces/workspace/pipelines-config/runners", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request =
                api -> api.createWorkspaceRunner("workspace", PipelinesCatalogFixtures.createWorkspaceRunnerPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/workspaces/workspace/pipelines-config/runners");
    }

    @Test
    void getWorkspaceRunner_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/pipelines-config/runners/runner_uuid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineRunner.class, "pipeline-runner.json")));

        final Optional<BitbucketPipelineRunner> result =
                call(api -> api.getWorkspaceRunner("workspace", "runner_uuid"));

        assertThat(result).contains(PipelinesCatalogFixtures.pipelineRunner());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/pipelines-config/runners/runner_uuid");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/pipelines-config/runners/runner_uuid");
    }

    @Test
    void getWorkspaceRunner_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/pipelines-config/runners/runner_uuid",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketPipelineRunner> result =
                call(api -> api.getWorkspaceRunner("workspace", "runner_uuid"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/pipelines-config/runners/runner_uuid");
    }

    @Test
    void updateWorkspaceRunner_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/workspaces/workspace/pipelines-config/runners/runner_uuid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineRunner.class, "pipeline-runner.json")));

        final BitbucketPipelineRunner result = call(api -> api.updateWorkspaceRunner(
                "workspace", "runner_uuid", PipelinesCatalogFixtures.updateWorkspaceRunnerPayload()));

        assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelineRunner());
        HTTP.verifyRequested(PUT, "/2.0/workspaces/workspace/pipelines-config/runners/runner_uuid");
        HTTP.verifyBody(
                PUT,
                "/2.0/workspaces/workspace/pipelines-config/runners/runner_uuid",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.updateWorkspaceRunnerPayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/workspaces/workspace/pipelines-config/runners/runner_uuid",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateWorkspaceRunner_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/workspaces/workspace/pipelines-config/runners/runner_uuid",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.updateWorkspaceRunner(
                "workspace", "runner_uuid", PipelinesCatalogFixtures.updateWorkspaceRunnerPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/workspaces/workspace/pipelines-config/runners/runner_uuid");
    }

    @Test
    void deleteWorkspaceRunner_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/workspaces/workspace/pipelines-config/runners/runner_uuid",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteWorkspaceRunner("workspace", "runner_uuid"));

        HTTP.verifyRequested(DELETE, "/2.0/workspaces/workspace/pipelines-config/runners/runner_uuid");
        HTTP.verifyAbsentBody(DELETE, "/2.0/workspaces/workspace/pipelines-config/runners/runner_uuid");
    }

    @Test
    void deleteWorkspaceRunner_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/workspaces/workspace/pipelines-config/runners/runner_uuid",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPipelinesApi> request = api -> api.deleteWorkspaceRunner("workspace", "runner_uuid");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/workspaces/workspace/pipelines-config/runners/runner_uuid");
    }

    @Test
    void listPipelineVariablesForWorkspace_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedPipelineVariables page = BitbucketPaginatedPipelineVariablesBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelineVariables())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/pipelines-config/variables",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketPipelineVariable> items =
                call(api -> api.listPipelineVariablesForWorkspace("workspace").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/pipelines-config/variables");
        HTTP.verifyQueryParam(GET, "/2.0/workspaces/workspace/pipelines-config/variables", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/pipelines-config/variables");
    }

    @Test
    void listPipelineVariablesForWorkspace_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/workspaces/workspace/pipelines-config/variables?page=2";
        final BitbucketPaginatedPipelineVariables last = BitbucketPaginatedPipelineVariablesBuilder.builder(
                        PipelinesCatalogFixtures.paginatedPipelineVariables())
                .next(null)
                .build();
        final BitbucketPaginatedPipelineVariables first = BitbucketPaginatedPipelineVariablesBuilder.builder(last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/pipelines-config/variables",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketPipelineVariable> items =
                call(api -> api.listPipelineVariablesForWorkspace("workspace").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/pipelines-config/variables", 2);
        HTTP.verifyQueryParam(GET, "/2.0/workspaces/workspace/pipelines-config/variables", "page", "2");
    }

    @Test
    void createPipelineVariableForWorkspace_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/workspaces/workspace/pipelines-config/variables",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = call(api -> api.createPipelineVariableForWorkspace(
                "workspace", PipelinesCatalogFixtures.createPipelineVariableForWorkspacePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
        HTTP.verifyRequested(POST, "/2.0/workspaces/workspace/pipelines-config/variables");
        HTTP.verifyBody(
                POST,
                "/2.0/workspaces/workspace/pipelines-config/variables",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.createPipelineVariableForWorkspacePayload()));
        HTTP.verifyHeader(
                POST, "/2.0/workspaces/workspace/pipelines-config/variables", "Content-Type", "application/json");
    }

    @Test
    void createPipelineVariableForWorkspace_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/workspaces/workspace/pipelines-config/variables", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.createPipelineVariableForWorkspace(
                "workspace", PipelinesCatalogFixtures.createPipelineVariableForWorkspacePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/workspaces/workspace/pipelines-config/variables");
    }

    @Test
    void createPipelineVariableForWorkspaceWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/workspaces/workspace/pipelines-config/variables",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = call(api -> api.createPipelineVariableForWorkspace("workspace"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
        HTTP.verifyRequested(POST, "/2.0/workspaces/workspace/pipelines-config/variables");
        HTTP.verifyAbsentBody(POST, "/2.0/workspaces/workspace/pipelines-config/variables");
    }

    @Test
    void createPipelineVariableForWorkspaceWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/workspaces/workspace/pipelines-config/variables", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request =
                api -> api.createPipelineVariableForWorkspace("workspace");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/workspaces/workspace/pipelines-config/variables");
    }

    @Test
    void getPipelineVariableForWorkspace_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/pipelines-config/variables/variable_uuid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final Optional<BitbucketPipelineVariable> result =
                call(api -> api.getPipelineVariableForWorkspace("workspace", "variable_uuid"));

        assertThat(result).contains(CommonCatalogFixtures.pipelineVariable());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/pipelines-config/variables/variable_uuid");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/pipelines-config/variables/variable_uuid");
    }

    @Test
    void getPipelineVariableForWorkspace_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/pipelines-config/variables/variable_uuid",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketPipelineVariable> result =
                call(api -> api.getPipelineVariableForWorkspace("workspace", "variable_uuid"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/pipelines-config/variables/variable_uuid");
    }

    @Test
    void updatePipelineVariableForWorkspace_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/workspaces/workspace/pipelines-config/variables/variable_uuid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = call(api -> api.updatePipelineVariableForWorkspace(
                "workspace", "variable_uuid", PipelinesCatalogFixtures.updatePipelineVariableForWorkspacePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
        HTTP.verifyRequested(PUT, "/2.0/workspaces/workspace/pipelines-config/variables/variable_uuid");
        HTTP.verifyBody(
                PUT,
                "/2.0/workspaces/workspace/pipelines-config/variables/variable_uuid",
                BitbucketApiStubSupport.json(PipelinesCatalogFixtures.updatePipelineVariableForWorkspacePayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/workspaces/workspace/pipelines-config/variables/variable_uuid",
                "Content-Type",
                "application/json");
    }

    @Test
    void updatePipelineVariableForWorkspace_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/workspaces/workspace/pipelines-config/variables/variable_uuid",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPipelinesApi, Object> request = api -> api.updatePipelineVariableForWorkspace(
                "workspace", "variable_uuid", PipelinesCatalogFixtures.updatePipelineVariableForWorkspacePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/workspaces/workspace/pipelines-config/variables/variable_uuid");
    }

    @Test
    void deletePipelineVariableForWorkspace_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/workspaces/workspace/pipelines-config/variables/variable_uuid",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deletePipelineVariableForWorkspace("workspace", "variable_uuid"));

        HTTP.verifyRequested(DELETE, "/2.0/workspaces/workspace/pipelines-config/variables/variable_uuid");
        HTTP.verifyAbsentBody(DELETE, "/2.0/workspaces/workspace/pipelines-config/variables/variable_uuid");
    }

    @Test
    void deletePipelineVariableForWorkspace_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/workspaces/workspace/pipelines-config/variables/variable_uuid",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPipelinesApi> request =
                api -> api.deletePipelineVariableForWorkspace("workspace", "variable_uuid");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/workspaces/workspace/pipelines-config/variables/variable_uuid");
    }
}
