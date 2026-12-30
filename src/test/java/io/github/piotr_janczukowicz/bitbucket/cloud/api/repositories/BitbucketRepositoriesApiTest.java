package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedAccounts;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedRepositoryPermissions;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedWebhookSubscriptions;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepository;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepositoryPermission;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhookSubscription;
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
class BitbucketRepositoriesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private BitbucketRepositoriesApi api() {
        return new BitbucketRepositoriesApi(BitbucketApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketRepositoriesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listRepositoriesInWorkspace_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedRepositories.class, "paginated-repositories.json")));

        final BitbucketPage<BitbucketRepository> page = api().listRepositoriesInWorkspace("workspace");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            RepositoriesCatalogFixtures.paginatedRepositories().values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/repositories/workspace");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listRepositoriesInWorkspace_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedRepositories.class, "paginated-repositories.json")));

        final BitbucketPage<BitbucketRepository> page = api().listRepositoriesInWorkspace(
                        "workspace", RepositoriesCatalogFixtures.listRepositoriesInWorkspaceFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            RepositoriesCatalogFixtures.paginatedRepositories().values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/repositories/workspace");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("role", "admin");
        });
    }

    @Test
    void listRepositoriesInWorkspace_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedRepositories.class, "paginated-repositories.json")));

        final BitbucketPage<BitbucketRepository> page =
                api().listRepositoriesInWorkspace("workspace", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            RepositoriesCatalogFixtures.paginatedRepositories().values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/repositories/workspace");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listRepositoriesInWorkspace_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedRepositories.class, "paginated-repositories.json")));

        final BitbucketPage<BitbucketRepository> page = api().listRepositoriesInWorkspace(
                        "workspace",
                        RepositoriesCatalogFixtures.listRepositoriesInWorkspaceFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            RepositoriesCatalogFixtures.paginatedRepositories().values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/repositories/workspace");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("role", "admin");
        });
    }

    @Test
    void listRepositoriesInWorkspace_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listRepositoriesInWorkspace("workspace", (BitbucketListRepositoriesInWorkspaceFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoriesInWorkspace_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRepositoriesInWorkspace("workspace", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepositoriesInWorkspace_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoriesInWorkspace(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketRepository.class, "repository.json")));

        final Optional<BitbucketRepository> result = api().getRepository("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.repository());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepository_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketRepository> result = api().getRepository("workspace", "repo_slug");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepository(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketRepository.class, "repository.json")));

        final BitbucketRepository result =
                api().createRepository("workspace", "repo_slug", RepositoriesCatalogFixtures.createRepositoryPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.repository());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRepository(
                        "workspace", "repo_slug", RepositoriesCatalogFixtures.createRepositoryPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createRepository_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRepository("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketRepositoriesApi api = api();
        final BitbucketCreateRepositoryPayload payload = RepositoriesCatalogFixtures.createRepositoryPayload();

        final Throwable thrown = catchThrowable(() -> api.createRepository(value, "repo_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepositoryWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketRepository.class, "repository.json")));

        final BitbucketRepository result = api().createRepository("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.repository());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createRepositoryWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRepository("workspace", "repo_slug"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepositoryWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRepository(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketRepository.class, "repository.json")));

        final BitbucketRepository result =
                api().updateRepository("workspace", "repo_slug", RepositoriesCatalogFixtures.updateRepositoryPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.repository());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRepository(
                        "workspace", "repo_slug", RepositoriesCatalogFixtures.updateRepositoryPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateRepository_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateRepository("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketRepositoriesApi api = api();
        final BitbucketUpdateRepositoryPayload payload = RepositoriesCatalogFixtures.updateRepositoryPayload();

        final Throwable thrown = catchThrowable(() -> api.updateRepository(value, "repo_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepositoryWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketRepository.class, "repository.json")));

        final BitbucketRepository result = api().updateRepository("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.repository());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateRepositoryWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRepository("workspace", "repo_slug"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepositoryWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateRepository(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRepository("workspace", "repo_slug");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/repositories/workspace/repo_slug");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteRepository("workspace", "repo_slug"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void deleteRepository_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRepository("workspace", "repo_slug", RepositoriesCatalogFixtures.deleteRepositoryFilter());

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertThat(request.uri()).hasParameter("redirect_to", "redirect_to");
    }

    @Test
    void deleteRepository_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteRepository("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteRepository(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryForks_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedRepositories.class, "paginated-repositories.json")));

        final BitbucketPage<BitbucketRepository> page = api().listRepositoryForks("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            RepositoriesCatalogFixtures.paginatedRepositories().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/forks");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listRepositoryForks_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedRepositories.class, "paginated-repositories.json")));

        final BitbucketPage<BitbucketRepository> page = api().listRepositoryForks(
                        "workspace", "repo_slug", RepositoriesCatalogFixtures.listRepositoryForksFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            RepositoriesCatalogFixtures.paginatedRepositories().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/forks");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("role", "admin");
        });
    }

    @Test
    void listRepositoryForks_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedRepositories.class, "paginated-repositories.json")));

        final BitbucketPage<BitbucketRepository> page =
                api().listRepositoryForks("workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            RepositoriesCatalogFixtures.paginatedRepositories().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/forks");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listRepositoryForks_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedRepositories.class, "paginated-repositories.json")));

        final BitbucketPage<BitbucketRepository> page = api().listRepositoryForks(
                        "workspace",
                        "repo_slug",
                        RepositoriesCatalogFixtures.listRepositoryForksFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            RepositoriesCatalogFixtures.paginatedRepositories().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/forks");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("role", "admin");
        });
    }

    @Test
    void listRepositoryForks_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listRepositoryForks("workspace", "repo_slug", (BitbucketListRepositoryForksFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryForks_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRepositoryForks("workspace", "repo_slug", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepositoryForks_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryForks(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepositoryFork_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketRepository.class, "repository.json")));

        final BitbucketRepository result = api().createRepositoryFork(
                        "workspace", "repo_slug", RepositoriesCatalogFixtures.createRepositoryForkPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.repository());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/forks");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRepositoryFork_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRepositoryFork(
                        "workspace", "repo_slug", RepositoriesCatalogFixtures.createRepositoryForkPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createRepositoryFork_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRepositoryFork("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepositoryFork_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketRepositoriesApi api = api();
        final BitbucketCreateRepositoryForkPayload payload = RepositoriesCatalogFixtures.createRepositoryForkPayload();

        final Throwable thrown = catchThrowable(() -> api.createRepositoryFork(value, "repo_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepositoryForkWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketRepository.class, "repository.json")));

        final BitbucketRepository result = api().createRepositoryFork("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.repository());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/forks");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createRepositoryForkWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRepositoryFork("workspace", "repo_slug"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepositoryForkWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRepositoryFork(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryHooks_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedWebhookSubscriptions.class, "paginated-webhook-subscriptions.json")));

        final BitbucketPage<BitbucketWebhookSubscription> page = api().listRepositoryHooks("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CommonCatalogFixtures.paginatedWebhookSubscriptions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/hooks");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listRepositoryHooks_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedWebhookSubscriptions.class, "paginated-webhook-subscriptions.json")));

        final BitbucketPage<BitbucketWebhookSubscription> page =
                api().listRepositoryHooks("workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CommonCatalogFixtures.paginatedWebhookSubscriptions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/hooks");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listRepositoryHooks_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryHooks("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepositoryHooks_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryHooks(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepositoryHook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketWebhookSubscription.class, "webhook-subscription.json")));

        final BitbucketWebhookSubscription result = api().createRepositoryHook(
                        "workspace", "repo_slug", RepositoriesCatalogFixtures.createRepositoryHookPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.webhookSubscription());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/hooks");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRepositoryHook_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRepositoryHook(
                        "workspace", "repo_slug", RepositoriesCatalogFixtures.createRepositoryHookPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createRepositoryHook_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRepositoryHook("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepositoryHook_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketRepositoriesApi api = api();
        final BitbucketCreateRepositoryHookPayload payload = RepositoriesCatalogFixtures.createRepositoryHookPayload();

        final Throwable thrown = catchThrowable(() -> api.createRepositoryHook(value, "repo_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoryHook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketWebhookSubscription.class, "webhook-subscription.json")));

        final Optional<BitbucketWebhookSubscription> result = api().getRepositoryHook("workspace", "repo_slug", "uid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.webhookSubscription());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/hooks/uid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepositoryHook_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketWebhookSubscription> result = api().getRepositoryHook("workspace", "repo_slug", "uid");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepositoryHook_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepositoryHook(value, "repo_slug", "uid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepositoryHook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketWebhookSubscription.class, "webhook-subscription.json")));

        final BitbucketWebhookSubscription result = api().updateRepositoryHook(
                        "workspace", "repo_slug", "uid", RepositoriesCatalogFixtures.updateRepositoryHookPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.webhookSubscription());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/hooks/uid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepositoryHook_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRepositoryHook(
                        "workspace", "repo_slug", "uid", RepositoriesCatalogFixtures.updateRepositoryHookPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateRepositoryHook_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateRepositoryHook("workspace", "repo_slug", "uid", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepositoryHook_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketRepositoriesApi api = api();
        final BitbucketUpdateRepositoryHookPayload payload = RepositoriesCatalogFixtures.updateRepositoryHookPayload();

        final Throwable thrown = catchThrowable(() -> api.updateRepositoryHook(value, "repo_slug", "uid", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRepositoryHook_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRepositoryHook("workspace", "repo_slug", "uid");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/repositories/workspace/repo_slug/hooks/uid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRepositoryHook_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteRepositoryHook("workspace", "repo_slug", "uid"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRepositoryHook_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteRepositoryHook(value, "repo_slug", "uid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositorySettingsInheritance_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketRepositoryInheritanceState.class, "repository-inheritance-state.json")));

        final Optional<BitbucketRepositoryInheritanceState> result =
                api().getRepositorySettingsInheritance("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(RepositoriesCatalogFixtures.repositoryInheritanceState());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/override-settings");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepositorySettingsInheritance_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketRepositoryInheritanceState> result =
                api().getRepositorySettingsInheritance("workspace", "repo_slug");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepositorySettingsInheritance_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepositorySettingsInheritance(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepositorySettingsInheritance_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateRepositorySettingsInheritance(
                        "workspace",
                        "repo_slug",
                        RepositoriesCatalogFixtures.updateRepositorySettingsInheritancePayload());

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/override-settings");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"default_merge_strategy\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepositorySettingsInheritance_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRepositorySettingsInheritance(
                        "workspace",
                        "repo_slug",
                        RepositoriesCatalogFixtures.updateRepositorySettingsInheritancePayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateRepositorySettingsInheritance_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateRepositorySettingsInheritance("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepositorySettingsInheritance_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketRepositoriesApi api = api();
        final BitbucketUpdateRepositorySettingsInheritancePayload payload =
                RepositoriesCatalogFixtures.updateRepositorySettingsInheritancePayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateRepositorySettingsInheritance(value, "repo_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listExplicitGroupPermissionsForRepository_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedRepositoryGroupPermissions.class,
                                "paginated-repository-group-permissions.json")));

        final BitbucketPage<BitbucketRepositoryGroupPermission> page =
                api().listExplicitGroupPermissionsForRepository("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(RepositoriesCatalogFixtures.paginatedRepositoryGroupPermissions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/permissions-config/groups");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listExplicitGroupPermissionsForRepository_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedRepositoryGroupPermissions.class,
                                "paginated-repository-group-permissions.json")));

        final BitbucketPage<BitbucketRepositoryGroupPermission> page = api().listExplicitGroupPermissionsForRepository(
                        "workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(RepositoriesCatalogFixtures.paginatedRepositoryGroupPermissions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/permissions-config/groups");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listExplicitGroupPermissionsForRepository_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listExplicitGroupPermissionsForRepository("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listExplicitGroupPermissionsForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listExplicitGroupPermissionsForRepository(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getExplicitGroupPermissionForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketRepositoryGroupPermission.class, "repository-group-permission.json")));

        final Optional<BitbucketRepositoryGroupPermission> result =
                api().getExplicitGroupPermissionForRepository("workspace", "repo_slug", "group_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(RepositoriesCatalogFixtures.repositoryGroupPermission());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/permissions-config/groups/group_slug");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getExplicitGroupPermissionForRepository_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketRepositoryGroupPermission> result =
                api().getExplicitGroupPermissionForRepository("workspace", "repo_slug", "group_slug");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getExplicitGroupPermissionForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getExplicitGroupPermissionForRepository(value, "repo_slug", "group_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateExplicitGroupPermissionForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketRepositoryGroupPermission.class, "repository-group-permission.json")));

        final BitbucketRepositoryGroupPermission result = api().updateExplicitGroupPermissionForRepository(
                        "workspace",
                        "repo_slug",
                        "group_slug",
                        RepositoriesCatalogFixtures.updateExplicitGroupPermissionForRepositoryPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(RepositoriesCatalogFixtures.repositoryGroupPermission());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/permissions-config/groups/group_slug");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"permission\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateExplicitGroupPermissionForRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateExplicitGroupPermissionForRepository(
                        "workspace",
                        "repo_slug",
                        "group_slug",
                        RepositoriesCatalogFixtures.updateExplicitGroupPermissionForRepositoryPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateExplicitGroupPermissionForRepository_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateExplicitGroupPermissionForRepository("workspace", "repo_slug", "group_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateExplicitGroupPermissionForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketRepositoriesApi api = api();
        final BitbucketUpdateExplicitGroupPermissionForRepositoryPayload payload =
                RepositoriesCatalogFixtures.updateExplicitGroupPermissionForRepositoryPayload();

        final Throwable thrown = catchThrowable(
                () -> api.updateExplicitGroupPermissionForRepository(value, "repo_slug", "group_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteExplicitGroupPermissionForRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteExplicitGroupPermissionForRepository("workspace", "repo_slug", "group_slug");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/repositories/workspace/repo_slug/permissions-config/groups/group_slug");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteExplicitGroupPermissionForRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteExplicitGroupPermissionForRepository("workspace", "repo_slug", "group_slug"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteExplicitGroupPermissionForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteExplicitGroupPermissionForRepository(value, "repo_slug", "group_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listExplicitUserPermissionsForRepository_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedRepositoryUserPermissions.class,
                                "paginated-repository-user-permissions.json")));

        final BitbucketPage<BitbucketRepositoryUserPermission> page =
                api().listExplicitUserPermissionsForRepository("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(RepositoriesCatalogFixtures.paginatedRepositoryUserPermissions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/permissions-config/users");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listExplicitUserPermissionsForRepository_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedRepositoryUserPermissions.class,
                                "paginated-repository-user-permissions.json")));

        final BitbucketPage<BitbucketRepositoryUserPermission> page = api().listExplicitUserPermissionsForRepository(
                        "workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(RepositoriesCatalogFixtures.paginatedRepositoryUserPermissions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/permissions-config/users");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listExplicitUserPermissionsForRepository_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listExplicitUserPermissionsForRepository("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listExplicitUserPermissionsForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listExplicitUserPermissionsForRepository(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getExplicitUserPermissionForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketRepositoryUserPermission.class, "repository-user-permission.json")));

        final Optional<BitbucketRepositoryUserPermission> result =
                api().getExplicitUserPermissionForRepository("workspace", "repo_slug", "selected_user_id");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(RepositoriesCatalogFixtures.repositoryUserPermission());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/permissions-config/users/selected_user_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getExplicitUserPermissionForRepository_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketRepositoryUserPermission> result =
                api().getExplicitUserPermissionForRepository("workspace", "repo_slug", "selected_user_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getExplicitUserPermissionForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getExplicitUserPermissionForRepository(value, "repo_slug", "selected_user_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateExplicitUserPermissionForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketRepositoryUserPermission.class, "repository-user-permission.json")));

        final BitbucketRepositoryUserPermission result = api().updateExplicitUserPermissionForRepository(
                        "workspace",
                        "repo_slug",
                        "selected_user_id",
                        RepositoriesCatalogFixtures.updateExplicitUserPermissionForRepositoryPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(RepositoriesCatalogFixtures.repositoryUserPermission());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/permissions-config/users/selected_user_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"permission\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateExplicitUserPermissionForRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateExplicitUserPermissionForRepository(
                        "workspace",
                        "repo_slug",
                        "selected_user_id",
                        RepositoriesCatalogFixtures.updateExplicitUserPermissionForRepositoryPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateExplicitUserPermissionForRepository_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.updateExplicitUserPermissionForRepository("workspace", "repo_slug", "selected_user_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateExplicitUserPermissionForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketRepositoriesApi api = api();
        final BitbucketUpdateExplicitUserPermissionForRepositoryPayload payload =
                RepositoriesCatalogFixtures.updateExplicitUserPermissionForRepositoryPayload();

        final Throwable thrown = catchThrowable(
                () -> api.updateExplicitUserPermissionForRepository(value, "repo_slug", "selected_user_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteExplicitUserPermissionForRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteExplicitUserPermissionForRepository("workspace", "repo_slug", "selected_user_id");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /2.0/repositories/workspace/repo_slug/permissions-config/users/selected_user_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteExplicitUserPermissionForRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteExplicitUserPermissionForRepository("workspace", "repo_slug", "selected_user_id"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteExplicitUserPermissionForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.deleteExplicitUserPermissionForRepository(value, "repo_slug", "selected_user_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryWatchers_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedAccounts.class, "paginated-accounts.json")));

        final BitbucketPage<BitbucketAccount> page = api().listRepositoryWatchers("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedAccounts().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/watchers");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listRepositoryWatchers_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedAccounts.class, "paginated-accounts.json")));

        final BitbucketPage<BitbucketAccount> page =
                api().listRepositoryWatchers("workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedAccounts().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/watchers");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listRepositoryWatchers_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryWatchers("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepositoryWatchers_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryWatchers(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryPermissionsInWorkspaceForUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedRepositoryPermissions.class,
                                "paginated-repository-permissions.json")));

        final BitbucketPage<BitbucketRepositoryPermission> page =
                api().listRepositoryPermissionsInWorkspaceForUser("workspace");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CommonCatalogFixtures.paginatedRepositoryPermissions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/user/workspaces/workspace/permissions/repositories");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listRepositoryPermissionsInWorkspaceForUser_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedRepositoryPermissions.class,
                                "paginated-repository-permissions.json")));

        final BitbucketPage<BitbucketRepositoryPermission> page = api().listRepositoryPermissionsInWorkspaceForUser(
                        "workspace", RepositoriesCatalogFixtures.listRepositoryPermissionsInWorkspaceForUserFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CommonCatalogFixtures.paginatedRepositoryPermissions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/user/workspaces/workspace/permissions/repositories");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listRepositoryPermissionsInWorkspaceForUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedRepositoryPermissions.class,
                                "paginated-repository-permissions.json")));

        final BitbucketPage<BitbucketRepositoryPermission> page =
                api().listRepositoryPermissionsInWorkspaceForUser("workspace", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CommonCatalogFixtures.paginatedRepositoryPermissions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/user/workspaces/workspace/permissions/repositories");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listRepositoryPermissionsInWorkspaceForUser_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedRepositoryPermissions.class,
                                "paginated-repository-permissions.json")));

        final BitbucketPage<BitbucketRepositoryPermission> page = api().listRepositoryPermissionsInWorkspaceForUser(
                        "workspace",
                        RepositoriesCatalogFixtures.listRepositoryPermissionsInWorkspaceForUserFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CommonCatalogFixtures.paginatedRepositoryPermissions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/user/workspaces/workspace/permissions/repositories");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listRepositoryPermissionsInWorkspaceForUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryPermissionsInWorkspaceForUser(
                "workspace", (BitbucketListRepositoryPermissionsInWorkspaceForUserFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryPermissionsInWorkspaceForUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listRepositoryPermissionsInWorkspaceForUser("workspace", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepositoryPermissionsInWorkspaceForUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketRepositoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryPermissionsInWorkspaceForUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }
}
