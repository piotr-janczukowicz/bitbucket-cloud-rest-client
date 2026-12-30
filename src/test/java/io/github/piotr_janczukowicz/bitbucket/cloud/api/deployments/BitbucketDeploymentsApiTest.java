package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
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
class BitbucketDeploymentsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private BitbucketDeploymentsApi api() {
        return new BitbucketDeploymentsApi(BitbucketApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketDeploymentsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listRepositoryDeployKeys_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedDeployKeys.class, "paginated-deploy-keys.json")));

        final BitbucketPage<BitbucketDeployKey> page = api().listRepositoryDeployKeys("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            DeploymentsCatalogFixtures.paginatedDeployKeys().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/deploy-keys");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listRepositoryDeployKeys_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedDeployKeys.class, "paginated-deploy-keys.json")));

        final BitbucketPage<BitbucketDeployKey> page =
                api().listRepositoryDeployKeys("workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            DeploymentsCatalogFixtures.paginatedDeployKeys().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/deploy-keys");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listRepositoryDeployKeys_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketDeploymentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryDeployKeys("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepositoryDeployKeys_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketDeploymentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryDeployKeys(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepositoryDeployKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketDeployKey.class, "deploy-key.json")));

        final BitbucketDeployKey result = api().createRepositoryDeployKey(
                        "workspace", "repo_slug", DeploymentsCatalogFixtures.createRepositoryDeployKeyPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DeploymentsCatalogFixtures.deployKey());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/deploy-keys");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRepositoryDeployKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRepositoryDeployKey(
                        "workspace", "repo_slug", DeploymentsCatalogFixtures.createRepositoryDeployKeyPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createRepositoryDeployKey_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketDeploymentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRepositoryDeployKey("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepositoryDeployKey_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketDeploymentsApi api = api();
        final BitbucketCreateRepositoryDeployKeyPayload payload =
                DeploymentsCatalogFixtures.createRepositoryDeployKeyPayload();

        final Throwable thrown = catchThrowable(() -> api.createRepositoryDeployKey(value, "repo_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoryDeployKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketDeployKey.class, "deploy-key.json")));

        final Optional<BitbucketDeployKey> result = api().getRepositoryDeployKey("workspace", "repo_slug", "key_id");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(DeploymentsCatalogFixtures.deployKey());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/deploy-keys/key_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepositoryDeployKey_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketDeployKey> result = api().getRepositoryDeployKey("workspace", "repo_slug", "key_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepositoryDeployKey_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketDeploymentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepositoryDeployKey(value, "repo_slug", "key_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepositoryDeployKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketDeployKey.class, "deploy-key.json")));

        final BitbucketDeployKey result = api().updateRepositoryDeployKey(
                        "workspace",
                        "repo_slug",
                        "key_id",
                        DeploymentsCatalogFixtures.updateRepositoryDeployKeyPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DeploymentsCatalogFixtures.deployKey());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/deploy-keys/key_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepositoryDeployKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRepositoryDeployKey(
                        "workspace",
                        "repo_slug",
                        "key_id",
                        DeploymentsCatalogFixtures.updateRepositoryDeployKeyPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateRepositoryDeployKey_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketDeploymentsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateRepositoryDeployKey("workspace", "repo_slug", "key_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepositoryDeployKey_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketDeploymentsApi api = api();
        final BitbucketUpdateRepositoryDeployKeyPayload payload =
                DeploymentsCatalogFixtures.updateRepositoryDeployKeyPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateRepositoryDeployKey(value, "repo_slug", "key_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRepositoryDeployKey_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRepositoryDeployKey("workspace", "repo_slug", "key_id");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/repositories/workspace/repo_slug/deploy-keys/key_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRepositoryDeployKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteRepositoryDeployKey("workspace", "repo_slug", "key_id"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRepositoryDeployKey_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketDeploymentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteRepositoryDeployKey(value, "repo_slug", "key_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDeploymentsForRepository_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedDeployments.class, "paginated-deployments.json")));

        final BitbucketPage<BitbucketDeployment> page = api().listDeploymentsForRepository("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            DeploymentsCatalogFixtures.paginatedDeployments().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/deployments");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listDeploymentsForRepository_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedDeployments.class, "paginated-deployments.json")));

        final BitbucketPage<BitbucketDeployment> page =
                api().listDeploymentsForRepository("workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            DeploymentsCatalogFixtures.paginatedDeployments().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/deployments");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listDeploymentsForRepository_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketDeploymentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDeploymentsForRepository("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listDeploymentsForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketDeploymentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDeploymentsForRepository(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getDeploymentForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketDeployment.class, "deployment.json")));

        final Optional<BitbucketDeployment> result =
                api().getDeploymentForRepository("workspace", "repo_slug", "deployment_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(DeploymentsCatalogFixtures.deployment());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/deployments/deployment_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getDeploymentForRepository_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketDeployment> result =
                api().getDeploymentForRepository("workspace", "repo_slug", "deployment_uuid");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getDeploymentForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketDeploymentsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getDeploymentForRepository(value, "repo_slug", "deployment_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEnvironmentsForRepository_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedEnvironments.class, "paginated-environments.json")));

        final BitbucketPage<BitbucketDeploymentEnvironment> page =
                api().listEnvironmentsForRepository("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            DeploymentsCatalogFixtures.paginatedEnvironments().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/environments");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listEnvironmentsForRepository_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedEnvironments.class, "paginated-environments.json")));

        final BitbucketPage<BitbucketDeploymentEnvironment> page =
                api().listEnvironmentsForRepository("workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            DeploymentsCatalogFixtures.paginatedEnvironments().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/environments");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listEnvironmentsForRepository_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketDeploymentsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listEnvironmentsForRepository("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listEnvironmentsForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketDeploymentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listEnvironmentsForRepository(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createEnvironment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketDeploymentEnvironment.class, "deployment-environment.json")));

        final BitbucketDeploymentEnvironment result = api().createEnvironment(
                        "workspace", "repo_slug", DeploymentsCatalogFixtures.createEnvironmentPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DeploymentsCatalogFixtures.deploymentEnvironment());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/environments");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createEnvironment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createEnvironment(
                        "workspace", "repo_slug", DeploymentsCatalogFixtures.createEnvironmentPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createEnvironment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketDeploymentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createEnvironment("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createEnvironment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketDeploymentsApi api = api();
        final BitbucketCreateEnvironmentPayload payload = DeploymentsCatalogFixtures.createEnvironmentPayload();

        final Throwable thrown = catchThrowable(() -> api.createEnvironment(value, "repo_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getEnvironmentForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketDeploymentEnvironment.class, "deployment-environment.json")));

        final Optional<BitbucketDeploymentEnvironment> result =
                api().getEnvironmentForRepository("workspace", "repo_slug", "environment_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(DeploymentsCatalogFixtures.deploymentEnvironment());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/environments/environment_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getEnvironmentForRepository_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketDeploymentEnvironment> result =
                api().getEnvironmentForRepository("workspace", "repo_slug", "environment_uuid");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getEnvironmentForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketDeploymentsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getEnvironmentForRepository(value, "repo_slug", "environment_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteEnvironmentForRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteEnvironmentForRepository("workspace", "repo_slug", "environment_uuid");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/repositories/workspace/repo_slug/environments/environment_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteEnvironmentForRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteEnvironmentForRepository("workspace", "repo_slug", "environment_uuid"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteEnvironmentForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketDeploymentsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteEnvironmentForRepository(value, "repo_slug", "environment_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateEnvironmentForRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateEnvironmentForRepository("workspace", "repo_slug", "environment_uuid");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/environments/environment_uuid/changes");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateEnvironmentForRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().updateEnvironmentForRepository("workspace", "repo_slug", "environment_uuid"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateEnvironmentForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketDeploymentsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateEnvironmentForRepository(value, "repo_slug", "environment_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listProjectDeployKeys_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedProjectDeployKeys.class, "paginated-project-deploy-keys.json")));

        final BitbucketPage<BitbucketProjectDeployKey> page = api().listProjectDeployKeys("workspace", "project_key");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(DeploymentsCatalogFixtures.paginatedProjectDeployKeys()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/projects/project_key/deploy-keys");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listProjectDeployKeys_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedProjectDeployKeys.class, "paginated-project-deploy-keys.json")));

        final BitbucketPage<BitbucketProjectDeployKey> page =
                api().listProjectDeployKeys("workspace", "project_key", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(DeploymentsCatalogFixtures.paginatedProjectDeployKeys()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/projects/project_key/deploy-keys");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listProjectDeployKeys_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketDeploymentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listProjectDeployKeys("workspace", "project_key", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listProjectDeployKeys_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketDeploymentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listProjectDeployKeys(value, "project_key"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createProjectDeployKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketProjectDeployKey.class, "project-deploy-key.json")));

        final BitbucketProjectDeployKey result = api().createProjectDeployKey(
                        "workspace", "project_key", DeploymentsCatalogFixtures.createProjectDeployKeyPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DeploymentsCatalogFixtures.projectDeployKey());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/workspaces/workspace/projects/project_key/deploy-keys");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createProjectDeployKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createProjectDeployKey(
                        "workspace", "project_key", DeploymentsCatalogFixtures.createProjectDeployKeyPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createProjectDeployKey_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketDeploymentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createProjectDeployKey("workspace", "project_key", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createProjectDeployKey_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketDeploymentsApi api = api();
        final BitbucketCreateProjectDeployKeyPayload payload =
                DeploymentsCatalogFixtures.createProjectDeployKeyPayload();

        final Throwable thrown = catchThrowable(() -> api.createProjectDeployKey(value, "project_key", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getProjectDeployKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketProjectDeployKey.class, "project-deploy-key.json")));

        final Optional<BitbucketProjectDeployKey> result =
                api().getProjectDeployKey("workspace", "project_key", "key_id");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(DeploymentsCatalogFixtures.projectDeployKey());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/projects/project_key/deploy-keys/key_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getProjectDeployKey_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketProjectDeployKey> result =
                api().getProjectDeployKey("workspace", "project_key", "key_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getProjectDeployKey_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketDeploymentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getProjectDeployKey(value, "project_key", "key_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteProjectDeployKey_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteProjectDeployKey("workspace", "project_key", "key_id");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/workspaces/workspace/projects/project_key/deploy-keys/key_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteProjectDeployKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteProjectDeployKey("workspace", "project_key", "key_id"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteProjectDeployKey_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketDeploymentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteProjectDeployKey(value, "project_key", "key_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }
}
