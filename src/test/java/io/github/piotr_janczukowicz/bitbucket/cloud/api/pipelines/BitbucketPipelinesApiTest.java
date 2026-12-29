package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipeline;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineVariable;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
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
class BitbucketPipelinesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private BitbucketPipelinesApi api() {
        return new BitbucketPipelinesApi(BitbucketApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketPipelinesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listDeploymentVariables_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedDeploymentVariables.class, "paginated-deployment-variables.json")));

        final BitbucketPage<BitbucketDeploymentVariable> page =
                api().listDeploymentVariables("workspace", "repo_slug", "environment_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PipelinesCatalogFixtures.paginatedDeploymentVariables()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "GET /2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listDeploymentVariables_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedDeploymentVariables.class, "paginated-deployment-variables.json")));

        final BitbucketPage<BitbucketDeploymentVariable> page = api().listDeploymentVariables(
                        "workspace", "repo_slug", "environment_uuid", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PipelinesCatalogFixtures.paginatedDeploymentVariables()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "GET /2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listDeploymentVariables_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listDeploymentVariables("workspace", "repo_slug", "environment_uuid", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listDeploymentVariables_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listDeploymentVariables(value, "repo_slug", "environment_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createDeploymentVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketDeploymentVariable.class, "deployment-variable.json")));

        final BitbucketDeploymentVariable result = api().createDeploymentVariable(
                        "workspace",
                        "repo_slug",
                        "environment_uuid",
                        PipelinesCatalogFixtures.createDeploymentVariablePayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PipelinesCatalogFixtures.deploymentVariable());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "POST /2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createDeploymentVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createDeploymentVariable(
                        "workspace",
                        "repo_slug",
                        "environment_uuid",
                        PipelinesCatalogFixtures.createDeploymentVariablePayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createDeploymentVariable_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createDeploymentVariable("workspace", "repo_slug", "environment_uuid", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createDeploymentVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketCreateDeploymentVariablePayload payload =
                PipelinesCatalogFixtures.createDeploymentVariablePayload();

        final Throwable thrown =
                catchThrowable(() -> api.createDeploymentVariable(value, "repo_slug", "environment_uuid", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateDeploymentVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketDeploymentVariable.class, "deployment-variable.json")));

        final BitbucketDeploymentVariable result = api().updateDeploymentVariable(
                        "workspace",
                        "repo_slug",
                        "environment_uuid",
                        "variable_uuid",
                        PipelinesCatalogFixtures.updateDeploymentVariablePayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PipelinesCatalogFixtures.deploymentVariable());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables/variable_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateDeploymentVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateDeploymentVariable(
                        "workspace",
                        "repo_slug",
                        "environment_uuid",
                        "variable_uuid",
                        PipelinesCatalogFixtures.updateDeploymentVariablePayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateDeploymentVariable_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.updateDeploymentVariable("workspace", "repo_slug", "environment_uuid", "variable_uuid", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateDeploymentVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketUpdateDeploymentVariablePayload payload =
                PipelinesCatalogFixtures.updateDeploymentVariablePayload();

        final Throwable thrown = catchThrowable(
                () -> api.updateDeploymentVariable(value, "repo_slug", "environment_uuid", "variable_uuid", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteDeploymentVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteDeploymentVariable("workspace", "repo_slug", "environment_uuid", "variable_uuid");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE"
                                    + " /2.0/repositories/workspace/repo_slug/deployments_config/environments/environment_uuid/variables/variable_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteDeploymentVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteDeploymentVariable("workspace", "repo_slug", "environment_uuid", "variable_uuid"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteDeploymentVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.deleteDeploymentVariable(value, "repo_slug", "environment_uuid", "variable_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPipelinesForRepository_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedPipelines.class, "paginated-pipelines.json")));

        final BitbucketPage<BitbucketPipeline> page = api().listPipelinesForRepository("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            PipelinesCatalogFixtures.paginatedPipelines().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listPipelinesForRepository_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedPipelines.class, "paginated-pipelines.json")));

        final BitbucketPage<BitbucketPipeline> page = api().listPipelinesForRepository(
                        "workspace", "repo_slug", PipelinesCatalogFixtures.listPipelinesForRepositoryFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            PipelinesCatalogFixtures.paginatedPipelines().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("creator.uuid", "creator.uuid");
        });
    }

    @Test
    void listPipelinesForRepository_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedPipelines.class, "paginated-pipelines.json")));

        final BitbucketPage<BitbucketPipeline> page =
                api().listPipelinesForRepository("workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            PipelinesCatalogFixtures.paginatedPipelines().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listPipelinesForRepository_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedPipelines.class, "paginated-pipelines.json")));

        final BitbucketPage<BitbucketPipeline> page = api().listPipelinesForRepository(
                        "workspace",
                        "repo_slug",
                        PipelinesCatalogFixtures.listPipelinesForRepositoryFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            PipelinesCatalogFixtures.paginatedPipelines().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("creator.uuid", "creator.uuid");
        });
    }

    @Test
    void listPipelinesForRepository_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPipelinesForRepository(
                "workspace", "repo_slug", (BitbucketListPipelinesForRepositoryFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPipelinesForRepository_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listPipelinesForRepository("workspace", "repo_slug", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPipelinesForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPipelinesForRepository(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createPipelineForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPipeline.class, "pipeline.json")));

        final BitbucketPipeline result = api().createPipelineForRepository(
                        "workspace", "repo_slug", PipelinesCatalogFixtures.createPipelineForRepositoryPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pipeline());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/pipelines");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createPipelineForRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createPipelineForRepository(
                        "workspace", "repo_slug", PipelinesCatalogFixtures.createPipelineForRepositoryPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createPipelineForRepository_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPipeline.class, "pipeline.json")));

        api().createPipelineForRepository(
                        "workspace",
                        "repo_slug",
                        PipelinesCatalogFixtures.createPipelineForRepositoryPayload(),
                        PipelinesCatalogFixtures.createPipelineForRepositoryFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("merge_defaults", "true");
    }

    @Test
    void createPipelineForRepository_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createPipelineForRepository("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createPipelineForRepository_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketCreatePipelineForRepositoryPayload payload =
                PipelinesCatalogFixtures.createPipelineForRepositoryPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createPipelineForRepository("workspace", "repo_slug", payload, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createPipelineForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketCreatePipelineForRepositoryPayload payload =
                PipelinesCatalogFixtures.createPipelineForRepositoryPayload();

        final Throwable thrown = catchThrowable(() -> api.createPipelineForRepository(value, "repo_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryPipelineCaches_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPipelineCaches.class, "paginated-pipeline-caches.json")));

        final BitbucketPage<BitbucketPipelineCache> page = api().listRepositoryPipelineCaches("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            PipelinesCatalogFixtures.paginatedPipelineCaches().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines-config/caches");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listRepositoryPipelineCaches_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPipelineCaches.class, "paginated-pipeline-caches.json")));

        final BitbucketPage<BitbucketPipelineCache> page =
                api().listRepositoryPipelineCaches("workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            PipelinesCatalogFixtures.paginatedPipelineCaches().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines-config/caches");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listRepositoryPipelineCaches_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryPipelineCaches("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepositoryPipelineCaches_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryPipelineCaches(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRepositoryPipelineCaches_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRepositoryPipelineCaches(
                        "workspace", "repo_slug", BitbucketDeleteRepositoryPipelineCachesFilter.of("name"));

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/repositories/workspace/repo_slug/pipelines-config/caches");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("name", "name");
        });
    }

    @Test
    void deleteRepositoryPipelineCaches_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteRepositoryPipelineCaches(
                        "workspace", "repo_slug", BitbucketDeleteRepositoryPipelineCachesFilter.of("name")));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void deleteRepositoryPipelineCaches_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRepositoryPipelineCaches(
                        "workspace", "repo_slug", PipelinesCatalogFixtures.deleteRepositoryPipelineCachesFilter());

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertThat(request.uri()).hasParameter("name", "name");
    }

    @Test
    void deleteRepositoryPipelineCaches_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteRepositoryPipelineCaches("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRepositoryPipelineCaches_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketDeleteRepositoryPipelineCachesFilter filter =
                BitbucketDeleteRepositoryPipelineCachesFilter.of("name");

        final Throwable thrown = catchThrowable(() -> api.deleteRepositoryPipelineCaches(value, "repo_slug", filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRepositoryPipelineCache_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRepositoryPipelineCache("workspace", "repo_slug", "cache_uuid");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/repositories/workspace/repo_slug/pipelines-config/caches/cache_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRepositoryPipelineCache_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteRepositoryPipelineCache("workspace", "repo_slug", "cache_uuid"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRepositoryPipelineCache_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteRepositoryPipelineCache(value, "repo_slug", "cache_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoryPipelineCacheContentUri_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPipelineCacheContentUri.class, "pipeline-cache-content-uri.json")));

        final Optional<BitbucketPipelineCacheContentUri> result =
                api().getRepositoryPipelineCacheContentUri("workspace", "repo_slug", "cache_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PipelinesCatalogFixtures.pipelineCacheContentUri());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "GET /2.0/repositories/workspace/repo_slug/pipelines-config/caches/cache_uuid/content-uri");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepositoryPipelineCacheContentUri_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketPipelineCacheContentUri> result =
                api().getRepositoryPipelineCacheContentUri("workspace", "repo_slug", "cache_uuid");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepositoryPipelineCacheContentUri_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getRepositoryPipelineCacheContentUri(value, "repo_slug", "cache_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryRunners_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPipelineRunners.class, "paginated-pipeline-runners.json")));

        final BitbucketPage<BitbucketPipelineRunner> page = api().listRepositoryRunners("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            PipelinesCatalogFixtures.paginatedPipelineRunners().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines-config/runners");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listRepositoryRunners_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPipelineRunners.class, "paginated-pipeline-runners.json")));

        final BitbucketPage<BitbucketPipelineRunner> page =
                api().listRepositoryRunners("workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            PipelinesCatalogFixtures.paginatedPipelineRunners().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines-config/runners");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listRepositoryRunners_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryRunners("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepositoryRunners_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryRunners(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepositoryRunner_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPipelineRunner.class, "pipeline-runner.json")));

        final BitbucketPipelineRunner result = api().createRepositoryRunner(
                        "workspace", "repo_slug", PipelinesCatalogFixtures.createRepositoryRunnerPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelineRunner());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/pipelines-config/runners");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRepositoryRunner_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRepositoryRunner(
                        "workspace", "repo_slug", PipelinesCatalogFixtures.createRepositoryRunnerPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createRepositoryRunner_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRepositoryRunner("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepositoryRunner_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketCreateRepositoryRunnerPayload payload = PipelinesCatalogFixtures.createRepositoryRunnerPayload();

        final Throwable thrown = catchThrowable(() -> api.createRepositoryRunner(value, "repo_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoryRunner_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPipelineRunner.class, "pipeline-runner.json")));

        final Optional<BitbucketPipelineRunner> result =
                api().getRepositoryRunner("workspace", "repo_slug", "runner_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PipelinesCatalogFixtures.pipelineRunner());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines-config/runners/runner_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepositoryRunner_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketPipelineRunner> result =
                api().getRepositoryRunner("workspace", "repo_slug", "runner_uuid");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepositoryRunner_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepositoryRunner(value, "repo_slug", "runner_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepositoryRunner_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPipelineRunner.class, "pipeline-runner.json")));

        final BitbucketPipelineRunner result = api().updateRepositoryRunner(
                        "workspace",
                        "repo_slug",
                        "runner_uuid",
                        PipelinesCatalogFixtures.updateRepositoryRunnerPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelineRunner());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/pipelines-config/runners/runner_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepositoryRunner_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRepositoryRunner(
                        "workspace",
                        "repo_slug",
                        "runner_uuid",
                        PipelinesCatalogFixtures.updateRepositoryRunnerPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateRepositoryRunner_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateRepositoryRunner("workspace", "repo_slug", "runner_uuid", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepositoryRunner_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketUpdateRepositoryRunnerPayload payload = PipelinesCatalogFixtures.updateRepositoryRunnerPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateRepositoryRunner(value, "repo_slug", "runner_uuid", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRepositoryRunner_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRepositoryRunner("workspace", "repo_slug", "runner_uuid");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/repositories/workspace/repo_slug/pipelines-config/runners/runner_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRepositoryRunner_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteRepositoryRunner("workspace", "repo_slug", "runner_uuid"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRepositoryRunner_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteRepositoryRunner(value, "repo_slug", "runner_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPipelineForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPipeline.class, "pipeline.json")));

        final Optional<BitbucketPipeline> result =
                api().getPipelineForRepository("workspace", "repo_slug", "pipeline_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.pipeline());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPipelineForRepository_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketPipeline> result =
                api().getPipelineForRepository("workspace", "repo_slug", "pipeline_uuid");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPipelineForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getPipelineForRepository(value, "repo_slug", "pipeline_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPipelineStepsForRepository_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedPipelineSteps.class, "paginated-pipeline-steps.json")));

        final BitbucketPage<BitbucketPipelineStep> page =
                api().listPipelineStepsForRepository("workspace", "repo_slug", "pipeline_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            PipelinesCatalogFixtures.paginatedPipelineSteps().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listPipelineStepsForRepository_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedPipelineSteps.class, "paginated-pipeline-steps.json")));

        final BitbucketPage<BitbucketPipelineStep> page = api().listPipelineStepsForRepository(
                        "workspace", "repo_slug", "pipeline_uuid", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            PipelinesCatalogFixtures.paginatedPipelineSteps().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listPipelineStepsForRepository_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listPipelineStepsForRepository("workspace", "repo_slug", "pipeline_uuid", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPipelineStepsForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listPipelineStepsForRepository(value, "repo_slug", "pipeline_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPipelineStepForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPipelineStep.class, "pipeline-step.json")));

        final Optional<BitbucketPipelineStep> result =
                api().getPipelineStepForRepository("workspace", "repo_slug", "pipeline_uuid", "step_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PipelinesCatalogFixtures.pipelineStep());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPipelineStepForRepository_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketPipelineStep> result =
                api().getPipelineStepForRepository("workspace", "repo_slug", "pipeline_uuid", "step_uuid");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPipelineStepForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getPipelineStepForRepository(value, "repo_slug", "pipeline_uuid", "step_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPipelineStepLogForRepository_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final String text =
                api().getPipelineStepLogForRepository("workspace", "repo_slug", "pipeline_uuid", "step_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).isEqualTo("echo hi");
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/log");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.headers().get("Accept")).contains("text/plain, */*;q=0.1");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPipelineStepLogForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getPipelineStepLogForRepository(value, "repo_slug", "pipeline_uuid", "step_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPipelineContainerLog_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final String text =
                api().getPipelineContainerLog("workspace", "repo_slug", "pipeline_uuid", "step_uuid", "log_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).isEqualTo("echo hi");
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "GET /2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/logs/log_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.headers().get("Accept")).contains("text/plain, */*;q=0.1");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPipelineContainerLog_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getPipelineContainerLog(value, "repo_slug", "pipeline_uuid", "step_uuid", "log_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void startPipelineStepForRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().startPipelineStepForRepository("workspace", "repo_slug", "pipeline_uuid", "step_uuid");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "POST /2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/start");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void startPipelineStepForRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().startPipelineStepForRepository("workspace", "repo_slug", "pipeline_uuid", "step_uuid"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void startPipelineStepForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.startPipelineStepForRepository(value, "repo_slug", "pipeline_uuid", "step_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPipelineTestReports_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final String text = api().getPipelineTestReports("workspace", "repo_slug", "pipeline_uuid", "step_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).isEqualTo("echo hi");
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "GET /2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/test_reports");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.headers().get("Accept")).contains("application/json, */*;q=0.1");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPipelineTestReports_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getPipelineTestReports(value, "repo_slug", "pipeline_uuid", "step_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPipelineTestReportTestCases_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final String text =
                api().getPipelineTestReportTestCases("workspace", "repo_slug", "pipeline_uuid", "step_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).isEqualTo("echo hi");
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "GET /2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/test_reports/test_cases");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.headers().get("Accept")).contains("application/json, */*;q=0.1");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPipelineTestReportTestCases_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getPipelineTestReportTestCases(value, "repo_slug", "pipeline_uuid", "step_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPipelineTestReportTestCaseReasons_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final String text = api().getPipelineTestReportTestCaseReasons(
                        "workspace", "repo_slug", "pipeline_uuid", "step_uuid", "test_case_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).isEqualTo("echo hi");
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "GET /2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/steps/step_uuid/test_reports/test_cases/test_case_uuid/test_case_reasons");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.headers().get("Accept")).contains("application/json, */*;q=0.1");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPipelineTestReportTestCaseReasons_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPipelineTestReportTestCaseReasons(
                value, "repo_slug", "pipeline_uuid", "step_uuid", "test_case_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void stopPipeline_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().stopPipeline("workspace", "repo_slug", "pipeline_uuid");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/pipelines/pipeline_uuid/stopPipeline");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void stopPipeline_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().stopPipeline("workspace", "repo_slug", "pipeline_uuid"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void stopPipeline_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.stopPipeline(value, "repo_slug", "pipeline_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoryPipelineConfig_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPipelinesConfig.class, "pipelines-config.json")));

        final Optional<BitbucketPipelinesConfig> result = api().getRepositoryPipelineConfig("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PipelinesCatalogFixtures.pipelinesConfig());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines_config");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepositoryPipelineConfig_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketPipelinesConfig> result = api().getRepositoryPipelineConfig("workspace", "repo_slug");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepositoryPipelineConfig_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepositoryPipelineConfig(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepositoryPipelineConfig_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPipelinesConfig.class, "pipelines-config.json")));

        final BitbucketPipelinesConfig result = api().updateRepositoryPipelineConfig(
                        "workspace", "repo_slug", PipelinesCatalogFixtures.updateRepositoryPipelineConfigPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelinesConfig());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/pipelines_config");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepositoryPipelineConfig_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRepositoryPipelineConfig(
                        "workspace", "repo_slug", PipelinesCatalogFixtures.updateRepositoryPipelineConfigPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateRepositoryPipelineConfig_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateRepositoryPipelineConfig("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepositoryPipelineConfig_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketUpdateRepositoryPipelineConfigPayload payload =
                PipelinesCatalogFixtures.updateRepositoryPipelineConfigPayload();

        final Throwable thrown = catchThrowable(() -> api.updateRepositoryPipelineConfig(value, "repo_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepositoryBuildNumber_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPipelineBuildNumber.class, "pipeline-build-number.json")));

        final BitbucketPipelineBuildNumber result = api().updateRepositoryBuildNumber(
                        "workspace", "repo_slug", PipelinesCatalogFixtures.updateRepositoryBuildNumberPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelineBuildNumber());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/pipelines_config/build_number");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepositoryBuildNumber_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRepositoryBuildNumber(
                        "workspace", "repo_slug", PipelinesCatalogFixtures.updateRepositoryBuildNumberPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateRepositoryBuildNumber_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateRepositoryBuildNumber("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepositoryBuildNumber_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketUpdateRepositoryBuildNumberPayload payload =
                PipelinesCatalogFixtures.updateRepositoryBuildNumberPayload();

        final Throwable thrown = catchThrowable(() -> api.updateRepositoryBuildNumber(value, "repo_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryPipelineSchedules_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPipelineSchedules.class, "paginated-pipeline-schedules.json")));

        final BitbucketPage<BitbucketPipelineSchedule> page =
                api().listRepositoryPipelineSchedules("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PipelinesCatalogFixtures.paginatedPipelineSchedules()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines_config/schedules");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listRepositoryPipelineSchedules_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPipelineSchedules.class, "paginated-pipeline-schedules.json")));

        final BitbucketPage<BitbucketPipelineSchedule> page =
                api().listRepositoryPipelineSchedules("workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PipelinesCatalogFixtures.paginatedPipelineSchedules()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines_config/schedules");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listRepositoryPipelineSchedules_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRepositoryPipelineSchedules("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepositoryPipelineSchedules_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryPipelineSchedules(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepositoryPipelineSchedule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPipelineSchedule.class, "pipeline-schedule.json")));

        final BitbucketPipelineSchedule result = api().createRepositoryPipelineSchedule(
                        "workspace", "repo_slug", PipelinesCatalogFixtures.createRepositoryPipelineSchedulePayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelineSchedule());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/pipelines_config/schedules");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRepositoryPipelineSchedule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRepositoryPipelineSchedule(
                        "workspace", "repo_slug", PipelinesCatalogFixtures.createRepositoryPipelineSchedulePayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createRepositoryPipelineSchedule_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createRepositoryPipelineSchedule("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepositoryPipelineSchedule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketCreateRepositoryPipelineSchedulePayload payload =
                PipelinesCatalogFixtures.createRepositoryPipelineSchedulePayload();

        final Throwable thrown =
                catchThrowable(() -> api.createRepositoryPipelineSchedule(value, "repo_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoryPipelineSchedule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPipelineSchedule.class, "pipeline-schedule.json")));

        final Optional<BitbucketPipelineSchedule> result =
                api().getRepositoryPipelineSchedule("workspace", "repo_slug", "schedule_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PipelinesCatalogFixtures.pipelineSchedule());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepositoryPipelineSchedule_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketPipelineSchedule> result =
                api().getRepositoryPipelineSchedule("workspace", "repo_slug", "schedule_uuid");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepositoryPipelineSchedule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getRepositoryPipelineSchedule(value, "repo_slug", "schedule_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepositoryPipelineSchedule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPipelineSchedule.class, "pipeline-schedule.json")));

        final BitbucketPipelineSchedule result = api().updateRepositoryPipelineSchedule(
                        "workspace",
                        "repo_slug",
                        "schedule_uuid",
                        PipelinesCatalogFixtures.updateRepositoryPipelineSchedulePayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelineSchedule());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepositoryPipelineSchedule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRepositoryPipelineSchedule(
                        "workspace",
                        "repo_slug",
                        "schedule_uuid",
                        PipelinesCatalogFixtures.updateRepositoryPipelineSchedulePayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateRepositoryPipelineSchedule_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateRepositoryPipelineSchedule("workspace", "repo_slug", "schedule_uuid", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepositoryPipelineSchedule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketUpdateRepositoryPipelineSchedulePayload payload =
                PipelinesCatalogFixtures.updateRepositoryPipelineSchedulePayload();

        final Throwable thrown = catchThrowable(
                () -> api.updateRepositoryPipelineSchedule(value, "repo_slug", "schedule_uuid", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRepositoryPipelineSchedule_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRepositoryPipelineSchedule("workspace", "repo_slug", "schedule_uuid");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRepositoryPipelineSchedule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteRepositoryPipelineSchedule("workspace", "repo_slug", "schedule_uuid"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRepositoryPipelineSchedule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteRepositoryPipelineSchedule(value, "repo_slug", "schedule_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryPipelineScheduleExecutions_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPipelineScheduleExecutions.class,
                                "paginated-pipeline-schedule-executions.json")));

        final BitbucketPage<BitbucketPipelineScheduleExecution> page =
                api().listRepositoryPipelineScheduleExecutions("workspace", "repo_slug", "schedule_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PipelinesCatalogFixtures.paginatedPipelineScheduleExecutions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "GET /2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid/executions");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listRepositoryPipelineScheduleExecutions_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPipelineScheduleExecutions.class,
                                "paginated-pipeline-schedule-executions.json")));

        final BitbucketPage<BitbucketPipelineScheduleExecution> page = api().listRepositoryPipelineScheduleExecutions(
                        "workspace", "repo_slug", "schedule_uuid", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PipelinesCatalogFixtures.paginatedPipelineScheduleExecutions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "GET /2.0/repositories/workspace/repo_slug/pipelines_config/schedules/schedule_uuid/executions");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listRepositoryPipelineScheduleExecutions_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listRepositoryPipelineScheduleExecutions("workspace", "repo_slug", "schedule_uuid", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepositoryPipelineScheduleExecutions_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRepositoryPipelineScheduleExecutions(value, "repo_slug", "schedule_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoryPipelineSshKeyPair_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPipelineSshKeyPair.class, "pipeline-ssh-key-pair.json")));

        final Optional<BitbucketPipelineSshKeyPair> result =
                api().getRepositoryPipelineSshKeyPair("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PipelinesCatalogFixtures.pipelineSshKeyPair());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines_config/ssh/key_pair");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepositoryPipelineSshKeyPair_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketPipelineSshKeyPair> result =
                api().getRepositoryPipelineSshKeyPair("workspace", "repo_slug");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepositoryPipelineSshKeyPair_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepositoryPipelineSshKeyPair(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepositoryPipelineKeyPair_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPipelineSshKeyPair.class, "pipeline-ssh-key-pair.json")));

        final BitbucketPipelineSshKeyPair result = api().updateRepositoryPipelineKeyPair(
                        "workspace", "repo_slug", PipelinesCatalogFixtures.updateRepositoryPipelineKeyPairPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelineSshKeyPair());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/pipelines_config/ssh/key_pair");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepositoryPipelineKeyPair_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRepositoryPipelineKeyPair(
                        "workspace", "repo_slug", PipelinesCatalogFixtures.updateRepositoryPipelineKeyPairPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateRepositoryPipelineKeyPair_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateRepositoryPipelineKeyPair("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepositoryPipelineKeyPair_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketUpdateRepositoryPipelineKeyPairPayload payload =
                PipelinesCatalogFixtures.updateRepositoryPipelineKeyPairPayload();

        final Throwable thrown = catchThrowable(() -> api.updateRepositoryPipelineKeyPair(value, "repo_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRepositoryPipelineKeyPair_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRepositoryPipelineKeyPair("workspace", "repo_slug");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/repositories/workspace/repo_slug/pipelines_config/ssh/key_pair");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRepositoryPipelineKeyPair_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteRepositoryPipelineKeyPair("workspace", "repo_slug"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRepositoryPipelineKeyPair_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteRepositoryPipelineKeyPair(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryPipelineKnownHosts_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPipelineKnownHosts.class, "paginated-pipeline-known-hosts.json")));

        final BitbucketPage<BitbucketPipelineKnownHost> page =
                api().listRepositoryPipelineKnownHosts("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PipelinesCatalogFixtures.paginatedPipelineKnownHosts()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listRepositoryPipelineKnownHosts_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPipelineKnownHosts.class, "paginated-pipeline-known-hosts.json")));

        final BitbucketPage<BitbucketPipelineKnownHost> page =
                api().listRepositoryPipelineKnownHosts("workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PipelinesCatalogFixtures.paginatedPipelineKnownHosts()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listRepositoryPipelineKnownHosts_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRepositoryPipelineKnownHosts("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepositoryPipelineKnownHosts_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryPipelineKnownHosts(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepositoryPipelineKnownHost_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPipelineKnownHost.class, "pipeline-known-host.json")));

        final BitbucketPipelineKnownHost result = api().createRepositoryPipelineKnownHost(
                        "workspace", "repo_slug", PipelinesCatalogFixtures.createRepositoryPipelineKnownHostPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelineKnownHost());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRepositoryPipelineKnownHost_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRepositoryPipelineKnownHost(
                        "workspace", "repo_slug", PipelinesCatalogFixtures.createRepositoryPipelineKnownHostPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createRepositoryPipelineKnownHost_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createRepositoryPipelineKnownHost("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepositoryPipelineKnownHost_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketCreateRepositoryPipelineKnownHostPayload payload =
                PipelinesCatalogFixtures.createRepositoryPipelineKnownHostPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createRepositoryPipelineKnownHost(value, "repo_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoryPipelineKnownHost_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPipelineKnownHost.class, "pipeline-known-host.json")));

        final Optional<BitbucketPipelineKnownHost> result =
                api().getRepositoryPipelineKnownHost("workspace", "repo_slug", "known_host_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PipelinesCatalogFixtures.pipelineKnownHost());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "GET /2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts/known_host_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepositoryPipelineKnownHost_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketPipelineKnownHost> result =
                api().getRepositoryPipelineKnownHost("workspace", "repo_slug", "known_host_uuid");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepositoryPipelineKnownHost_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getRepositoryPipelineKnownHost(value, "repo_slug", "known_host_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepositoryPipelineKnownHost_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPipelineKnownHost.class, "pipeline-known-host.json")));

        final BitbucketPipelineKnownHost result = api().updateRepositoryPipelineKnownHost(
                        "workspace",
                        "repo_slug",
                        "known_host_uuid",
                        PipelinesCatalogFixtures.updateRepositoryPipelineKnownHostPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelineKnownHost());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts/known_host_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepositoryPipelineKnownHost_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRepositoryPipelineKnownHost(
                        "workspace",
                        "repo_slug",
                        "known_host_uuid",
                        PipelinesCatalogFixtures.updateRepositoryPipelineKnownHostPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateRepositoryPipelineKnownHost_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateRepositoryPipelineKnownHost("workspace", "repo_slug", "known_host_uuid", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepositoryPipelineKnownHost_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketUpdateRepositoryPipelineKnownHostPayload payload =
                PipelinesCatalogFixtures.updateRepositoryPipelineKnownHostPayload();

        final Throwable thrown = catchThrowable(
                () -> api.updateRepositoryPipelineKnownHost(value, "repo_slug", "known_host_uuid", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRepositoryPipelineKnownHost_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRepositoryPipelineKnownHost("workspace", "repo_slug", "known_host_uuid");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE"
                                    + " /2.0/repositories/workspace/repo_slug/pipelines_config/ssh/known_hosts/known_host_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRepositoryPipelineKnownHost_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteRepositoryPipelineKnownHost("workspace", "repo_slug", "known_host_uuid"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRepositoryPipelineKnownHost_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteRepositoryPipelineKnownHost(value, "repo_slug", "known_host_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryPipelineVariables_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPipelineVariables.class, "paginated-pipeline-variables.json")));

        final BitbucketPage<BitbucketPipelineVariable> page =
                api().listRepositoryPipelineVariables("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PipelinesCatalogFixtures.paginatedPipelineVariables()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines_config/variables");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listRepositoryPipelineVariables_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPipelineVariables.class, "paginated-pipeline-variables.json")));

        final BitbucketPage<BitbucketPipelineVariable> page =
                api().listRepositoryPipelineVariables("workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PipelinesCatalogFixtures.paginatedPipelineVariables()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines_config/variables");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listRepositoryPipelineVariables_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRepositoryPipelineVariables("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepositoryPipelineVariables_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryPipelineVariables(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepositoryPipelineVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = api().createRepositoryPipelineVariable(
                        "workspace", "repo_slug", PipelinesCatalogFixtures.createRepositoryPipelineVariablePayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/pipelines_config/variables");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRepositoryPipelineVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRepositoryPipelineVariable(
                        "workspace", "repo_slug", PipelinesCatalogFixtures.createRepositoryPipelineVariablePayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createRepositoryPipelineVariable_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createRepositoryPipelineVariable("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepositoryPipelineVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketCreateRepositoryPipelineVariablePayload payload =
                PipelinesCatalogFixtures.createRepositoryPipelineVariablePayload();

        final Throwable thrown =
                catchThrowable(() -> api.createRepositoryPipelineVariable(value, "repo_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoryPipelineVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final Optional<BitbucketPipelineVariable> result =
                api().getRepositoryPipelineVariable("workspace", "repo_slug", "variable_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.pipelineVariable());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pipelines_config/variables/variable_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepositoryPipelineVariable_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketPipelineVariable> result =
                api().getRepositoryPipelineVariable("workspace", "repo_slug", "variable_uuid");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepositoryPipelineVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getRepositoryPipelineVariable(value, "repo_slug", "variable_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepositoryPipelineVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = api().updateRepositoryPipelineVariable(
                        "workspace",
                        "repo_slug",
                        "variable_uuid",
                        PipelinesCatalogFixtures.updateRepositoryPipelineVariablePayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/pipelines_config/variables/variable_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepositoryPipelineVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRepositoryPipelineVariable(
                        "workspace",
                        "repo_slug",
                        "variable_uuid",
                        PipelinesCatalogFixtures.updateRepositoryPipelineVariablePayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateRepositoryPipelineVariable_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateRepositoryPipelineVariable("workspace", "repo_slug", "variable_uuid", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepositoryPipelineVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketUpdateRepositoryPipelineVariablePayload payload =
                PipelinesCatalogFixtures.updateRepositoryPipelineVariablePayload();

        final Throwable thrown = catchThrowable(
                () -> api.updateRepositoryPipelineVariable(value, "repo_slug", "variable_uuid", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRepositoryPipelineVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRepositoryPipelineVariable("workspace", "repo_slug", "variable_uuid");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/repositories/workspace/repo_slug/pipelines_config/variables/variable_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRepositoryPipelineVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteRepositoryPipelineVariable("workspace", "repo_slug", "variable_uuid"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRepositoryPipelineVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteRepositoryPipelineVariable(value, "repo_slug", "variable_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPipelineVariablesForTeam_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPipelineVariables.class, "paginated-pipeline-variables.json")));

        final BitbucketPage<BitbucketPipelineVariable> page = api().listPipelineVariablesForTeam("username");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PipelinesCatalogFixtures.paginatedPipelineVariables()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/teams/username/pipelines_config/variables");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listPipelineVariablesForTeam_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPipelineVariables.class, "paginated-pipeline-variables.json")));

        final BitbucketPage<BitbucketPipelineVariable> page =
                api().listPipelineVariablesForTeam("username", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PipelinesCatalogFixtures.paginatedPipelineVariables()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/teams/username/pipelines_config/variables");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listPipelineVariablesForTeam_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPipelineVariablesForTeam("username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPipelineVariablesForTeam_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPipelineVariablesForTeam(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createPipelineVariableForTeam_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = api().createPipelineVariableForTeam(
                        "username", PipelinesCatalogFixtures.createPipelineVariableForTeamPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/teams/username/pipelines_config/variables");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createPipelineVariableForTeam_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createPipelineVariableForTeam(
                        "username", PipelinesCatalogFixtures.createPipelineVariableForTeamPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createPipelineVariableForTeam_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createPipelineVariableForTeam("username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createPipelineVariableForTeam_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketCreatePipelineVariableForTeamPayload payload =
                PipelinesCatalogFixtures.createPipelineVariableForTeamPayload();

        final Throwable thrown = catchThrowable(() -> api.createPipelineVariableForTeam(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createPipelineVariableForTeamWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = api().createPipelineVariableForTeam("username");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/teams/username/pipelines_config/variables");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createPipelineVariableForTeamWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createPipelineVariableForTeam("username"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createPipelineVariableForTeamWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createPipelineVariableForTeam(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPipelineVariableForTeam_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final Optional<BitbucketPipelineVariable> result =
                api().getPipelineVariableForTeam("username", "variable_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.pipelineVariable());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/teams/username/pipelines_config/variables/variable_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPipelineVariableForTeam_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketPipelineVariable> result =
                api().getPipelineVariableForTeam("username", "variable_uuid");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPipelineVariableForTeam_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPipelineVariableForTeam(value, "variable_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePipelineVariableForTeam_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = api().updatePipelineVariableForTeam(
                        "username", "variable_uuid", PipelinesCatalogFixtures.updatePipelineVariableForTeamPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/teams/username/pipelines_config/variables/variable_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updatePipelineVariableForTeam_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updatePipelineVariableForTeam(
                        "username", "variable_uuid", PipelinesCatalogFixtures.updatePipelineVariableForTeamPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updatePipelineVariableForTeam_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updatePipelineVariableForTeam("username", "variable_uuid", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePipelineVariableForTeam_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketUpdatePipelineVariableForTeamPayload payload =
                PipelinesCatalogFixtures.updatePipelineVariableForTeamPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updatePipelineVariableForTeam(value, "variable_uuid", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deletePipelineVariableForTeam_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deletePipelineVariableForTeam("username", "variable_uuid");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/teams/username/pipelines_config/variables/variable_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deletePipelineVariableForTeam_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deletePipelineVariableForTeam("username", "variable_uuid"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deletePipelineVariableForTeam_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deletePipelineVariableForTeam(value, "variable_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPipelineVariablesForUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPipelineVariables.class, "paginated-pipeline-variables.json")));

        final BitbucketPage<BitbucketPipelineVariable> page = api().listPipelineVariablesForUser("selected_user");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PipelinesCatalogFixtures.paginatedPipelineVariables()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/users/selected_user/pipelines_config/variables");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listPipelineVariablesForUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPipelineVariables.class, "paginated-pipeline-variables.json")));

        final BitbucketPage<BitbucketPipelineVariable> page =
                api().listPipelineVariablesForUser("selected_user", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PipelinesCatalogFixtures.paginatedPipelineVariables()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/users/selected_user/pipelines_config/variables");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listPipelineVariablesForUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPipelineVariablesForUser("selected_user", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPipelineVariablesForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPipelineVariablesForUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createPipelineVariableForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = api().createPipelineVariableForUser(
                        "selected_user", PipelinesCatalogFixtures.createPipelineVariableForUserPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/users/selected_user/pipelines_config/variables");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createPipelineVariableForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createPipelineVariableForUser(
                        "selected_user", PipelinesCatalogFixtures.createPipelineVariableForUserPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createPipelineVariableForUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createPipelineVariableForUser("selected_user", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createPipelineVariableForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketCreatePipelineVariableForUserPayload payload =
                PipelinesCatalogFixtures.createPipelineVariableForUserPayload();

        final Throwable thrown = catchThrowable(() -> api.createPipelineVariableForUser(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createPipelineVariableForUserWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = api().createPipelineVariableForUser("selected_user");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/users/selected_user/pipelines_config/variables");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createPipelineVariableForUserWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createPipelineVariableForUser("selected_user"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createPipelineVariableForUserWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createPipelineVariableForUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPipelineVariableForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final Optional<BitbucketPipelineVariable> result =
                api().getPipelineVariableForUser("selected_user", "variable_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.pipelineVariable());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/users/selected_user/pipelines_config/variables/variable_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPipelineVariableForUser_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketPipelineVariable> result =
                api().getPipelineVariableForUser("selected_user", "variable_uuid");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPipelineVariableForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPipelineVariableForUser(value, "variable_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePipelineVariableForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = api().updatePipelineVariableForUser(
                        "selected_user",
                        "variable_uuid",
                        PipelinesCatalogFixtures.updatePipelineVariableForUserPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/users/selected_user/pipelines_config/variables/variable_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updatePipelineVariableForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updatePipelineVariableForUser(
                        "selected_user",
                        "variable_uuid",
                        PipelinesCatalogFixtures.updatePipelineVariableForUserPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updatePipelineVariableForUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updatePipelineVariableForUser("selected_user", "variable_uuid", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePipelineVariableForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketUpdatePipelineVariableForUserPayload payload =
                PipelinesCatalogFixtures.updatePipelineVariableForUserPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updatePipelineVariableForUser(value, "variable_uuid", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deletePipelineVariableForUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deletePipelineVariableForUser("selected_user", "variable_uuid");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/users/selected_user/pipelines_config/variables/variable_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deletePipelineVariableForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deletePipelineVariableForUser("selected_user", "variable_uuid"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deletePipelineVariableForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deletePipelineVariableForUser(value, "variable_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getOidcConfiguration_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketGetOidcConfigurationResponse.class, "get-oidc-configuration-response.json")));

        final Optional<BitbucketGetOidcConfigurationResponse> result = api().getOidcConfiguration("workspace");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PipelinesCatalogFixtures.getOidcConfigurationResponse());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "GET /2.0/workspaces/workspace/pipelines-config/identity/oidc/.well-known/openid-configuration");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getOidcConfiguration_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketGetOidcConfigurationResponse> result = api().getOidcConfiguration("workspace");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOidcConfiguration_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOidcConfiguration(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getOidcKeys_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketGetOidcKeysResponse.class, "get-oidc-keys-response.json")));

        final Optional<BitbucketGetOidcKeysResponse> result = api().getOidcKeys("workspace");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PipelinesCatalogFixtures.getOidcKeysResponse());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/pipelines-config/identity/oidc/keys.json");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getOidcKeys_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketGetOidcKeysResponse> result = api().getOidcKeys("workspace");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOidcKeys_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOidcKeys(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkspaceRunners_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPipelineRunners.class, "paginated-pipeline-runners.json")));

        final BitbucketPage<BitbucketPipelineRunner> page = api().listWorkspaceRunners("workspace");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            PipelinesCatalogFixtures.paginatedPipelineRunners().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/pipelines-config/runners");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listWorkspaceRunners_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPipelineRunners.class, "paginated-pipeline-runners.json")));

        final BitbucketPage<BitbucketPipelineRunner> page =
                api().listWorkspaceRunners("workspace", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            PipelinesCatalogFixtures.paginatedPipelineRunners().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/pipelines-config/runners");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listWorkspaceRunners_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkspaceRunners("workspace", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWorkspaceRunners_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkspaceRunners(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createWorkspaceRunner_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPipelineRunner.class, "pipeline-runner.json")));

        final BitbucketPipelineRunner result =
                api().createWorkspaceRunner("workspace", PipelinesCatalogFixtures.createWorkspaceRunnerPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelineRunner());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/workspaces/workspace/pipelines-config/runners");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createWorkspaceRunner_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().createWorkspaceRunner("workspace", PipelinesCatalogFixtures.createWorkspaceRunnerPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createWorkspaceRunner_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createWorkspaceRunner("workspace", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createWorkspaceRunner_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketCreateWorkspaceRunnerPayload payload = PipelinesCatalogFixtures.createWorkspaceRunnerPayload();

        final Throwable thrown = catchThrowable(() -> api.createWorkspaceRunner(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWorkspaceRunner_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPipelineRunner.class, "pipeline-runner.json")));

        final Optional<BitbucketPipelineRunner> result = api().getWorkspaceRunner("workspace", "runner_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PipelinesCatalogFixtures.pipelineRunner());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/pipelines-config/runners/runner_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWorkspaceRunner_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketPipelineRunner> result = api().getWorkspaceRunner("workspace", "runner_uuid");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getWorkspaceRunner_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getWorkspaceRunner(value, "runner_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWorkspaceRunner_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPipelineRunner.class, "pipeline-runner.json")));

        final BitbucketPipelineRunner result = api().updateWorkspaceRunner(
                        "workspace", "runner_uuid", PipelinesCatalogFixtures.updateWorkspaceRunnerPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PipelinesCatalogFixtures.pipelineRunner());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/workspaces/workspace/pipelines-config/runners/runner_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateWorkspaceRunner_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateWorkspaceRunner(
                        "workspace", "runner_uuid", PipelinesCatalogFixtures.updateWorkspaceRunnerPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateWorkspaceRunner_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateWorkspaceRunner("workspace", "runner_uuid", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWorkspaceRunner_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketUpdateWorkspaceRunnerPayload payload = PipelinesCatalogFixtures.updateWorkspaceRunnerPayload();

        final Throwable thrown = catchThrowable(() -> api.updateWorkspaceRunner(value, "runner_uuid", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteWorkspaceRunner_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteWorkspaceRunner("workspace", "runner_uuid");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/workspaces/workspace/pipelines-config/runners/runner_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteWorkspaceRunner_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteWorkspaceRunner("workspace", "runner_uuid"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteWorkspaceRunner_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteWorkspaceRunner(value, "runner_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPipelineVariablesForWorkspace_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPipelineVariables.class, "paginated-pipeline-variables.json")));

        final BitbucketPage<BitbucketPipelineVariable> page = api().listPipelineVariablesForWorkspace("workspace");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PipelinesCatalogFixtures.paginatedPipelineVariables()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/pipelines-config/variables");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listPipelineVariablesForWorkspace_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPipelineVariables.class, "paginated-pipeline-variables.json")));

        final BitbucketPage<BitbucketPipelineVariable> page =
                api().listPipelineVariablesForWorkspace("workspace", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PipelinesCatalogFixtures.paginatedPipelineVariables()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/pipelines-config/variables");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listPipelineVariablesForWorkspace_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPipelineVariablesForWorkspace("workspace", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPipelineVariablesForWorkspace_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPipelineVariablesForWorkspace(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createPipelineVariableForWorkspace_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = api().createPipelineVariableForWorkspace(
                        "workspace", PipelinesCatalogFixtures.createPipelineVariableForWorkspacePayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/workspaces/workspace/pipelines-config/variables");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createPipelineVariableForWorkspace_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createPipelineVariableForWorkspace(
                        "workspace", PipelinesCatalogFixtures.createPipelineVariableForWorkspacePayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createPipelineVariableForWorkspace_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createPipelineVariableForWorkspace("workspace", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createPipelineVariableForWorkspace_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketCreatePipelineVariableForWorkspacePayload payload =
                PipelinesCatalogFixtures.createPipelineVariableForWorkspacePayload();

        final Throwable thrown = catchThrowable(() -> api.createPipelineVariableForWorkspace(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createPipelineVariableForWorkspaceWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = api().createPipelineVariableForWorkspace("workspace");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/workspaces/workspace/pipelines-config/variables");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createPipelineVariableForWorkspaceWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createPipelineVariableForWorkspace("workspace"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createPipelineVariableForWorkspaceWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createPipelineVariableForWorkspace(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPipelineVariableForWorkspace_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final Optional<BitbucketPipelineVariable> result =
                api().getPipelineVariableForWorkspace("workspace", "variable_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.pipelineVariable());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/pipelines-config/variables/variable_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPipelineVariableForWorkspace_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketPipelineVariable> result =
                api().getPipelineVariableForWorkspace("workspace", "variable_uuid");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPipelineVariableForWorkspace_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPipelineVariableForWorkspace(value, "variable_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePipelineVariableForWorkspace_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPipelineVariable.class, "pipeline-variable.json")));

        final BitbucketPipelineVariable result = api().updatePipelineVariableForWorkspace(
                        "workspace",
                        "variable_uuid",
                        PipelinesCatalogFixtures.updatePipelineVariableForWorkspacePayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pipelineVariable());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/workspaces/workspace/pipelines-config/variables/variable_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updatePipelineVariableForWorkspace_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updatePipelineVariableForWorkspace(
                        "workspace",
                        "variable_uuid",
                        PipelinesCatalogFixtures.updatePipelineVariableForWorkspacePayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updatePipelineVariableForWorkspace_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updatePipelineVariableForWorkspace("workspace", "variable_uuid", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePipelineVariableForWorkspace_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();
        final BitbucketUpdatePipelineVariableForWorkspacePayload payload =
                PipelinesCatalogFixtures.updatePipelineVariableForWorkspacePayload();

        final Throwable thrown =
                catchThrowable(() -> api.updatePipelineVariableForWorkspace(value, "variable_uuid", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deletePipelineVariableForWorkspace_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deletePipelineVariableForWorkspace("workspace", "variable_uuid");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/workspaces/workspace/pipelines-config/variables/variable_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deletePipelineVariableForWorkspace_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deletePipelineVariableForWorkspace("workspace", "variable_uuid"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deletePipelineVariableForWorkspace_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPipelinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deletePipelineVariableForWorkspace(value, "variable_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }
}
