package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommentResolution;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommit;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitStatus;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketDefaultReviewerAndType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketDiffStat;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketFileConflict;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedAccounts;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedAccountsBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedChangeset;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedChangesetBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedCommitStatuses;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedCommitStatusesBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedDefaultReviewerAndType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedDefaultReviewerAndTypeBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedDiffStats;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedDiffStatsBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedFileConflicts;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedFileConflictsBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedPullRequests;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedPullRequestsBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketParticipant;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestComment;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiStubSupport;
import io.github.piotr_janczukowicz.http.client.HttpResult;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class BitbucketPullRequestsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketPullRequestsApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketPullRequestsApi(BitbucketCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<BitbucketPullRequestsApi> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            request.accept(new BitbucketPullRequestsApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void listPullRequestsForCommit_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedPullRequests page = BitbucketPaginatedPullRequestsBuilder.builder(
                        CommonCatalogFixtures.paginatedPullRequests())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit/pullrequests",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketPullRequest> items =
                call(api -> api.listPullRequestsForCommit("workspace", "repo_slug", "commit")
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/pullrequests");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/pullrequests", "pagelen", "50");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/pullrequests", "page");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/pullrequests");
    }

    @Test
    void listPullRequestsForCommit_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/commit/commit/pullrequests?page=2";
        final BitbucketPaginatedPullRequests last = BitbucketPaginatedPullRequestsBuilder.builder(
                        CommonCatalogFixtures.paginatedPullRequests())
                .next(null)
                .build();
        final BitbucketPaginatedPullRequests first =
                BitbucketPaginatedPullRequestsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit/pullrequests",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketPullRequest> items =
                call(api -> api.listPullRequestsForCommit("workspace", "repo_slug", "commit")
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/pullrequests", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/pullrequests", "page", "2");
    }

    @Test
    void listDefaultReviewers_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedAccounts page = BitbucketPaginatedAccountsBuilder.builder(
                        CommonCatalogFixtures.paginatedAccounts())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/default-reviewers",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketAccount> items =
                call(api -> api.listDefaultReviewers("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/default-reviewers");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/default-reviewers", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/default-reviewers");
    }

    @Test
    void listDefaultReviewers_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/default-reviewers?page=2";
        final BitbucketPaginatedAccounts last = BitbucketPaginatedAccountsBuilder.builder(
                        CommonCatalogFixtures.paginatedAccounts())
                .next(null)
                .build();
        final BitbucketPaginatedAccounts first =
                BitbucketPaginatedAccountsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/default-reviewers",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketAccount> items =
                call(api -> api.listDefaultReviewers("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/default-reviewers", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/default-reviewers", "page", "2");
    }

    @Test
    void getDefaultReviewer_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/default-reviewers/target_username",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketAccount.class, "account.json")));

        final Optional<BitbucketAccount> result =
                call(api -> api.getDefaultReviewer("workspace", "repo_slug", "target_username"));

        assertThat(result).contains(CommonCatalogFixtures.account());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/default-reviewers/target_username");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/default-reviewers/target_username");
    }

    @Test
    void getDefaultReviewer_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/default-reviewers/target_username",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketAccount> result =
                call(api -> api.getDefaultReviewer("workspace", "repo_slug", "target_username"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/default-reviewers/target_username");
    }

    @Test
    void addDefaultReviewer_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/default-reviewers/target_username",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketAccount.class, "account.json")));

        final BitbucketAccount result =
                call(api -> api.addDefaultReviewer("workspace", "repo_slug", "target_username"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.account());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/default-reviewers/target_username");
        HTTP.verifyAbsentBody(PUT, "/2.0/repositories/workspace/repo_slug/default-reviewers/target_username");
    }

    @Test
    void addDefaultReviewer_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/default-reviewers/target_username",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPullRequestsApi, Object> request =
                api -> api.addDefaultReviewer("workspace", "repo_slug", "target_username");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/default-reviewers/target_username");
    }

    @Test
    void deleteDefaultReviewer_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/default-reviewers/target_username",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteDefaultReviewer("workspace", "repo_slug", "target_username"));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/default-reviewers/target_username");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug/default-reviewers/target_username");
    }

    @Test
    void deleteDefaultReviewer_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/default-reviewers/target_username",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPullRequestsApi> request =
                api -> api.deleteDefaultReviewer("workspace", "repo_slug", "target_username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/default-reviewers/target_username");
    }

    @Test
    void listEffectiveDefaultReviewers_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedDefaultReviewerAndType page = BitbucketPaginatedDefaultReviewerAndTypeBuilder.builder(
                        CommonCatalogFixtures.paginatedDefaultReviewerAndType())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/effective-default-reviewers",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketDefaultReviewerAndType> items = call(api ->
                api.listEffectiveDefaultReviewers("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/effective-default-reviewers");
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/effective-default-reviewers", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/effective-default-reviewers");
    }

    @Test
    void listEffectiveDefaultReviewers_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/effective-default-reviewers?page=2";
        final BitbucketPaginatedDefaultReviewerAndType last = BitbucketPaginatedDefaultReviewerAndTypeBuilder.builder(
                        CommonCatalogFixtures.paginatedDefaultReviewerAndType())
                .next(null)
                .build();
        final BitbucketPaginatedDefaultReviewerAndType first = BitbucketPaginatedDefaultReviewerAndTypeBuilder.builder(
                        last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/effective-default-reviewers",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketDefaultReviewerAndType> items = call(api ->
                api.listEffectiveDefaultReviewers("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/effective-default-reviewers", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/effective-default-reviewers", "page", "2");
    }

    @Test
    void listRepositoryPullRequests_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedPullRequests page = BitbucketPaginatedPullRequestsBuilder.builder(
                        CommonCatalogFixtures.paginatedPullRequests())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketPullRequest> items = call(
                api -> api.listRepositoryPullRequests("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pullrequests", "pagelen", "50");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pullrequests", "state");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pullrequests", "q");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pullrequests", "sort");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pullrequests");
    }

    @Test
    void listRepositoryPullRequests_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/repositories/workspace/repo_slug/pullrequests?page=2";
        final BitbucketPaginatedPullRequests last = BitbucketPaginatedPullRequestsBuilder.builder(
                        CommonCatalogFixtures.paginatedPullRequests())
                .next(null)
                .build();
        final BitbucketPaginatedPullRequests first =
                BitbucketPaginatedPullRequestsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketPullRequest> items = call(
                api -> api.listRepositoryPullRequests("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pullrequests", "page", "2");
    }

    @Test
    void createPullRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketPullRequest.class, "pull-request.json")));

        final BitbucketPullRequest result = call(api -> api.createPullRequest(
                "workspace", "repo_slug", PullRequestsCatalogFixtures.createPullRequestPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequest());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pullrequests");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests",
                BitbucketApiStubSupport.json(PullRequestsCatalogFixtures.createPullRequestPayload()));
        HTTP.verifyHeader(
                POST, "/2.0/repositories/workspace/repo_slug/pullrequests", "Content-Type", "application/json");
    }

    @Test
    void createPullRequest_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug/pullrequests", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPullRequestsApi, Object> request = api ->
                api.createPullRequest("workspace", "repo_slug", PullRequestsCatalogFixtures.createPullRequestPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pullrequests");
    }

    @Test
    void createPullRequestWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketPullRequest.class, "pull-request.json")));

        final BitbucketPullRequest result = call(api -> api.createPullRequest("workspace", "repo_slug"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequest());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pullrequests");
        HTTP.verifyAbsentBody(POST, "/2.0/repositories/workspace/repo_slug/pullrequests");
    }

    @Test
    void createPullRequestWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug/pullrequests", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPullRequestsApi, Object> request =
                api -> api.createPullRequest("workspace", "repo_slug");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pullrequests");
    }

    @Test
    void listRepositoryPullRequestActivityLog_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketListRepositoryPullRequestActivityLogResponse page =
                BitbucketListRepositoryPullRequestActivityLogResponseBuilder.builder(
                                PullRequestsCatalogFixtures.listRepositoryPullRequestActivityLogResponse())
                        .next(null)
                        .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/activity",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketPullRequestActivity> items =
                call(api -> api.listRepositoryPullRequestActivityLog("workspace", "repo_slug")
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/activity");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/activity", "pagelen", "50");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/activity");
    }

    @Test
    void listRepositoryPullRequestActivityLog_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/pullrequests/activity?page=2";
        final BitbucketListRepositoryPullRequestActivityLogResponse last =
                BitbucketListRepositoryPullRequestActivityLogResponseBuilder.builder(
                                PullRequestsCatalogFixtures.listRepositoryPullRequestActivityLogResponse())
                        .next(null)
                        .build();
        final BitbucketListRepositoryPullRequestActivityLogResponse first =
                BitbucketListRepositoryPullRequestActivityLogResponseBuilder.builder(last)
                        .next(next)
                        .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/activity",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketPullRequestActivity> items =
                call(api -> api.listRepositoryPullRequestActivityLog("workspace", "repo_slug")
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/activity", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/activity", "page", "2");
    }

    @Test
    void getPullRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketPullRequest.class, "pull-request.json")));

        final Optional<BitbucketPullRequest> result =
                call(api -> api.getPullRequest("workspace", "repo_slug", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.pullRequest());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000");
    }

    @Test
    void getPullRequest_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketPullRequest> result =
                call(api -> api.getPullRequest("workspace", "repo_slug", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000");
    }

    @Test
    void updatePullRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketPullRequest.class, "pull-request.json")));

        final BitbucketPullRequest result = call(api -> api.updatePullRequest(
                "workspace", "repo_slug", 3_000_000_000L, PullRequestsCatalogFixtures.updatePullRequestPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequest());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000",
                BitbucketApiStubSupport.json(PullRequestsCatalogFixtures.updatePullRequestPayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updatePullRequest_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPullRequestsApi, Object> request = api -> api.updatePullRequest(
                "workspace", "repo_slug", 3_000_000_000L, PullRequestsCatalogFixtures.updatePullRequestPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000");
    }

    @Test
    void updatePullRequestWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketPullRequest.class, "pull-request.json")));

        final BitbucketPullRequest result =
                call(api -> api.updatePullRequest("workspace", "repo_slug", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequest());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000");
        HTTP.verifyAbsentBody(PUT, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000");
    }

    @Test
    void updatePullRequestWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPullRequestsApi, Object> request =
                api -> api.updatePullRequest("workspace", "repo_slug", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000");
    }

    @Test
    void listActivityLogForPullRequest_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketListActivityLogForPullRequestResponse page =
                BitbucketListActivityLogForPullRequestResponseBuilder.builder(
                                PullRequestsCatalogFixtures.listActivityLogForPullRequestResponse())
                        .next(null)
                        .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/activity",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketPullRequestActivity> items =
                call(api -> api.listActivityLogForPullRequest("workspace", "repo_slug", 3_000_000_000L)
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/activity");
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/activity", "pagelen", "50");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/activity");
    }

    @Test
    void listActivityLogForPullRequest_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/activity?page=2";
        final BitbucketListActivityLogForPullRequestResponse last =
                BitbucketListActivityLogForPullRequestResponseBuilder.builder(
                                PullRequestsCatalogFixtures.listActivityLogForPullRequestResponse())
                        .next(null)
                        .build();
        final BitbucketListActivityLogForPullRequestResponse first =
                BitbucketListActivityLogForPullRequestResponseBuilder.builder(last)
                        .next(next)
                        .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/activity",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketPullRequestActivity> items =
                call(api -> api.listActivityLogForPullRequest("workspace", "repo_slug", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/activity", 2);
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/activity", "page", "2");
    }

    @Test
    void approvePullRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/approve",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketParticipant.class, "participant.json")));

        final BitbucketParticipant result =
                call(api -> api.approvePullRequest("workspace", "repo_slug", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.participant());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/approve");
        HTTP.verifyAbsentBody(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/approve");
    }

    @Test
    void approvePullRequest_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/approve",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPullRequestsApi, Object> request =
                api -> api.approvePullRequest("workspace", "repo_slug", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/approve");
    }

    @Test
    void unapprovePullRequest_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/approve",
                BitbucketApiStubSupport.noContent());

        run(api -> api.unapprovePullRequest("workspace", "repo_slug", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/approve");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/approve");
    }

    @Test
    void unapprovePullRequest_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/approve",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPullRequestsApi> request =
                api -> api.unapprovePullRequest("workspace", "repo_slug", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/approve");
    }

    @Test
    void listPullRequestComments_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedPullRequestComments page = BitbucketPaginatedPullRequestCommentsBuilder.builder(
                        PullRequestsCatalogFixtures.paginatedPullRequestComments())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketPullRequestComment> items =
                call(api -> api.listPullRequestComments("workspace", "repo_slug", 3_000_000_000L)
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments");
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments", "q");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments", "sort");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments");
    }

    @Test
    void listPullRequestComments_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments?page=2";
        final BitbucketPaginatedPullRequestComments last = BitbucketPaginatedPullRequestCommentsBuilder.builder(
                        PullRequestsCatalogFixtures.paginatedPullRequestComments())
                .next(null)
                .build();
        final BitbucketPaginatedPullRequestComments first = BitbucketPaginatedPullRequestCommentsBuilder.builder(last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketPullRequestComment> items =
                call(api -> api.listPullRequestComments("workspace", "repo_slug", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments", 2);
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments", "page", "2");
    }

    @Test
    void createPullRequestComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPullRequestComment.class, "pull-request-comment.json")));

        final BitbucketPullRequestComment result = call(api -> api.createPullRequestComment(
                "workspace",
                "repo_slug",
                3_000_000_000L,
                PullRequestsCatalogFixtures.createPullRequestCommentPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequestComment());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments",
                BitbucketApiStubSupport.json(PullRequestsCatalogFixtures.createPullRequestCommentPayload()));
        HTTP.verifyHeader(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments",
                "Content-Type",
                "application/json");
    }

    @Test
    void createPullRequestComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPullRequestsApi, Object> request = api -> api.createPullRequestComment(
                "workspace",
                "repo_slug",
                3_000_000_000L,
                PullRequestsCatalogFixtures.createPullRequestCommentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments");
    }

    @Test
    void getPullRequestComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPullRequestComment.class, "pull-request-comment.json")));

        final Optional<BitbucketPullRequestComment> result =
                call(api -> api.getPullRequestComment("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.pullRequestComment());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000");
    }

    @Test
    void getPullRequestComment_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketPullRequestComment> result =
                call(api -> api.getPullRequestComment("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000");
    }

    @Test
    void updatePullRequestComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPullRequestComment.class, "pull-request-comment.json")));

        final BitbucketPullRequestComment result = call(api -> api.updatePullRequestComment(
                "workspace",
                "repo_slug",
                3_000_000_000L,
                3_000_000_000L,
                PullRequestsCatalogFixtures.updatePullRequestCommentPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequestComment());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000",
                BitbucketApiStubSupport.json(PullRequestsCatalogFixtures.updatePullRequestCommentPayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updatePullRequestComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPullRequestsApi, Object> request = api -> api.updatePullRequestComment(
                "workspace",
                "repo_slug",
                3_000_000_000L,
                3_000_000_000L,
                PullRequestsCatalogFixtures.updatePullRequestCommentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000");
    }

    @Test
    void deletePullRequestComment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deletePullRequestComment("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000");
    }

    @Test
    void deletePullRequestComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPullRequestsApi> request =
                api -> api.deletePullRequestComment("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000");
    }

    @Test
    void resolveCommentThread_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000/resolve",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketCommentResolution.class, "comment-resolution.json")));

        final BitbucketCommentResolution result =
                call(api -> api.resolveCommentThread("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.commentResolution());
        HTTP.verifyRequested(
                POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000/resolve");
        HTTP.verifyAbsentBody(
                POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000/resolve");
    }

    @Test
    void resolveCommentThread_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000/resolve",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPullRequestsApi, Object> request =
                api -> api.resolveCommentThread("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000/resolve");
    }

    @Test
    void reopenCommentThread_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000/resolve",
                BitbucketApiStubSupport.noContent());

        run(api -> api.reopenCommentThread("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000/resolve");
        HTTP.verifyAbsentBody(
                DELETE, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000/resolve");
    }

    @Test
    void reopenCommentThread_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000/resolve",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPullRequestsApi> request =
                api -> api.reopenCommentThread("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/comments/3000000000/resolve");
    }

    @Test
    void listCommitsOnPullRequest_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedChangeset page = BitbucketPaginatedChangesetBuilder.builder(
                        CommonCatalogFixtures.paginatedChangeset())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/commits",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketCommit> items =
                call(api -> api.listCommitsOnPullRequest("workspace", "repo_slug", 3_000_000_000L)
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/commits");
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/commits", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/commits");
    }

    @Test
    void listCommitsOnPullRequest_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/commits?page=2";
        final BitbucketPaginatedChangeset last = BitbucketPaginatedChangesetBuilder.builder(
                        CommonCatalogFixtures.paginatedChangeset())
                .next(null)
                .build();
        final BitbucketPaginatedChangeset first =
                BitbucketPaginatedChangesetBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/commits",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketCommit> items =
                call(api -> api.listCommitsOnPullRequest("workspace", "repo_slug", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/commits", 2);
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/commits", "page", "2");
    }

    @Test
    void listFileConflictsForPullRequest_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedFileConflicts page = BitbucketPaginatedFileConflictsBuilder.builder(
                        CommonCatalogFixtures.paginatedFileConflicts())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/conflicts",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketFileConflict> items =
                call(api -> api.listFileConflictsForPullRequest("workspace", "repo_slug", 3_000_000_000L)
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/conflicts");
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/conflicts", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/conflicts");
    }

    @Test
    void listFileConflictsForPullRequest_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/conflicts?page=2";
        final BitbucketPaginatedFileConflicts last = BitbucketPaginatedFileConflictsBuilder.builder(
                        CommonCatalogFixtures.paginatedFileConflicts())
                .next(null)
                .build();
        final BitbucketPaginatedFileConflicts first =
                BitbucketPaginatedFileConflictsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/conflicts",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketFileConflict> items =
                call(api -> api.listFileConflictsForPullRequest("workspace", "repo_slug", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/conflicts", 2);
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/conflicts", "page", "2");
    }

    @Test
    void declinePullRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/decline",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketPullRequest.class, "pull-request.json")));

        final BitbucketPullRequest result =
                call(api -> api.declinePullRequest("workspace", "repo_slug", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequest());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/decline");
        HTTP.verifyAbsentBody(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/decline");
    }

    @Test
    void declinePullRequest_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/decline",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPullRequestsApi, Object> request =
                api -> api.declinePullRequest("workspace", "repo_slug", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/decline");
    }

    @Test
    void getPullRequestDiff_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        HTTP.stubRedirect(
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/diff",
                "https://bitbucket.example.test/files/1",
                302);

        final URI location = call(api -> api.getPullRequestDiff("workspace", "repo_slug", 3_000_000_000L));

        assertThat(location).hasToString("https://bitbucket.example.test/files/1");
    }

    @Test
    void getPullRequestDiff_shouldWriteTheBytes_whenTheRedirectLeadsToAFile() throws Exception {
        HTTP.stubRedirect(
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/diff",
                HTTP.uri("/redirected.bin").toString(),
                302);
        HTTP.stub(GET, "/redirected.bin", StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getPullRequestDiff("workspace", "repo_slug", 3_000_000_000L, out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/redirected.bin");
        HTTP.verifyHeader(GET, "/redirected.bin", "Accept", "*/*");
    }

    @Test
    void listDiffStatsForPullRequest_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedDiffStats page = BitbucketPaginatedDiffStatsBuilder.builder(
                        CommonCatalogFixtures.paginatedDiffStats())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/diffstat",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketDiffStat> items =
                call(api -> api.listDiffStatsForPullRequest("workspace", "repo_slug", 3_000_000_000L)
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/diffstat");
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/diffstat", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/diffstat");
    }

    @Test
    void listDiffStatsForPullRequest_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/diffstat?page=2";
        final BitbucketPaginatedDiffStats last = BitbucketPaginatedDiffStatsBuilder.builder(
                        CommonCatalogFixtures.paginatedDiffStats())
                .next(null)
                .build();
        final BitbucketPaginatedDiffStats first =
                BitbucketPaginatedDiffStatsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/diffstat",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketDiffStat> items =
                call(api -> api.listDiffStatsForPullRequest("workspace", "repo_slug", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/diffstat", 2);
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/diffstat", "page", "2");
    }

    @Test
    void mergePullRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketPullRequest.class, "pull-request.json")));

        final HttpResult<BitbucketPullRequest> result = call(api -> api.mergePullRequest(
                "workspace", "repo_slug", 3_000_000_000L, PullRequestsCatalogFixtures.mergePullRequestPayload()));

        assertThat(result.value()).contains(CommonCatalogFixtures.pullRequest());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge");
        HTTP.verifyNoQueryParam(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge", "async");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge",
                BitbucketApiStubSupport.json(PullRequestsCatalogFixtures.mergePullRequestPayload()));
        HTTP.verifyHeader(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge",
                "Content-Type",
                "application/json");
    }

    @Test
    void mergePullRequest_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPullRequestsApi, Object> request = api -> api.mergePullRequest(
                "workspace", "repo_slug", 3_000_000_000L, PullRequestsCatalogFixtures.mergePullRequestPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge");
    }

    @Test
    void mergePullRequest_shouldReturnTheLocation_whenTheRequestIsOnlyAccepted() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge",
                StubHttpServer.status(202).header("Location", "https://bitbucket.example.test/tasks/1"));

        final HttpResult<BitbucketPullRequest> result = call(api -> api.mergePullRequest(
                "workspace", "repo_slug", 3_000_000_000L, PullRequestsCatalogFixtures.mergePullRequestPayload()));

        assertThat(result.value()).isEmpty();
        assertThat(result.response().header("Location")).contains("https://bitbucket.example.test/tasks/1");
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge");
        HTTP.verifyNoQueryParam(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge", "async");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge",
                BitbucketApiStubSupport.json(PullRequestsCatalogFixtures.mergePullRequestPayload()));
        HTTP.verifyHeader(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge",
                "Content-Type",
                "application/json");
    }

    @Test
    void mergePullRequestWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketPullRequest.class, "pull-request.json")));

        final HttpResult<BitbucketPullRequest> result =
                call(api -> api.mergePullRequest("workspace", "repo_slug", 3_000_000_000L));

        assertThat(result.value()).contains(CommonCatalogFixtures.pullRequest());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge");
        HTTP.verifyNoQueryParam(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge", "async");
        HTTP.verifyAbsentBody(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge");
    }

    @Test
    void mergePullRequestWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPullRequestsApi, Object> request =
                api -> api.mergePullRequest("workspace", "repo_slug", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge");
    }

    @Test
    void mergePullRequestWithoutBody_shouldReturnTheLocation_whenTheRequestIsOnlyAccepted() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge",
                StubHttpServer.status(202).header("Location", "https://bitbucket.example.test/tasks/1"));

        final HttpResult<BitbucketPullRequest> result =
                call(api -> api.mergePullRequest("workspace", "repo_slug", 3_000_000_000L));

        assertThat(result.value()).isEmpty();
        assertThat(result.response().header("Location")).contains("https://bitbucket.example.test/tasks/1");
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge");
        HTTP.verifyNoQueryParam(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge", "async");
        HTTP.verifyAbsentBody(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge");
    }

    @Test
    void getMergeTaskStatusForPullRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge/task-status/task_id",
                BitbucketApiStubSupport.okJson(FileUtils.readString(
                        BitbucketGetMergeTaskStatusForPullRequestResponse.class,
                        "get-merge-task-status-for-pull-request-response.json")));

        final Optional<BitbucketGetMergeTaskStatusForPullRequestResponse> result =
                call(api -> api.getMergeTaskStatusForPullRequest("workspace", "repo_slug", 3_000_000_000L, "task_id"));

        assertThat(result).contains(PullRequestsCatalogFixtures.getMergeTaskStatusForPullRequestResponse());
        HTTP.verifyRequested(
                GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge/task-status/task_id");
        HTTP.verifyAbsentBody(
                GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge/task-status/task_id");
    }

    @Test
    void getMergeTaskStatusForPullRequest_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge/task-status/task_id",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketGetMergeTaskStatusForPullRequestResponse> result =
                call(api -> api.getMergeTaskStatusForPullRequest("workspace", "repo_slug", 3_000_000_000L, "task_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/merge/task-status/task_id");
    }

    @Test
    void listPullRequestMergeabilityChecks_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/mergeability/checks",
                BitbucketApiStubSupport.okJson(FileUtils.readString(
                        BitbucketPullRequestMergeabilityChecks.class, "pull-request-mergeability-checks.json")));

        final Optional<BitbucketPullRequestMergeabilityChecks> result =
                call(api -> api.listPullRequestMergeabilityChecks("workspace", "repo_slug", 3_000_000_000L));

        assertThat(result).contains(PullRequestsCatalogFixtures.pullRequestMergeabilityChecks());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/mergeability/checks");
        HTTP.verifyNoQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/mergeability/checks", "q");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/mergeability/checks");
    }

    @Test
    void listPullRequestMergeabilityChecks_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/mergeability/checks",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketPullRequestMergeabilityChecks> result =
                call(api -> api.listPullRequestMergeabilityChecks("workspace", "repo_slug", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/mergeability/checks");
    }

    @Test
    void getPatchForPullRequest_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        HTTP.stubRedirect(
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/patch",
                "https://bitbucket.example.test/files/1",
                302);

        final URI location = call(api -> api.getPatchForPullRequest("workspace", "repo_slug", 3_000_000_000L));

        assertThat(location).hasToString("https://bitbucket.example.test/files/1");
    }

    @Test
    void getPatchForPullRequest_shouldWriteTheBytes_whenTheRedirectLeadsToAFile() throws Exception {
        HTTP.stubRedirect(
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/patch",
                HTTP.uri("/redirected.bin").toString(),
                302);
        HTTP.stub(GET, "/redirected.bin", StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getPatchForPullRequest("workspace", "repo_slug", 3_000_000_000L, out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/redirected.bin");
        HTTP.verifyHeader(GET, "/redirected.bin", "Accept", "*/*");
    }

    @Test
    void createPullRequestChangeRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/request-changes",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketParticipant.class, "participant.json")));

        final BitbucketParticipant result =
                call(api -> api.createPullRequestChangeRequest("workspace", "repo_slug", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.participant());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/request-changes");
        HTTP.verifyAbsentBody(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/request-changes");
    }

    @Test
    void createPullRequestChangeRequest_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/request-changes",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPullRequestsApi, Object> request =
                api -> api.createPullRequestChangeRequest("workspace", "repo_slug", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/request-changes");
    }

    @Test
    void deletePullRequestChangeRequest_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/request-changes",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deletePullRequestChangeRequest("workspace", "repo_slug", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/request-changes");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/request-changes");
    }

    @Test
    void deletePullRequestChangeRequest_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/request-changes",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPullRequestsApi> request =
                api -> api.deletePullRequestChangeRequest("workspace", "repo_slug", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/request-changes");
    }

    @Test
    void listCommitStatusesForPullRequest_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedCommitStatuses page = BitbucketPaginatedCommitStatusesBuilder.builder(
                        CommonCatalogFixtures.paginatedCommitStatuses())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/statuses",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketCommitStatus> items =
                call(api -> api.listCommitStatusesForPullRequest("workspace", "repo_slug", 3_000_000_000L)
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/statuses");
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/statuses", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/statuses", "q");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/statuses", "sort");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/statuses");
    }

    @Test
    void listCommitStatusesForPullRequest_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/statuses?page=2";
        final BitbucketPaginatedCommitStatuses last = BitbucketPaginatedCommitStatusesBuilder.builder(
                        CommonCatalogFixtures.paginatedCommitStatuses())
                .next(null)
                .build();
        final BitbucketPaginatedCommitStatuses first =
                BitbucketPaginatedCommitStatusesBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/statuses",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketCommitStatus> items =
                call(api -> api.listCommitStatusesForPullRequest("workspace", "repo_slug", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/statuses", 2);
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/statuses", "page", "2");
    }

    @Test
    void listPullRequestTasks_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedTasks page = BitbucketPaginatedTasksBuilder.builder(
                        PullRequestsCatalogFixtures.paginatedTasks())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketPullRequestCommentTask> items =
                call(api -> api.listPullRequestTasks("workspace", "repo_slug", 3_000_000_000L)
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks");
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks", "q");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks", "sort");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks");
    }

    @Test
    void listPullRequestTasks_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks?page=2";
        final BitbucketPaginatedTasks last = BitbucketPaginatedTasksBuilder.builder(
                        PullRequestsCatalogFixtures.paginatedTasks())
                .next(null)
                .build();
        final BitbucketPaginatedTasks first =
                BitbucketPaginatedTasksBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketPullRequestCommentTask> items =
                call(api -> api.listPullRequestTasks("workspace", "repo_slug", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks", "page", "2");
    }

    @Test
    void createPullRequestTask_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPullRequestCommentTask.class, "pull-request-comment-task.json")));

        final BitbucketPullRequestCommentTask result = call(api -> api.createPullRequestTask(
                "workspace", "repo_slug", 3_000_000_000L, PullRequestsCatalogFixtures.createPullRequestTaskPayload()));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestCommentTask());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks",
                BitbucketApiStubSupport.json(PullRequestsCatalogFixtures.createPullRequestTaskPayload()));
        HTTP.verifyHeader(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks",
                "Content-Type",
                "application/json");
    }

    @Test
    void createPullRequestTask_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPullRequestsApi, Object> request = api -> api.createPullRequestTask(
                "workspace", "repo_slug", 3_000_000_000L, PullRequestsCatalogFixtures.createPullRequestTaskPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks");
    }

    @Test
    void getPullRequestTask_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks/3000000000",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPullRequestCommentTask.class, "pull-request-comment-task.json")));

        final Optional<BitbucketPullRequestCommentTask> result =
                call(api -> api.getPullRequestTask("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(PullRequestsCatalogFixtures.pullRequestCommentTask());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks/3000000000");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks/3000000000");
    }

    @Test
    void getPullRequestTask_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks/3000000000",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketPullRequestCommentTask> result =
                call(api -> api.getPullRequestTask("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks/3000000000");
    }

    @Test
    void updatePullRequestTask_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks/3000000000",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketPullRequestCommentTask.class, "pull-request-comment-task.json")));

        final BitbucketPullRequestCommentTask result = call(api -> api.updatePullRequestTask(
                "workspace",
                "repo_slug",
                3_000_000_000L,
                3_000_000_000L,
                PullRequestsCatalogFixtures.updatePullRequestTaskPayload()));

        assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestCommentTask());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks/3000000000");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks/3000000000",
                BitbucketApiStubSupport.json(PullRequestsCatalogFixtures.updatePullRequestTaskPayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updatePullRequestTask_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks/3000000000",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketPullRequestsApi, Object> request = api -> api.updatePullRequestTask(
                "workspace",
                "repo_slug",
                3_000_000_000L,
                3_000_000_000L,
                PullRequestsCatalogFixtures.updatePullRequestTaskPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks/3000000000");
    }

    @Test
    void deletePullRequestTask_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks/3000000000",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deletePullRequestTask("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks/3000000000");
    }

    @Test
    void deletePullRequestTask_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks/3000000000",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPullRequestsApi> request =
                api -> api.deletePullRequestTask("workspace", "repo_slug", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/pullrequests/3000000000/tasks/3000000000");
    }
}
