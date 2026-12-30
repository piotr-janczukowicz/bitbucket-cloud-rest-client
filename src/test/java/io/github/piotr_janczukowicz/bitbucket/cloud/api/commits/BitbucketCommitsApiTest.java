package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommit;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitComment;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketDiffStat;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketFileConflict;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedChangeset;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedDiffStats;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedFileConflicts;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketParticipant;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiTestClients;
import io.github.piotr_janczukowicz.http.HttpBody;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class BitbucketCommitsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private BitbucketCommitsApi api() {
        return new BitbucketCommitsApi(BitbucketApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketCommitsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getCommit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketCommit.class, "commit.json")));

        final Optional<BitbucketCommit> result = api().getCommit("workspace", "repo_slug", "commit");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.commit());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commit/commit");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCommit_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketCommit> result = api().getCommit("workspace", "repo_slug", "commit");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCommit_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCommit(value, "repo_slug", "commit"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void approveCommit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketParticipant.class, "participant.json")));

        final BitbucketParticipant result = api().approveCommit("workspace", "repo_slug", "commit");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.participant());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/commit/commit/approve");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void approveCommit_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().approveCommit("workspace", "repo_slug", "commit"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void approveCommit_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.approveCommit(value, "repo_slug", "commit"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void unapproveCommit_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().unapproveCommit("workspace", "repo_slug", "commit");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/repositories/workspace/repo_slug/commit/commit/approve");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void unapproveCommit_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().unapproveCommit("workspace", "repo_slug", "commit"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void unapproveCommit_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.unapproveCommit(value, "repo_slug", "commit"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommitComments_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedCommitComments.class, "paginated-commit-comments.json")));

        final BitbucketPage<BitbucketCommitComment> page = api().listCommitComments("workspace", "repo_slug", "commit");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommitsCatalogFixtures.paginatedCommitComments().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commit/commit/comments");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listCommitComments_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedCommitComments.class, "paginated-commit-comments.json")));

        final BitbucketPage<BitbucketCommitComment> page = api().listCommitComments(
                        "workspace", "repo_slug", "commit", CommitsCatalogFixtures.listCommitCommentsFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommitsCatalogFixtures.paginatedCommitComments().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commit/commit/comments");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listCommitComments_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedCommitComments.class, "paginated-commit-comments.json")));

        final BitbucketPage<BitbucketCommitComment> page =
                api().listCommitComments("workspace", "repo_slug", "commit", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommitsCatalogFixtures.paginatedCommitComments().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commit/commit/comments");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listCommitComments_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedCommitComments.class, "paginated-commit-comments.json")));

        final BitbucketPage<BitbucketCommitComment> page = api().listCommitComments(
                        "workspace",
                        "repo_slug",
                        "commit",
                        CommitsCatalogFixtures.listCommitCommentsFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommitsCatalogFixtures.paginatedCommitComments().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commit/commit/comments");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listCommitComments_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listCommitComments("workspace", "repo_slug", "commit", (BitbucketListCommitCommentsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommitComments_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listCommitComments("workspace", "repo_slug", "commit", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCommitComments_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCommitComments(value, "repo_slug", "commit"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createCommitComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketCommitComment.class, "commit-comment.json")));

        final BitbucketCommitComment result = api().createCommitComment(
                        "workspace", "repo_slug", "commit", CommitsCatalogFixtures.createCommitCommentPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.commitComment());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/commit/commit/comments");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createCommitComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createCommitComment(
                        "workspace", "repo_slug", "commit", CommitsCatalogFixtures.createCommitCommentPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createCommitComment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createCommitComment("workspace", "repo_slug", "commit", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createCommitComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketCommitsApi api = api();
        final BitbucketCreateCommitCommentPayload payload = CommitsCatalogFixtures.createCommitCommentPayload();

        final Throwable thrown = catchThrowable(() -> api.createCommitComment(value, "repo_slug", "commit", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCommitComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketCommitComment.class, "commit-comment.json")));

        final Optional<BitbucketCommitComment> result =
                api().getCommitComment("workspace", "repo_slug", "commit", 3_000_000_000L);
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.commitComment());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commit/commit/comments/3000000000");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCommitComment_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketCommitComment> result =
                api().getCommitComment("workspace", "repo_slug", "commit", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCommitComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getCommitComment(value, "repo_slug", "commit", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateCommitComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketCommitComment.class, "commit-comment.json")));

        final BitbucketCommitComment result = api().updateCommitComment(
                        "workspace",
                        "repo_slug",
                        "commit",
                        3_000_000_000L,
                        CommitsCatalogFixtures.updateCommitCommentPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.commitComment());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/commit/commit/comments/3000000000");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateCommitComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateCommitComment(
                        "workspace",
                        "repo_slug",
                        "commit",
                        3_000_000_000L,
                        CommitsCatalogFixtures.updateCommitCommentPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateCommitComment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateCommitComment("workspace", "repo_slug", "commit", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateCommitComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketCommitsApi api = api();
        final BitbucketUpdateCommitCommentPayload payload = CommitsCatalogFixtures.updateCommitCommentPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateCommitComment(value, "repo_slug", "commit", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteCommitComment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteCommitComment("workspace", "repo_slug", "commit", 3_000_000_000L);

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/repositories/workspace/repo_slug/commit/commit/comments/3000000000");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteCommitComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteCommitComment("workspace", "repo_slug", "commit", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteCommitComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteCommitComment(value, "repo_slug", "commit", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommits_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedChangeset.class, "paginated-changeset.json")));

        final BitbucketPage<BitbucketCommit> page = api().listCommits("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedChangeset().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commits");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listCommits_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedChangeset.class, "paginated-changeset.json")));

        final BitbucketPage<BitbucketCommit> page =
                api().listCommits("workspace", "repo_slug", CommitsCatalogFixtures.listCommitsFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedChangeset().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commits");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("include", "include");
        });
    }

    @Test
    void listCommits_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedChangeset.class, "paginated-changeset.json")));

        final BitbucketPage<BitbucketCommit> page =
                api().listCommits("workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedChangeset().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commits");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listCommits_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedChangeset.class, "paginated-changeset.json")));

        final BitbucketPage<BitbucketCommit> page = api().listCommits(
                        "workspace",
                        "repo_slug",
                        CommitsCatalogFixtures.listCommitsFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedChangeset().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commits");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("include", "include");
        });
    }

    @Test
    void listCommits_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listCommits("workspace", "repo_slug", (BitbucketListCommitsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommits_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listCommits("workspace", "repo_slug", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCommits_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCommits(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommitsWithIncludeAndExclude_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedChangeset.class, "paginated-changeset.json")));

        final BitbucketPaginatedChangeset result = api().listCommitsWithIncludeAndExclude(
                        "workspace", "repo_slug", HttpBody.of("abc".getBytes(StandardCharsets.UTF_8)));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.paginatedChangeset());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/commits");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEqualTo("abc");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/x-www-form-urlencoded");
        });
    }

    @Test
    void listCommitsWithIncludeAndExclude_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().listCommitsWithIncludeAndExclude(
                        "workspace", "repo_slug", HttpBody.of("abc".getBytes(StandardCharsets.UTF_8))));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCommitsWithIncludeAndExclude_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketCommitsApi api = api();
        final HttpBody body = HttpBody.of("abc".getBytes(StandardCharsets.UTF_8));

        final Throwable thrown = catchThrowable(() -> api.listCommitsWithIncludeAndExclude(value, "repo_slug", body));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommitsWithIncludeAndExcludeWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedChangeset.class, "paginated-changeset.json")));

        final BitbucketPaginatedChangeset result = api().listCommitsWithIncludeAndExclude("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.paginatedChangeset());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/commits");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listCommitsWithIncludeAndExcludeWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().listCommitsWithIncludeAndExclude("workspace", "repo_slug"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCommitsWithIncludeAndExcludeWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCommitsWithIncludeAndExclude(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommitsForRevision_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedChangeset.class, "paginated-changeset.json")));

        final BitbucketPage<BitbucketCommit> page = api().listCommitsForRevision("workspace", "repo_slug", "revision");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedChangeset().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commits/revision");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listCommitsForRevision_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedChangeset.class, "paginated-changeset.json")));

        final BitbucketPage<BitbucketCommit> page = api().listCommitsForRevision(
                        "workspace", "repo_slug", "revision", CommitsCatalogFixtures.listCommitsForRevisionFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedChangeset().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commits/revision");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("include", "include");
        });
    }

    @Test
    void listCommitsForRevision_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedChangeset.class, "paginated-changeset.json")));

        final BitbucketPage<BitbucketCommit> page =
                api().listCommitsForRevision("workspace", "repo_slug", "revision", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedChangeset().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commits/revision");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listCommitsForRevision_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedChangeset.class, "paginated-changeset.json")));

        final BitbucketPage<BitbucketCommit> page = api().listCommitsForRevision(
                        "workspace",
                        "repo_slug",
                        "revision",
                        CommitsCatalogFixtures.listCommitsForRevisionFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedChangeset().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commits/revision");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("include", "include");
        });
    }

    @Test
    void listCommitsForRevision_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCommitsForRevision(
                "workspace", "repo_slug", "revision", (BitbucketListCommitsForRevisionFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommitsForRevision_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listCommitsForRevision("workspace", "repo_slug", "revision", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCommitsForRevision_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCommitsForRevision(value, "repo_slug", "revision"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommitsForRevisionWithIncludeAndExclude_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedChangeset.class, "paginated-changeset.json")));

        final BitbucketPaginatedChangeset result = api().listCommitsForRevisionWithIncludeAndExclude(
                        "workspace", "repo_slug", "revision", HttpBody.of("abc".getBytes(StandardCharsets.UTF_8)));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.paginatedChangeset());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/commits/revision");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEqualTo("abc");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/x-www-form-urlencoded");
        });
    }

    @Test
    void listCommitsForRevisionWithIncludeAndExclude_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().listCommitsForRevisionWithIncludeAndExclude(
                        "workspace", "repo_slug", "revision", HttpBody.of("abc".getBytes(StandardCharsets.UTF_8))));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCommitsForRevisionWithIncludeAndExclude_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketCommitsApi api = api();
        final HttpBody body = HttpBody.of("abc".getBytes(StandardCharsets.UTF_8));

        final Throwable thrown = catchThrowable(
                () -> api.listCommitsForRevisionWithIncludeAndExclude(value, "repo_slug", "revision", body));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommitsForRevisionWithIncludeAndExcludeWithoutBody_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedChangeset.class, "paginated-changeset.json")));

        final BitbucketPaginatedChangeset result =
                api().listCommitsForRevisionWithIncludeAndExclude("workspace", "repo_slug", "revision");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.paginatedChangeset());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/commits/revision");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listCommitsForRevisionWithIncludeAndExcludeWithoutBody_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().listCommitsForRevisionWithIncludeAndExclude("workspace", "repo_slug", "revision"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCommitsForRevisionWithIncludeAndExcludeWithoutBody_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listCommitsForRevisionWithIncludeAndExclude(value, "repo_slug", "revision"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getDiffBetweenCommits_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final String text = api().getDiffBetweenCommits("workspace", "repo_slug", "spec");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).isEqualTo("echo hi");
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/diff/spec");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.headers().get("Accept")).contains("text/plain, */*;q=0.1");
        });
    }

    @Test
    void getDiffBetweenCommits_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getDiffBetweenCommits("workspace", "repo_slug", "spec", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getDiffBetweenCommits_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getDiffBetweenCommits(value, "repo_slug", "spec"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDiffStatsBetweenCommits_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedDiffStats.class, "paginated-diff-stats.json")));

        final BitbucketPage<BitbucketDiffStat> page =
                api().listDiffStatsBetweenCommits("workspace", "repo_slug", "spec");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedDiffStats().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/diffstat/spec");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listDiffStatsBetweenCommits_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedDiffStats.class, "paginated-diff-stats.json")));

        final BitbucketPage<BitbucketDiffStat> page = api().listDiffStatsBetweenCommits(
                        "workspace", "repo_slug", "spec", CommitsCatalogFixtures.listDiffStatsBetweenCommitsFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedDiffStats().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/diffstat/spec");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("ignore_whitespace", "true");
        });
    }

    @Test
    void listDiffStatsBetweenCommits_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedDiffStats.class, "paginated-diff-stats.json")));

        final BitbucketPage<BitbucketDiffStat> page =
                api().listDiffStatsBetweenCommits("workspace", "repo_slug", "spec", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedDiffStats().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/diffstat/spec");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listDiffStatsBetweenCommits_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedDiffStats.class, "paginated-diff-stats.json")));

        final BitbucketPage<BitbucketDiffStat> page = api().listDiffStatsBetweenCommits(
                        "workspace",
                        "repo_slug",
                        "spec",
                        CommitsCatalogFixtures.listDiffStatsBetweenCommitsFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedDiffStats().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/diffstat/spec");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("ignore_whitespace", "true");
        });
    }

    @Test
    void listDiffStatsBetweenCommits_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDiffStatsBetweenCommits(
                "workspace", "repo_slug", "spec", (BitbucketListDiffStatsBetweenCommitsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDiffStatsBetweenCommits_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listDiffStatsBetweenCommits("workspace", "repo_slug", "spec", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listDiffStatsBetweenCommits_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDiffStatsBetweenCommits(value, "repo_slug", "spec"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listFileConflictsBetweenCommits_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedFileConflicts.class, "paginated-file-conflicts.json")));

        final BitbucketPage<BitbucketFileConflict> page =
                api().listFileConflictsBetweenCommits("workspace", "repo_slug", "spec");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedFileConflicts().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/file-conflicts/spec");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listFileConflictsBetweenCommits_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedFileConflicts.class, "paginated-file-conflicts.json")));

        final BitbucketPage<BitbucketFileConflict> page =
                api().listFileConflictsBetweenCommits("workspace", "repo_slug", "spec", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedFileConflicts().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/file-conflicts/spec");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listFileConflictsBetweenCommits_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listFileConflictsBetweenCommits("workspace", "repo_slug", "spec", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listFileConflictsBetweenCommits_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listFileConflictsBetweenCommits(value, "repo_slug", "spec"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMergeBaseOfCommits_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketCommit.class, "commit.json")));

        final Optional<BitbucketCommit> result = api().getMergeBaseOfCommits("workspace", "repo_slug", "revspec");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.commit());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/merge-base/revspec");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getMergeBaseOfCommits_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketCommit> result = api().getMergeBaseOfCommits("workspace", "repo_slug", "revspec");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMergeBaseOfCommits_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getMergeBaseOfCommits(value, "repo_slug", "revspec"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPatchBetweenCommits_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final String text = api().getPatchBetweenCommits("workspace", "repo_slug", "spec");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).isEqualTo("echo hi");
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/patch/spec");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.headers().get("Accept")).contains("text/plain, */*;q=0.1");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPatchBetweenCommits_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPatchBetweenCommits(value, "repo_slug", "spec"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }
}
