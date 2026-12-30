package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommit;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitComment;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketDiffStat;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketFileConflict;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedChangeset;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedChangesetBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedDiffStats;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedDiffStatsBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedFileConflicts;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedFileConflictsBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketParticipant;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiStubSupport;
import io.github.piotr_janczukowicz.http.HttpBody;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class BitbucketCommitsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketCommitsApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketCommitsApi(BitbucketCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<BitbucketCommitsApi> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            request.accept(new BitbucketCommitsApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void getCommit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketCommit.class, "commit.json")));

        final Optional<BitbucketCommit> result = call(api -> api.getCommit("workspace", "repo_slug", "commit"));

        assertThat(result).contains(CommonCatalogFixtures.commit());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/commit/commit");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/commit/commit");
    }

    @Test
    void getCommit_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/repositories/workspace/repo_slug/commit/commit", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketCommit> result = call(api -> api.getCommit("workspace", "repo_slug", "commit"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/commit/commit");
    }

    @Test
    void approveCommit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/commit/commit/approve",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketParticipant.class, "participant.json")));

        final BitbucketParticipant result = call(api -> api.approveCommit("workspace", "repo_slug", "commit"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.participant());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/commit/commit/approve");
        HTTP.verifyAbsentBody(POST, "/2.0/repositories/workspace/repo_slug/commit/commit/approve");
    }

    @Test
    void approveCommit_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/commit/commit/approve",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketCommitsApi, Object> request =
                api -> api.approveCommit("workspace", "repo_slug", "commit");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/commit/commit/approve");
    }

    @Test
    void unapproveCommit_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/commit/commit/approve",
                BitbucketApiStubSupport.noContent());

        run(api -> api.unapproveCommit("workspace", "repo_slug", "commit"));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/commit/commit/approve");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug/commit/commit/approve");
    }

    @Test
    void unapproveCommit_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/commit/commit/approve",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketCommitsApi> request = api -> api.unapproveCommit("workspace", "repo_slug", "commit");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/commit/commit/approve");
    }

    @Test
    void listCommitComments_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedCommitComments page = BitbucketPaginatedCommitCommentsBuilder.builder(
                        CommitsCatalogFixtures.paginatedCommitComments())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit/comments",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketCommitComment> items = call(api ->
                api.listCommitComments("workspace", "repo_slug", "commit").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/comments");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/comments", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/comments", "q");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/comments", "sort");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/comments");
    }

    @Test
    void listCommitComments_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/commit/commit/comments?page=2";
        final BitbucketPaginatedCommitComments last = BitbucketPaginatedCommitCommentsBuilder.builder(
                        CommitsCatalogFixtures.paginatedCommitComments())
                .next(null)
                .build();
        final BitbucketPaginatedCommitComments first =
                BitbucketPaginatedCommitCommentsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit/comments",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketCommitComment> items = call(api ->
                api.listCommitComments("workspace", "repo_slug", "commit").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/comments", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/comments", "page", "2");
    }

    @Test
    void createCommitComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/commit/commit/comments",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketCommitComment.class, "commit-comment.json")));

        final BitbucketCommitComment result = call(api -> api.createCommitComment(
                "workspace", "repo_slug", "commit", CommitsCatalogFixtures.createCommitCommentPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.commitComment());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/commit/commit/comments");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug/commit/commit/comments",
                BitbucketApiStubSupport.json(CommitsCatalogFixtures.createCommitCommentPayload()));
        HTTP.verifyHeader(
                POST,
                "/2.0/repositories/workspace/repo_slug/commit/commit/comments",
                "Content-Type",
                "application/json");
    }

    @Test
    void createCommitComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/commit/commit/comments",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketCommitsApi, Object> request = api -> api.createCommitComment(
                "workspace", "repo_slug", "commit", CommitsCatalogFixtures.createCommitCommentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/commit/commit/comments");
    }

    @Test
    void getCommitComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit/comments/3000000000",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketCommitComment.class, "commit-comment.json")));

        final Optional<BitbucketCommitComment> result =
                call(api -> api.getCommitComment("workspace", "repo_slug", "commit", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.commitComment());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/comments/3000000000");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/comments/3000000000");
    }

    @Test
    void getCommitComment_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit/comments/3000000000",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketCommitComment> result =
                call(api -> api.getCommitComment("workspace", "repo_slug", "commit", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/comments/3000000000");
    }

    @Test
    void updateCommitComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/comments/3000000000",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketCommitComment.class, "commit-comment.json")));

        final BitbucketCommitComment result = call(api -> api.updateCommitComment(
                "workspace",
                "repo_slug",
                "commit",
                3_000_000_000L,
                CommitsCatalogFixtures.updateCommitCommentPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.commitComment());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/commit/commit/comments/3000000000");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/comments/3000000000",
                BitbucketApiStubSupport.json(CommitsCatalogFixtures.updateCommitCommentPayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/comments/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateCommitComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/comments/3000000000",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketCommitsApi, Object> request = api -> api.updateCommitComment(
                "workspace",
                "repo_slug",
                "commit",
                3_000_000_000L,
                CommitsCatalogFixtures.updateCommitCommentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/commit/commit/comments/3000000000");
    }

    @Test
    void deleteCommitComment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/commit/commit/comments/3000000000",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteCommitComment("workspace", "repo_slug", "commit", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/commit/commit/comments/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug/commit/commit/comments/3000000000");
    }

    @Test
    void deleteCommitComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/commit/commit/comments/3000000000",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketCommitsApi> request =
                api -> api.deleteCommitComment("workspace", "repo_slug", "commit", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/commit/commit/comments/3000000000");
    }

    @Test
    void listCommits_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedChangeset page = BitbucketPaginatedChangesetBuilder.builder(
                        CommonCatalogFixtures.paginatedChangeset())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commits",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketCommit> items =
                call(api -> api.listCommits("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/commits");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commits", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commits", "include");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commits", "exclude");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commits", "path");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/commits");
    }

    @Test
    void listCommits_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/repositories/workspace/repo_slug/commits?page=2";
        final BitbucketPaginatedChangeset last = BitbucketPaginatedChangesetBuilder.builder(
                        CommonCatalogFixtures.paginatedChangeset())
                .next(null)
                .build();
        final BitbucketPaginatedChangeset first =
                BitbucketPaginatedChangesetBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commits",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketCommit> items =
                call(api -> api.listCommits("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/commits", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commits", "page", "2");
    }

    @Test
    void listCommitsWithIncludeAndExclude_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/commits",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPaginatedChangeset.class, "paginated-changeset.json")));

        final BitbucketPaginatedChangeset result = call(api -> api.listCommitsWithIncludeAndExclude(
                "workspace", "repo_slug", HttpBody.of("abc".getBytes(StandardCharsets.UTF_8))));

        assertThat(result).isEqualTo(CommonCatalogFixtures.paginatedChangeset());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/commits");
    }

    @Test
    void listCommitsWithIncludeAndExclude_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug/commits", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketCommitsApi, Object> request = api -> api.listCommitsWithIncludeAndExclude(
                "workspace", "repo_slug", HttpBody.of("abc".getBytes(StandardCharsets.UTF_8)));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/commits");
    }

    @Test
    void listCommitsWithIncludeAndExcludeWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/commits",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPaginatedChangeset.class, "paginated-changeset.json")));

        final BitbucketPaginatedChangeset result =
                call(api -> api.listCommitsWithIncludeAndExclude("workspace", "repo_slug"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.paginatedChangeset());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/commits");
        HTTP.verifyAbsentBody(POST, "/2.0/repositories/workspace/repo_slug/commits");
    }

    @Test
    void listCommitsWithIncludeAndExcludeWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug/commits", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketCommitsApi, Object> request =
                api -> api.listCommitsWithIncludeAndExclude("workspace", "repo_slug");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/commits");
    }

    @Test
    void listCommitsForRevision_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedChangeset page = BitbucketPaginatedChangesetBuilder.builder(
                        CommonCatalogFixtures.paginatedChangeset())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commits/revision",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketCommit> items = call(api ->
                api.listCommitsForRevision("workspace", "repo_slug", "revision").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/commits/revision");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commits/revision", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commits/revision", "include");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commits/revision", "exclude");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commits/revision", "path");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/commits/revision");
    }

    @Test
    void listCommitsForRevision_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/repositories/workspace/repo_slug/commits/revision?page=2";
        final BitbucketPaginatedChangeset last = BitbucketPaginatedChangesetBuilder.builder(
                        CommonCatalogFixtures.paginatedChangeset())
                .next(null)
                .build();
        final BitbucketPaginatedChangeset first =
                BitbucketPaginatedChangesetBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commits/revision",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketCommit> items = call(api ->
                api.listCommitsForRevision("workspace", "repo_slug", "revision").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/commits/revision", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commits/revision", "page", "2");
    }

    @Test
    void listCommitsForRevisionWithIncludeAndExclude_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/commits/revision",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPaginatedChangeset.class, "paginated-changeset.json")));

        final BitbucketPaginatedChangeset result = call(api -> api.listCommitsForRevisionWithIncludeAndExclude(
                "workspace", "repo_slug", "revision", HttpBody.of("abc".getBytes(StandardCharsets.UTF_8))));

        assertThat(result).isEqualTo(CommonCatalogFixtures.paginatedChangeset());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/commits/revision");
    }

    @Test
    void listCommitsForRevisionWithIncludeAndExclude_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug/commits/revision", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketCommitsApi, Object> request = api -> api.listCommitsForRevisionWithIncludeAndExclude(
                "workspace", "repo_slug", "revision", HttpBody.of("abc".getBytes(StandardCharsets.UTF_8)));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/commits/revision");
    }

    @Test
    void listCommitsForRevisionWithIncludeAndExcludeWithoutBody_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/commits/revision",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPaginatedChangeset.class, "paginated-changeset.json")));

        final BitbucketPaginatedChangeset result =
                call(api -> api.listCommitsForRevisionWithIncludeAndExclude("workspace", "repo_slug", "revision"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.paginatedChangeset());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/commits/revision");
        HTTP.verifyAbsentBody(POST, "/2.0/repositories/workspace/repo_slug/commits/revision");
    }

    @Test
    void listCommitsForRevisionWithIncludeAndExcludeWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug/commits/revision", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketCommitsApi, Object> request =
                api -> api.listCommitsForRevisionWithIncludeAndExclude("workspace", "repo_slug", "revision");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/commits/revision");
    }

    @Test
    void getDiffBetweenCommits_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/2.0/repositories/workspace/repo_slug/diff/spec", BitbucketApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.getDiffBetweenCommits("workspace", "repo_slug", "spec"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/diff/spec");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/diff/spec", "context");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/diff/spec", "path");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/diff/spec", "ignore_whitespace");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/diff/spec", "binary");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/diff/spec", "renames");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/diff/spec", "merge");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/diff/spec", "topic");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/diff/spec");
        HTTP.verifyHeader(GET, "/2.0/repositories/workspace/repo_slug/diff/spec", "Accept", "text/plain, */*;q=0.1");
    }

    @Test
    void listDiffStatsBetweenCommits_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedDiffStats page = BitbucketPaginatedDiffStatsBuilder.builder(
                        CommonCatalogFixtures.paginatedDiffStats())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/diffstat/spec",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketDiffStat> items =
                call(api -> api.listDiffStatsBetweenCommits("workspace", "repo_slug", "spec")
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/diffstat/spec");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/diffstat/spec", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/diffstat/spec", "ignore_whitespace");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/diffstat/spec", "merge");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/diffstat/spec", "path");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/diffstat/spec", "renames");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/diffstat/spec", "topic");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/diffstat/spec");
    }

    @Test
    void listDiffStatsBetweenCommits_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/repositories/workspace/repo_slug/diffstat/spec?page=2";
        final BitbucketPaginatedDiffStats last = BitbucketPaginatedDiffStatsBuilder.builder(
                        CommonCatalogFixtures.paginatedDiffStats())
                .next(null)
                .build();
        final BitbucketPaginatedDiffStats first =
                BitbucketPaginatedDiffStatsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/diffstat/spec",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketDiffStat> items =
                call(api -> api.listDiffStatsBetweenCommits("workspace", "repo_slug", "spec")
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/diffstat/spec", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/diffstat/spec", "page", "2");
    }

    @Test
    void listFileConflictsBetweenCommits_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedFileConflicts page = BitbucketPaginatedFileConflictsBuilder.builder(
                        CommonCatalogFixtures.paginatedFileConflicts())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/file-conflicts/spec",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketFileConflict> items =
                call(api -> api.listFileConflictsBetweenCommits("workspace", "repo_slug", "spec")
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/file-conflicts/spec");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/file-conflicts/spec", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/file-conflicts/spec");
    }

    @Test
    void listFileConflictsBetweenCommits_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/file-conflicts/spec?page=2";
        final BitbucketPaginatedFileConflicts last = BitbucketPaginatedFileConflictsBuilder.builder(
                        CommonCatalogFixtures.paginatedFileConflicts())
                .next(null)
                .build();
        final BitbucketPaginatedFileConflicts first =
                BitbucketPaginatedFileConflictsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/file-conflicts/spec",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketFileConflict> items =
                call(api -> api.listFileConflictsBetweenCommits("workspace", "repo_slug", "spec")
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/file-conflicts/spec", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/file-conflicts/spec", "page", "2");
    }

    @Test
    void getMergeBaseOfCommits_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/merge-base/revspec",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketCommit.class, "commit.json")));

        final Optional<BitbucketCommit> result =
                call(api -> api.getMergeBaseOfCommits("workspace", "repo_slug", "revspec"));

        assertThat(result).contains(CommonCatalogFixtures.commit());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/merge-base/revspec");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/merge-base/revspec");
    }

    @Test
    void getMergeBaseOfCommits_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/repositories/workspace/repo_slug/merge-base/revspec", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketCommit> result =
                call(api -> api.getMergeBaseOfCommits("workspace", "repo_slug", "revspec"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/merge-base/revspec");
    }

    @Test
    void getPatchBetweenCommits_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/2.0/repositories/workspace/repo_slug/patch/spec", BitbucketApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.getPatchBetweenCommits("workspace", "repo_slug", "spec"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/patch/spec");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/patch/spec");
        HTTP.verifyHeader(GET, "/2.0/repositories/workspace/repo_slug/patch/spec", "Accept", "text/plain, */*;q=0.1");
    }
}
