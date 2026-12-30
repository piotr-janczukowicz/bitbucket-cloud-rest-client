package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class BitbucketBranchingModelApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private BitbucketBranchingModelApi api() {
        return new BitbucketBranchingModelApi(BitbucketApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketBranchingModelApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getBranchingModelForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketBranchingModel.class, "branching-model.json")));

        final Optional<BitbucketBranchingModel> result = api().getBranchingModelForRepository("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(BranchingModelCatalogFixtures.branchingModel());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/branching-model");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getBranchingModelForRepository_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketBranchingModel> result = api().getBranchingModelForRepository("workspace", "repo_slug");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getBranchingModelForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketBranchingModelApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getBranchingModelForRepository(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getBranchingModelConfigForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketBranchingModelSettings.class, "branching-model-settings.json")));

        final Optional<BitbucketBranchingModelSettings> result =
                api().getBranchingModelConfigForRepository("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(BranchingModelCatalogFixtures.branchingModelSettings());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/branching-model/settings");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getBranchingModelConfigForRepository_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketBranchingModelSettings> result =
                api().getBranchingModelConfigForRepository("workspace", "repo_slug");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getBranchingModelConfigForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketBranchingModelApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getBranchingModelConfigForRepository(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateBranchingModelConfigForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketBranchingModelSettings.class, "branching-model-settings.json")));

        final BitbucketBranchingModelSettings result = api().updateBranchingModelConfigForRepository(
                        "workspace",
                        "repo_slug",
                        BranchingModelCatalogFixtures.updateBranchingModelConfigForRepositoryPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BranchingModelCatalogFixtures.branchingModelSettings());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/branching-model/settings");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateBranchingModelConfigForRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateBranchingModelConfigForRepository(
                        "workspace",
                        "repo_slug",
                        BranchingModelCatalogFixtures.updateBranchingModelConfigForRepositoryPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateBranchingModelConfigForRepository_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketBranchingModelApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateBranchingModelConfigForRepository("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateBranchingModelConfigForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketBranchingModelApi api = api();
        final BitbucketUpdateBranchingModelConfigForRepositoryPayload payload =
                BranchingModelCatalogFixtures.updateBranchingModelConfigForRepositoryPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateBranchingModelConfigForRepository(value, "repo_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getEffectiveBranchingModelForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketEffectiveRepoBranchingModel.class, "effective-repo-branching-model.json")));

        final Optional<BitbucketEffectiveRepoBranchingModel> result =
                api().getEffectiveBranchingModelForRepository("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(BranchingModelCatalogFixtures.effectiveRepoBranchingModel());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/effective-branching-model");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getEffectiveBranchingModelForRepository_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketEffectiveRepoBranchingModel> result =
                api().getEffectiveBranchingModelForRepository("workspace", "repo_slug");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getEffectiveBranchingModelForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketBranchingModelApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getEffectiveBranchingModelForRepository(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getBranchingModelForProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketProjectBranchingModel.class, "project-branching-model.json")));

        final Optional<BitbucketProjectBranchingModel> result =
                api().getBranchingModelForProject("workspace", "project_key");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(BranchingModelCatalogFixtures.projectBranchingModel());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/projects/project_key/branching-model");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getBranchingModelForProject_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketProjectBranchingModel> result =
                api().getBranchingModelForProject("workspace", "project_key");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getBranchingModelForProject_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketBranchingModelApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getBranchingModelForProject(value, "project_key"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getBranchingModelConfigForProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketBranchingModelSettings.class, "branching-model-settings.json")));

        final Optional<BitbucketBranchingModelSettings> result =
                api().getBranchingModelConfigForProject("workspace", "project_key");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(BranchingModelCatalogFixtures.branchingModelSettings());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/projects/project_key/branching-model/settings");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getBranchingModelConfigForProject_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketBranchingModelSettings> result =
                api().getBranchingModelConfigForProject("workspace", "project_key");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getBranchingModelConfigForProject_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketBranchingModelApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getBranchingModelConfigForProject(value, "project_key"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateBranchingModelConfigForProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketBranchingModelSettings.class, "branching-model-settings.json")));

        final BitbucketBranchingModelSettings result = api().updateBranchingModelConfigForProject(
                        "workspace",
                        "project_key",
                        BranchingModelCatalogFixtures.updateBranchingModelConfigForProjectPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BranchingModelCatalogFixtures.branchingModelSettings());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/workspaces/workspace/projects/project_key/branching-model/settings");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateBranchingModelConfigForProject_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateBranchingModelConfigForProject(
                        "workspace",
                        "project_key",
                        BranchingModelCatalogFixtures.updateBranchingModelConfigForProjectPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateBranchingModelConfigForProject_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketBranchingModelApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateBranchingModelConfigForProject("workspace", "project_key", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateBranchingModelConfigForProject_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketBranchingModelApi api = api();
        final BitbucketUpdateBranchingModelConfigForProjectPayload payload =
                BranchingModelCatalogFixtures.updateBranchingModelConfigForProjectPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateBranchingModelConfigForProject(value, "project_key", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }
}
