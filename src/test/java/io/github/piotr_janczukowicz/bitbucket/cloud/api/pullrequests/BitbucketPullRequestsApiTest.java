package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommentResolution;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommit;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitStatus;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketDefaultReviewerAndType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketDiffStat;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketFileConflict;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedAccounts;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedChangeset;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedCommitStatuses;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedDefaultReviewerAndType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedDiffStats;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedFileConflicts;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedPullRequests;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketParticipant;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestComment;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.HttpStreamResponse;
import io.github.piotr_janczukowicz.http.client.HttpResult;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.net.URI;
import java.nio.file.Path;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;

@UnitTest
class BitbucketPullRequestsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private BitbucketPullRequestsApi api() {
        return new BitbucketPullRequestsApi(BitbucketApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketPullRequestsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listPullRequestsForCommit_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedPullRequests.class, "paginated-pull-requests.json")));

        final BitbucketPage<BitbucketPullRequest> page =
                api().listPullRequestsForCommit("workspace", "repo_slug", "commit");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedPullRequests().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commit/commit/pullrequests");
            softly.assertThat(request.uri()).hasParameter("pagelen", "50");
        });
    }

    @Test
    void listPullRequestsForCommit_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedPullRequests.class, "paginated-pull-requests.json")));

        final BitbucketPage<BitbucketPullRequest> page = api().listPullRequestsForCommit(
                        "workspace",
                        "repo_slug",
                        "commit",
                        PullRequestsCatalogFixtures.listPullRequestsForCommitFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedPullRequests().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commit/commit/pullrequests");
            softly.assertThat(request.uri()).hasParameter("pagelen", "50");
            softly.assertThat(request.uri()).hasParameter("page", "1");
        });
    }

    @Test
    void listPullRequestsForCommit_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedPullRequests.class, "paginated-pull-requests.json")));

        final BitbucketPage<BitbucketPullRequest> page =
                api().listPullRequestsForCommit("workspace", "repo_slug", "commit", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedPullRequests().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commit/commit/pullrequests");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listPullRequestsForCommit_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedPullRequests.class, "paginated-pull-requests.json")));

        final BitbucketPage<BitbucketPullRequest> page = api().listPullRequestsForCommit(
                        "workspace",
                        "repo_slug",
                        "commit",
                        PullRequestsCatalogFixtures.listPullRequestsForCommitFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedPullRequests().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commit/commit/pullrequests");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("page", "1");
        });
    }

    @Test
    void listPullRequestsForCommit_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPullRequestsForCommit(
                "workspace", "repo_slug", "commit", (BitbucketListPullRequestsForCommitFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPullRequestsForCommit_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listPullRequestsForCommit("workspace", "repo_slug", "commit", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPullRequestsForCommit_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPullRequestsForCommit(value, "repo_slug", "commit"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDefaultReviewers_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedAccounts.class, "paginated-accounts.json")));

        final BitbucketPage<BitbucketAccount> page = api().listDefaultReviewers("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedAccounts().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/default-reviewers");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listDefaultReviewers_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedAccounts.class, "paginated-accounts.json")));

        final BitbucketPage<BitbucketAccount> page =
                api().listDefaultReviewers("workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedAccounts().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/default-reviewers");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listDefaultReviewers_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDefaultReviewers("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listDefaultReviewers_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDefaultReviewers(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getDefaultReviewer_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketAccount.class, "account.json")));

        final Optional<BitbucketAccount> result = api().getDefaultReviewer("workspace", "repo_slug", "target_username");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.account());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/default-reviewers/target_username");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getDefaultReviewer_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketAccount> result = api().getDefaultReviewer("workspace", "repo_slug", "target_username");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getDefaultReviewer_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getDefaultReviewer(value, "repo_slug", "target_username"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addDefaultReviewer_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketAccount.class, "account.json")));

        final BitbucketAccount result = api().addDefaultReviewer("workspace", "repo_slug", "target_username");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.account());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/default-reviewers/target_username");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void addDefaultReviewer_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().addDefaultReviewer("workspace", "repo_slug", "target_username"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addDefaultReviewer_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addDefaultReviewer(value, "repo_slug", "target_username"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteDefaultReviewer_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteDefaultReviewer("workspace", "repo_slug", "target_username");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/repositories/workspace/repo_slug/default-reviewers/target_username");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteDefaultReviewer_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteDefaultReviewer("workspace", "repo_slug", "target_username"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteDefaultReviewer_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteDefaultReviewer(value, "repo_slug", "target_username"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEffectiveDefaultReviewers_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedDefaultReviewerAndType.class,
                                "paginated-default-reviewer-and-type.json")));

        final BitbucketPage<BitbucketDefaultReviewerAndType> page =
                api().listEffectiveDefaultReviewers("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CommonCatalogFixtures.paginatedDefaultReviewerAndType()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/effective-default-reviewers");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listEffectiveDefaultReviewers_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedDefaultReviewerAndType.class,
                                "paginated-default-reviewer-and-type.json")));

        final BitbucketPage<BitbucketDefaultReviewerAndType> page =
                api().listEffectiveDefaultReviewers("workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CommonCatalogFixtures.paginatedDefaultReviewerAndType()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/effective-default-reviewers");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listEffectiveDefaultReviewers_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listEffectiveDefaultReviewers("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listEffectiveDefaultReviewers_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listEffectiveDefaultReviewers(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryPullRequests_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedPullRequests.class, "paginated-pull-requests.json")));

        final BitbucketPage<BitbucketPullRequest> page = api().listRepositoryPullRequests("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedPullRequests().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests");
            softly.assertThat(request.uri()).hasParameter("pagelen", "50");
        });
    }

    @Test
    void listRepositoryPullRequests_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedPullRequests.class, "paginated-pull-requests.json")));

        final BitbucketPage<BitbucketPullRequest> page = api().listRepositoryPullRequests(
                        "workspace", "repo_slug", PullRequestsCatalogFixtures.listRepositoryPullRequestsFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedPullRequests().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests");
            softly.assertThat(request.uri()).hasParameter("pagelen", "50");
            softly.assertThat(request.uri()).hasParameter("state", "OPEN");
        });
    }

    @Test
    void listRepositoryPullRequests_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedPullRequests.class, "paginated-pull-requests.json")));

        final BitbucketPage<BitbucketPullRequest> page =
                api().listRepositoryPullRequests("workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedPullRequests().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listRepositoryPullRequests_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedPullRequests.class, "paginated-pull-requests.json")));

        final BitbucketPage<BitbucketPullRequest> page = api().listRepositoryPullRequests(
                        "workspace",
                        "repo_slug",
                        PullRequestsCatalogFixtures.listRepositoryPullRequestsFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedPullRequests().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("state", "OPEN");
        });
    }

    @Test
    void listRepositoryPullRequests_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryPullRequests(
                "workspace", "repo_slug", (BitbucketListRepositoryPullRequestsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryPullRequests_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listRepositoryPullRequests("workspace", "repo_slug", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepositoryPullRequests_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryPullRequests(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createPullRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPullRequest.class, "pull-request.json")));

        final BitbucketPullRequest result = api().createPullRequest(
                        "workspace", "repo_slug", PullRequestsCatalogFixtures.createPullRequestPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequest());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/pullrequests");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createPullRequest_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createPullRequest(
                        "workspace", "repo_slug", PullRequestsCatalogFixtures.createPullRequestPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createPullRequest_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createPullRequest("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createPullRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();
        final BitbucketCreatePullRequestPayload payload = PullRequestsCatalogFixtures.createPullRequestPayload();

        final Throwable thrown = catchThrowable(() -> api.createPullRequest(value, "repo_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createPullRequestWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPullRequest.class, "pull-request.json")));

        final BitbucketPullRequest result = api().createPullRequest("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequest());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/pullrequests");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createPullRequestWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createPullRequest("workspace", "repo_slug"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createPullRequestWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createPullRequest(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryPullRequestActivityLog_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketListRepositoryPullRequestActivityLogResponse.class,
                                "list-repository-pull-request-activity-log-response.json")));

        final BitbucketPage<BitbucketPullRequestActivity> page =
                api().listRepositoryPullRequestActivityLog("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            PullRequestsCatalogFixtures.listRepositoryPullRequestActivityLogResponse()
                                    .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/activity");
            softly.assertThat(request.uri()).hasParameter("pagelen", "50");
        });
    }

    @Test
    void listRepositoryPullRequestActivityLog_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketListRepositoryPullRequestActivityLogResponse.class,
                                "list-repository-pull-request-activity-log-response.json")));

        final BitbucketPage<BitbucketPullRequestActivity> page =
                api().listRepositoryPullRequestActivityLog("workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            PullRequestsCatalogFixtures.listRepositoryPullRequestActivityLogResponse()
                                    .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/activity");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listRepositoryPullRequestActivityLog_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRepositoryPullRequestActivityLog("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepositoryPullRequestActivityLog_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryPullRequestActivityLog(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPullRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPullRequest.class, "pull-request.json")));

        final Optional<BitbucketPullRequest> result = api().getPullRequest("workspace", "repo_slug", 3_000_000_000L);
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.pullRequest());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPullRequest_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketPullRequest> result = api().getPullRequest("workspace", "repo_slug", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPullRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPullRequest(value, "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePullRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPullRequest.class, "pull-request.json")));

        final BitbucketPullRequest result = api().updatePullRequest(
                        "workspace",
                        "repo_slug",
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.updatePullRequestPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequest());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/pullrequests/3000000000");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updatePullRequest_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updatePullRequest(
                        "workspace",
                        "repo_slug",
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.updatePullRequestPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updatePullRequest_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updatePullRequest("workspace", "repo_slug", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePullRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();
        final BitbucketUpdatePullRequestPayload payload = PullRequestsCatalogFixtures.updatePullRequestPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updatePullRequest(value, "repo_slug", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePullRequestWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPullRequest.class, "pull-request.json")));

        final BitbucketPullRequest result = api().updatePullRequest("workspace", "repo_slug", 3_000_000_000L);
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequest());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/pullrequests/3000000000");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updatePullRequestWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updatePullRequest("workspace", "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePullRequestWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updatePullRequest(value, "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listActivityLogForPullRequest_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketListActivityLogForPullRequestResponse.class,
                                "list-activity-log-for-pull-request-response.json")));

        final BitbucketPage<BitbucketPullRequestActivity> page =
                api().listActivityLogForPullRequest("workspace", "repo_slug", 3_000_000_000L);
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PullRequestsCatalogFixtures.listActivityLogForPullRequestResponse()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/activity");
            softly.assertThat(request.uri()).hasParameter("pagelen", "50");
        });
    }

    @Test
    void listActivityLogForPullRequest_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketListActivityLogForPullRequestResponse.class,
                                "list-activity-log-for-pull-request-response.json")));

        final BitbucketPage<BitbucketPullRequestActivity> page = api().listActivityLogForPullRequest(
                        "workspace", "repo_slug", 3_000_000_000L, BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PullRequestsCatalogFixtures.listActivityLogForPullRequestResponse()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/activity");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listActivityLogForPullRequest_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listActivityLogForPullRequest("workspace", "repo_slug", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listActivityLogForPullRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listActivityLogForPullRequest(value, "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void approvePullRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketParticipant.class, "participant.json")));

        final BitbucketParticipant result = api().approvePullRequest("workspace", "repo_slug", 3_000_000_000L);
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.participant());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/approve");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void approvePullRequest_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().approvePullRequest("workspace", "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void approvePullRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.approvePullRequest(value, "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void unapprovePullRequest_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().unapprovePullRequest("workspace", "repo_slug", 3_000_000_000L);

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/approve");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void unapprovePullRequest_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().unapprovePullRequest("workspace", "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void unapprovePullRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.unapprovePullRequest(value, "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPullRequestComments_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPullRequestComments.class, "paginated-pull-request-comments.json")));

        final BitbucketPage<BitbucketPullRequestComment> page =
                api().listPullRequestComments("workspace", "repo_slug", 3_000_000_000L);
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PullRequestsCatalogFixtures.paginatedPullRequestComments()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listPullRequestComments_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPullRequestComments.class, "paginated-pull-request-comments.json")));

        final BitbucketPage<BitbucketPullRequestComment> page = api().listPullRequestComments(
                        "workspace",
                        "repo_slug",
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.listPullRequestCommentsFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PullRequestsCatalogFixtures.paginatedPullRequestComments()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listPullRequestComments_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPullRequestComments.class, "paginated-pull-request-comments.json")));

        final BitbucketPage<BitbucketPullRequestComment> page =
                api().listPullRequestComments("workspace", "repo_slug", 3_000_000_000L, BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PullRequestsCatalogFixtures.paginatedPullRequestComments()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listPullRequestComments_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedPullRequestComments.class, "paginated-pull-request-comments.json")));

        final BitbucketPage<BitbucketPullRequestComment> page = api().listPullRequestComments(
                        "workspace",
                        "repo_slug",
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.listPullRequestCommentsFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(PullRequestsCatalogFixtures.paginatedPullRequestComments()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listPullRequestComments_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPullRequestComments(
                "workspace", "repo_slug", 3_000_000_000L, (BitbucketListPullRequestCommentsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPullRequestComments_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listPullRequestComments("workspace", "repo_slug", 3_000_000_000L, (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPullRequestComments_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPullRequestComments(value, "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createPullRequestComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPullRequestComment.class, "pull-request-comment.json")));

        final BitbucketPullRequestComment result = api().createPullRequestComment(
                        "workspace",
                        "repo_slug",
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.createPullRequestCommentPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequestComment());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createPullRequestComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createPullRequestComment(
                        "workspace",
                        "repo_slug",
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.createPullRequestCommentPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createPullRequestComment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createPullRequestComment("workspace", "repo_slug", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createPullRequestComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();
        final BitbucketCreatePullRequestCommentPayload payload =
                PullRequestsCatalogFixtures.createPullRequestCommentPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createPullRequestComment(value, "repo_slug", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPullRequestComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPullRequestComment.class, "pull-request-comment.json")));

        final Optional<BitbucketPullRequestComment> result =
                api().getPullRequestComment("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.pullRequestComment());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPullRequestComment_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketPullRequestComment> result =
                api().getPullRequestComment("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPullRequestComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getPullRequestComment(value, "repo_slug", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePullRequestComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPullRequestComment.class, "pull-request-comment.json")));

        final BitbucketPullRequestComment result = api().updatePullRequestComment(
                        "workspace",
                        "repo_slug",
                        3_000_000_000L,
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.updatePullRequestCommentPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequestComment());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updatePullRequestComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updatePullRequestComment(
                        "workspace",
                        "repo_slug",
                        3_000_000_000L,
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.updatePullRequestCommentPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updatePullRequestComment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updatePullRequestComment("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePullRequestComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();
        final BitbucketUpdatePullRequestCommentPayload payload =
                PullRequestsCatalogFixtures.updatePullRequestCommentPayload();

        final Throwable thrown = catchThrowable(
                () -> api.updatePullRequestComment(value, "repo_slug", 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deletePullRequestComment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deletePullRequestComment("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deletePullRequestComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deletePullRequestComment("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deletePullRequestComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deletePullRequestComment(value, "repo_slug", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void resolveCommentThread_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketCommentResolution.class, "comment-resolution.json")));

        final BitbucketCommentResolution result =
                api().resolveCommentThread("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.commentResolution());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "POST /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000/resolve");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void resolveCommentThread_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().resolveCommentThread("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void resolveCommentThread_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.resolveCommentThread(value, "repo_slug", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void reopenCommentThread_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().reopenCommentThread("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000/resolve");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void reopenCommentThread_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().reopenCommentThread("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void reopenCommentThread_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.reopenCommentThread(value, "repo_slug", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommitsOnPullRequest_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedChangeset.class, "paginated-changeset.json")));

        final BitbucketPage<BitbucketCommit> page =
                api().listCommitsOnPullRequest("workspace", "repo_slug", 3_000_000_000L);
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedChangeset().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/commits");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listCommitsOnPullRequest_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedChangeset.class, "paginated-changeset.json")));

        final BitbucketPage<BitbucketCommit> page = api().listCommitsOnPullRequest(
                        "workspace", "repo_slug", 3_000_000_000L, BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedChangeset().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/commits");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listCommitsOnPullRequest_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listCommitsOnPullRequest("workspace", "repo_slug", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCommitsOnPullRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCommitsOnPullRequest(value, "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listFileConflictsForPullRequest_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedFileConflicts.class, "paginated-file-conflicts.json")));

        final BitbucketPage<BitbucketFileConflict> page =
                api().listFileConflictsForPullRequest("workspace", "repo_slug", 3_000_000_000L);
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedFileConflicts().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/conflicts");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listFileConflictsForPullRequest_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedFileConflicts.class, "paginated-file-conflicts.json")));

        final BitbucketPage<BitbucketFileConflict> page = api().listFileConflictsForPullRequest(
                        "workspace", "repo_slug", 3_000_000_000L, BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedFileConflicts().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/conflicts");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listFileConflictsForPullRequest_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listFileConflictsForPullRequest("workspace", "repo_slug", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listFileConflictsForPullRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listFileConflictsForPullRequest(value, "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void declinePullRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPullRequest.class, "pull-request.json")));

        final BitbucketPullRequest result = api().declinePullRequest("workspace", "repo_slug", 3_000_000_000L);
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequest());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/decline");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void declinePullRequest_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().declinePullRequest("workspace", "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void declinePullRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.declinePullRequest(value, "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPullRequestDiff_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(302, null, "Location", "https://bitbucket.example.test/files/1"));

        final URI location = api().getPullRequestDiff("workspace", "repo_slug", 3_000_000_000L);

        assertThat(location).hasToString("https://bitbucket.example.test/files/1");
    }

    @Test
    void getPullRequestDiff_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().getPullRequestDiff("workspace", "repo_slug", 3_000_000_000L, out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @Test
    void getPullRequestDiff_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().getPullRequestDiff("workspace", "repo_slug", 3_000_000_000L, target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPullRequestDiff_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPullRequestDiff(value, "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDiffStatsForPullRequest_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedDiffStats.class, "paginated-diff-stats.json")));

        final BitbucketPage<BitbucketDiffStat> page =
                api().listDiffStatsForPullRequest("workspace", "repo_slug", 3_000_000_000L);
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedDiffStats().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/diffstat");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listDiffStatsForPullRequest_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedDiffStats.class, "paginated-diff-stats.json")));

        final BitbucketPage<BitbucketDiffStat> page = api().listDiffStatsForPullRequest(
                        "workspace", "repo_slug", 3_000_000_000L, BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedDiffStats().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/diffstat");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listDiffStatsForPullRequest_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listDiffStatsForPullRequest("workspace", "repo_slug", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listDiffStatsForPullRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listDiffStatsForPullRequest(value, "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void mergePullRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPullRequest.class, "pull-request.json")));

        final HttpResult<BitbucketPullRequest> result = api().mergePullRequest(
                        "workspace",
                        "repo_slug",
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.mergePullRequestPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result.value()).contains(CommonCatalogFixtures.pullRequest());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void mergePullRequest_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().mergePullRequest(
                        "workspace",
                        "repo_slug",
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.mergePullRequestPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void mergePullRequest_shouldReturnTheLocation_whenTheRequestIsOnlyAccepted() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(202, "\"\"", "Location", "https://bitbucket.example.test/tasks/1"));

        final HttpResult<BitbucketPullRequest> result = api().mergePullRequest(
                        "workspace",
                        "repo_slug",
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.mergePullRequestPayload());

        assertSoftly(softly -> {
            softly.assertThat(result.value()).isEmpty();
            softly.assertThat(result.response().header("Location")).contains("https://bitbucket.example.test/tasks/1");
        });
    }

    @Test
    void mergePullRequest_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPullRequest.class, "pull-request.json")));

        api().mergePullRequest(
                        "workspace",
                        "repo_slug",
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.mergePullRequestPayload(),
                        PullRequestsCatalogFixtures.mergePullRequestFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("async", "true");
    }

    @Test
    void mergePullRequest_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mergePullRequest(
                "workspace", "repo_slug", 3_000_000_000L, (BitbucketMergePullRequestPayload) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void mergePullRequest_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();
        final BitbucketMergePullRequestPayload payload = PullRequestsCatalogFixtures.mergePullRequestPayload();

        final Throwable thrown =
                catchThrowable(() -> api.mergePullRequest("workspace", "repo_slug", 3_000_000_000L, payload, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mergePullRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();
        final BitbucketMergePullRequestPayload payload = PullRequestsCatalogFixtures.mergePullRequestPayload();

        final Throwable thrown =
                catchThrowable(() -> api.mergePullRequest(value, "repo_slug", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void mergePullRequestWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPullRequest.class, "pull-request.json")));

        final HttpResult<BitbucketPullRequest> result =
                api().mergePullRequest("workspace", "repo_slug", 3_000_000_000L);
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result.value()).contains(CommonCatalogFixtures.pullRequest());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void mergePullRequestWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().mergePullRequest("workspace", "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void mergePullRequestWithoutBody_shouldReturnTheLocation_whenTheRequestIsOnlyAccepted() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(202, "\"\"", "Location", "https://bitbucket.example.test/tasks/1"));

        final HttpResult<BitbucketPullRequest> result =
                api().mergePullRequest("workspace", "repo_slug", 3_000_000_000L);

        assertSoftly(softly -> {
            softly.assertThat(result.value()).isEmpty();
            softly.assertThat(result.response().header("Location")).contains("https://bitbucket.example.test/tasks/1");
        });
    }

    @Test
    void mergePullRequestWithoutBody_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPullRequest.class, "pull-request.json")));

        api().mergePullRequest(
                        "workspace", "repo_slug", 3_000_000_000L, PullRequestsCatalogFixtures.mergePullRequestFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("async", "true");
    }

    @Test
    void mergePullRequestWithoutBody_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.mergePullRequest("workspace", "repo_slug", 3_000_000_000L, (BitbucketMergePullRequestFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mergePullRequestWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mergePullRequest(value, "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMergeTaskStatusForPullRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketGetMergeTaskStatusForPullRequestResponse.class,
                                "get-merge-task-status-for-pull-request-response.json")));

        final Optional<BitbucketGetMergeTaskStatusForPullRequestResponse> result =
                api().getMergeTaskStatusForPullRequest("workspace", "repo_slug", 3_000_000_000L, "task_id");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PullRequestsCatalogFixtures.getMergeTaskStatusForPullRequestResponse());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge/task-status/task_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getMergeTaskStatusForPullRequest_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketGetMergeTaskStatusForPullRequestResponse> result =
                api().getMergeTaskStatusForPullRequest("workspace", "repo_slug", 3_000_000_000L, "task_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMergeTaskStatusForPullRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getMergeTaskStatusForPullRequest(value, "repo_slug", 3_000_000_000L, "task_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPullRequestMergeabilityChecks_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPullRequestMergeabilityChecks.class,
                                "pull-request-mergeability-checks.json")));

        final Optional<BitbucketPullRequestMergeabilityChecks> result =
                api().listPullRequestMergeabilityChecks("workspace", "repo_slug", 3_000_000_000L);
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PullRequestsCatalogFixtures.pullRequestMergeabilityChecks());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/mergeability/checks");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listPullRequestMergeabilityChecks_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketPullRequestMergeabilityChecks> result =
                api().listPullRequestMergeabilityChecks("workspace", "repo_slug", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void listPullRequestMergeabilityChecks_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPullRequestMergeabilityChecks.class,
                                "pull-request-mergeability-checks.json")));

        api().listPullRequestMergeabilityChecks(
                        "workspace",
                        "repo_slug",
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.listPullRequestMergeabilityChecksFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("q", "q");
    }

    @Test
    void listPullRequestMergeabilityChecks_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listPullRequestMergeabilityChecks("workspace", "repo_slug", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPullRequestMergeabilityChecks_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listPullRequestMergeabilityChecks(value, "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPatchForPullRequest_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(302, null, "Location", "https://bitbucket.example.test/files/1"));

        final URI location = api().getPatchForPullRequest("workspace", "repo_slug", 3_000_000_000L);

        assertThat(location).hasToString("https://bitbucket.example.test/files/1");
    }

    @Test
    void getPatchForPullRequest_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().getPatchForPullRequest("workspace", "repo_slug", 3_000_000_000L, out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @Test
    void getPatchForPullRequest_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().getPatchForPullRequest("workspace", "repo_slug", 3_000_000_000L, target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPatchForPullRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPatchForPullRequest(value, "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createPullRequestChangeRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketParticipant.class, "participant.json")));

        final BitbucketParticipant result =
                api().createPullRequestChangeRequest("workspace", "repo_slug", 3_000_000_000L);
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.participant());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/request-changes");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createPullRequestChangeRequest_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createPullRequestChangeRequest("workspace", "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createPullRequestChangeRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createPullRequestChangeRequest(value, "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deletePullRequestChangeRequest_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deletePullRequestChangeRequest("workspace", "repo_slug", 3_000_000_000L);

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/request-changes");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deletePullRequestChangeRequest_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deletePullRequestChangeRequest("workspace", "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deletePullRequestChangeRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deletePullRequestChangeRequest(value, "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommitStatusesForPullRequest_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedCommitStatuses.class, "paginated-commit-statuses.json")));

        final BitbucketPage<BitbucketCommitStatus> page =
                api().listCommitStatusesForPullRequest("workspace", "repo_slug", 3_000_000_000L);
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedCommitStatuses().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/statuses");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listCommitStatusesForPullRequest_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedCommitStatuses.class, "paginated-commit-statuses.json")));

        final BitbucketPage<BitbucketCommitStatus> page = api().listCommitStatusesForPullRequest(
                        "workspace",
                        "repo_slug",
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.listCommitStatusesForPullRequestFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedCommitStatuses().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/statuses");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listCommitStatusesForPullRequest_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedCommitStatuses.class, "paginated-commit-statuses.json")));

        final BitbucketPage<BitbucketCommitStatus> page = api().listCommitStatusesForPullRequest(
                        "workspace", "repo_slug", 3_000_000_000L, BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedCommitStatuses().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/statuses");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listCommitStatusesForPullRequest_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedCommitStatuses.class, "paginated-commit-statuses.json")));

        final BitbucketPage<BitbucketCommitStatus> page = api().listCommitStatusesForPullRequest(
                        "workspace",
                        "repo_slug",
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.listCommitStatusesForPullRequestFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedCommitStatuses().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/statuses");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listCommitStatusesForPullRequest_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCommitStatusesForPullRequest(
                "workspace", "repo_slug", 3_000_000_000L, (BitbucketListCommitStatusesForPullRequestFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommitStatusesForPullRequest_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCommitStatusesForPullRequest(
                "workspace", "repo_slug", 3_000_000_000L, (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCommitStatusesForPullRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listCommitStatusesForPullRequest(value, "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPullRequestTasks_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPaginatedTasks.class, "paginated-tasks.json")));

        final BitbucketPage<BitbucketPullRequestCommentTask> page =
                api().listPullRequestTasks("workspace", "repo_slug", 3_000_000_000L);
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            PullRequestsCatalogFixtures.paginatedTasks().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listPullRequestTasks_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPaginatedTasks.class, "paginated-tasks.json")));

        final BitbucketPage<BitbucketPullRequestCommentTask> page = api().listPullRequestTasks(
                        "workspace",
                        "repo_slug",
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.listPullRequestTasksFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            PullRequestsCatalogFixtures.paginatedTasks().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listPullRequestTasks_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPaginatedTasks.class, "paginated-tasks.json")));

        final BitbucketPage<BitbucketPullRequestCommentTask> page =
                api().listPullRequestTasks("workspace", "repo_slug", 3_000_000_000L, BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            PullRequestsCatalogFixtures.paginatedTasks().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listPullRequestTasks_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPaginatedTasks.class, "paginated-tasks.json")));

        final BitbucketPage<BitbucketPullRequestCommentTask> page = api().listPullRequestTasks(
                        "workspace",
                        "repo_slug",
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.listPullRequestTasksFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            PullRequestsCatalogFixtures.paginatedTasks().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listPullRequestTasks_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPullRequestTasks(
                "workspace", "repo_slug", 3_000_000_000L, (BitbucketListPullRequestTasksFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPullRequestTasks_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listPullRequestTasks("workspace", "repo_slug", 3_000_000_000L, (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPullRequestTasks_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPullRequestTasks(value, "repo_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createPullRequestTask_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPullRequestCommentTask.class, "pull-request-comment-task.json")));

        final BitbucketPullRequestCommentTask result = api().createPullRequestTask(
                        "workspace",
                        "repo_slug",
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.createPullRequestTaskPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestCommentTask());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"content\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createPullRequestTask_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createPullRequestTask(
                        "workspace",
                        "repo_slug",
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.createPullRequestTaskPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createPullRequestTask_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createPullRequestTask("workspace", "repo_slug", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createPullRequestTask_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();
        final BitbucketCreatePullRequestTaskPayload payload =
                PullRequestsCatalogFixtures.createPullRequestTaskPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createPullRequestTask(value, "repo_slug", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPullRequestTask_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPullRequestCommentTask.class, "pull-request-comment-task.json")));

        final Optional<BitbucketPullRequestCommentTask> result =
                api().getPullRequestTask("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PullRequestsCatalogFixtures.pullRequestCommentTask());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks/3000000000");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPullRequestTask_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketPullRequestCommentTask> result =
                api().getPullRequestTask("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPullRequestTask_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getPullRequestTask(value, "repo_slug", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePullRequestTask_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPullRequestCommentTask.class, "pull-request-comment-task.json")));

        final BitbucketPullRequestCommentTask result = api().updatePullRequestTask(
                        "workspace",
                        "repo_slug",
                        3_000_000_000L,
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.updatePullRequestTaskPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestCommentTask());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks/3000000000");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"content\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updatePullRequestTask_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updatePullRequestTask(
                        "workspace",
                        "repo_slug",
                        3_000_000_000L,
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.updatePullRequestTaskPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updatePullRequestTask_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updatePullRequestTask("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePullRequestTask_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();
        final BitbucketUpdatePullRequestTaskPayload payload =
                PullRequestsCatalogFixtures.updatePullRequestTaskPayload();

        final Throwable thrown = catchThrowable(
                () -> api.updatePullRequestTask(value, "repo_slug", 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deletePullRequestTask_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deletePullRequestTask("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks/3000000000");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deletePullRequestTask_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deletePullRequestTask("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deletePullRequestTask_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPullRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deletePullRequestTask(value, "repo_slug", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }
}
