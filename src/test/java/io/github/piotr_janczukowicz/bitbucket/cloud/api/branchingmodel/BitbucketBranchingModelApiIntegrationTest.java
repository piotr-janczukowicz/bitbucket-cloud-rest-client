package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class BitbucketBranchingModelApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketBranchingModelApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketBranchingModelApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void getBranchingModelForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/branching-model",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketBranchingModel.class, "branching-model.json")));

        final Optional<BitbucketBranchingModel> result =
                call(api -> api.getBranchingModelForRepository("workspace", "repo_slug"));

        assertThat(result).contains(BranchingModelCatalogFixtures.branchingModel());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/branching-model");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/branching-model");
    }

    @Test
    void getBranchingModelForRepository_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/repositories/workspace/repo_slug/branching-model", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketBranchingModel> result =
                call(api -> api.getBranchingModelForRepository("workspace", "repo_slug"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/branching-model");
    }

    @Test
    void getBranchingModelConfigForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/branching-model/settings",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketBranchingModelSettings.class, "branching-model-settings.json")));

        final Optional<BitbucketBranchingModelSettings> result =
                call(api -> api.getBranchingModelConfigForRepository("workspace", "repo_slug"));

        assertThat(result).contains(BranchingModelCatalogFixtures.branchingModelSettings());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/branching-model/settings");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/branching-model/settings");
    }

    @Test
    void getBranchingModelConfigForRepository_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/branching-model/settings",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketBranchingModelSettings> result =
                call(api -> api.getBranchingModelConfigForRepository("workspace", "repo_slug"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/branching-model/settings");
    }

    @Test
    void updateBranchingModelConfigForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/branching-model/settings",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketBranchingModelSettings.class, "branching-model-settings.json")));

        final BitbucketBranchingModelSettings result = call(api -> api.updateBranchingModelConfigForRepository(
                "workspace",
                "repo_slug",
                BranchingModelCatalogFixtures.updateBranchingModelConfigForRepositoryPayload()));

        assertThat(result).isEqualTo(BranchingModelCatalogFixtures.branchingModelSettings());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/branching-model/settings");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/branching-model/settings",
                BitbucketApiStubSupport.json(
                        BranchingModelCatalogFixtures.updateBranchingModelConfigForRepositoryPayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/repositories/workspace/repo_slug/branching-model/settings",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateBranchingModelConfigForRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/branching-model/settings",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketBranchingModelApi, Object> request =
                api -> api.updateBranchingModelConfigForRepository(
                        "workspace",
                        "repo_slug",
                        BranchingModelCatalogFixtures.updateBranchingModelConfigForRepositoryPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/branching-model/settings");
    }

    @Test
    void getEffectiveBranchingModelForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/effective-branching-model",
                BitbucketApiStubSupport.okJson(FileUtils.readString(
                        BitbucketEffectiveRepoBranchingModel.class, "effective-repo-branching-model.json")));

        final Optional<BitbucketEffectiveRepoBranchingModel> result =
                call(api -> api.getEffectiveBranchingModelForRepository("workspace", "repo_slug"));

        assertThat(result).contains(BranchingModelCatalogFixtures.effectiveRepoBranchingModel());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/effective-branching-model");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/effective-branching-model");
    }

    @Test
    void getEffectiveBranchingModelForRepository_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/effective-branching-model",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketEffectiveRepoBranchingModel> result =
                call(api -> api.getEffectiveBranchingModelForRepository("workspace", "repo_slug"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/effective-branching-model");
    }

    @Test
    void getBranchingModelForProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects/project_key/branching-model",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketProjectBranchingModel.class, "project-branching-model.json")));

        final Optional<BitbucketProjectBranchingModel> result =
                call(api -> api.getBranchingModelForProject("workspace", "project_key"));

        assertThat(result).contains(BranchingModelCatalogFixtures.projectBranchingModel());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/projects/project_key/branching-model");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/projects/project_key/branching-model");
    }

    @Test
    void getBranchingModelForProject_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects/project_key/branching-model",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketProjectBranchingModel> result =
                call(api -> api.getBranchingModelForProject("workspace", "project_key"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/projects/project_key/branching-model");
    }

    @Test
    void getBranchingModelConfigForProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects/project_key/branching-model/settings",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketBranchingModelSettings.class, "branching-model-settings.json")));

        final Optional<BitbucketBranchingModelSettings> result =
                call(api -> api.getBranchingModelConfigForProject("workspace", "project_key"));

        assertThat(result).contains(BranchingModelCatalogFixtures.branchingModelSettings());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/projects/project_key/branching-model/settings");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/projects/project_key/branching-model/settings");
    }

    @Test
    void getBranchingModelConfigForProject_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects/project_key/branching-model/settings",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketBranchingModelSettings> result =
                call(api -> api.getBranchingModelConfigForProject("workspace", "project_key"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/projects/project_key/branching-model/settings");
    }

    @Test
    void updateBranchingModelConfigForProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/workspaces/workspace/projects/project_key/branching-model/settings",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketBranchingModelSettings.class, "branching-model-settings.json")));

        final BitbucketBranchingModelSettings result = call(api -> api.updateBranchingModelConfigForProject(
                "workspace",
                "project_key",
                BranchingModelCatalogFixtures.updateBranchingModelConfigForProjectPayload()));

        assertThat(result).isEqualTo(BranchingModelCatalogFixtures.branchingModelSettings());
        HTTP.verifyRequested(PUT, "/2.0/workspaces/workspace/projects/project_key/branching-model/settings");
        HTTP.verifyBody(
                PUT,
                "/2.0/workspaces/workspace/projects/project_key/branching-model/settings",
                BitbucketApiStubSupport.json(
                        BranchingModelCatalogFixtures.updateBranchingModelConfigForProjectPayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/workspaces/workspace/projects/project_key/branching-model/settings",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateBranchingModelConfigForProject_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/workspaces/workspace/projects/project_key/branching-model/settings",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketBranchingModelApi, Object> request = api -> api.updateBranchingModelConfigForProject(
                "workspace",
                "project_key",
                BranchingModelCatalogFixtures.updateBranchingModelConfigForProjectPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/workspaces/workspace/projects/project_key/branching-model/settings");
    }
}
