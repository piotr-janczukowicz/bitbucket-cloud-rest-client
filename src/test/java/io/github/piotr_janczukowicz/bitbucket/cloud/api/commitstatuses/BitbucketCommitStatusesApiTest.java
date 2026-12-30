package io.github.piotr_janczukowicz.bitbucket.cloud.api.commitstatuses;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitStatus;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedCommitStatuses;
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
class BitbucketCommitStatusesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private BitbucketCommitStatusesApi api() {
        return new BitbucketCommitStatusesApi(BitbucketApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketCommitStatusesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listCommitStatusesForCommit_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedCommitStatuses.class, "paginated-commit-statuses.json")));

        final BitbucketPage<BitbucketCommitStatus> page =
                api().listCommitStatusesForCommit("workspace", "repo_slug", "commit");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedCommitStatuses().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commit/commit/statuses");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listCommitStatusesForCommit_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedCommitStatuses.class, "paginated-commit-statuses.json")));

        final BitbucketPage<BitbucketCommitStatus> page = api().listCommitStatusesForCommit(
                        "workspace",
                        "repo_slug",
                        "commit",
                        CommitStatusesCatalogFixtures.listCommitStatusesForCommitFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedCommitStatuses().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commit/commit/statuses");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("refname", "refname");
        });
    }

    @Test
    void listCommitStatusesForCommit_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedCommitStatuses.class, "paginated-commit-statuses.json")));

        final BitbucketPage<BitbucketCommitStatus> page =
                api().listCommitStatusesForCommit("workspace", "repo_slug", "commit", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedCommitStatuses().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commit/commit/statuses");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listCommitStatusesForCommit_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedCommitStatuses.class, "paginated-commit-statuses.json")));

        final BitbucketPage<BitbucketCommitStatus> page = api().listCommitStatusesForCommit(
                        "workspace",
                        "repo_slug",
                        "commit",
                        CommitStatusesCatalogFixtures.listCommitStatusesForCommitFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedCommitStatuses().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commit/commit/statuses");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("refname", "refname");
        });
    }

    @Test
    void listCommitStatusesForCommit_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketCommitStatusesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCommitStatusesForCommit(
                "workspace", "repo_slug", "commit", (BitbucketListCommitStatusesForCommitFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommitStatusesForCommit_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketCommitStatusesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listCommitStatusesForCommit("workspace", "repo_slug", "commit", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCommitStatusesForCommit_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketCommitStatusesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCommitStatusesForCommit(value, "repo_slug", "commit"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createBuildStatusForCommit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketCommitStatus.class, "commit-status.json")));

        final BitbucketCommitStatus result = api().createBuildStatusForCommit(
                        "workspace",
                        "repo_slug",
                        "commit",
                        CommitStatusesCatalogFixtures.createBuildStatusForCommitPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.commitStatus());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/commit/commit/statuses/build");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createBuildStatusForCommit_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createBuildStatusForCommit(
                        "workspace",
                        "repo_slug",
                        "commit",
                        CommitStatusesCatalogFixtures.createBuildStatusForCommitPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createBuildStatusForCommit_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketCommitStatusesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createBuildStatusForCommit("workspace", "repo_slug", "commit", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createBuildStatusForCommit_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketCommitStatusesApi api = api();
        final BitbucketCreateBuildStatusForCommitPayload payload =
                CommitStatusesCatalogFixtures.createBuildStatusForCommitPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createBuildStatusForCommit(value, "repo_slug", "commit", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createBuildStatusForCommitWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketCommitStatus.class, "commit-status.json")));

        final BitbucketCommitStatus result = api().createBuildStatusForCommit("workspace", "repo_slug", "commit");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.commitStatus());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/commit/commit/statuses/build");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createBuildStatusForCommitWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createBuildStatusForCommit("workspace", "repo_slug", "commit"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createBuildStatusForCommitWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketCommitStatusesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createBuildStatusForCommit(value, "repo_slug", "commit"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getBuildStatusForCommit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketCommitStatus.class, "commit-status.json")));

        final Optional<BitbucketCommitStatus> result =
                api().getBuildStatusForCommit("workspace", "repo_slug", "commit", "key");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.commitStatus());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commit/commit/statuses/build/key");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getBuildStatusForCommit_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketCommitStatus> result =
                api().getBuildStatusForCommit("workspace", "repo_slug", "commit", "key");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getBuildStatusForCommit_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketCommitStatusesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getBuildStatusForCommit(value, "repo_slug", "commit", "key"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateBuildStatusForCommit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketCommitStatus.class, "commit-status.json")));

        final BitbucketCommitStatus result = api().updateBuildStatusForCommit(
                        "workspace",
                        "repo_slug",
                        "commit",
                        "key",
                        CommitStatusesCatalogFixtures.updateBuildStatusForCommitPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.commitStatus());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/commit/commit/statuses/build/key");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateBuildStatusForCommit_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateBuildStatusForCommit(
                        "workspace",
                        "repo_slug",
                        "commit",
                        "key",
                        CommitStatusesCatalogFixtures.updateBuildStatusForCommitPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateBuildStatusForCommit_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketCommitStatusesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateBuildStatusForCommit("workspace", "repo_slug", "commit", "key", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateBuildStatusForCommit_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketCommitStatusesApi api = api();
        final BitbucketUpdateBuildStatusForCommitPayload payload =
                CommitStatusesCatalogFixtures.updateBuildStatusForCommitPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateBuildStatusForCommit(value, "repo_slug", "commit", "key", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateBuildStatusForCommitWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketCommitStatus.class, "commit-status.json")));

        final BitbucketCommitStatus result =
                api().updateBuildStatusForCommit("workspace", "repo_slug", "commit", "key");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.commitStatus());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/commit/commit/statuses/build/key");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateBuildStatusForCommitWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updateBuildStatusForCommit("workspace", "repo_slug", "commit", "key"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateBuildStatusForCommitWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketCommitStatusesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateBuildStatusForCommit(value, "repo_slug", "commit", "key"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }
}
