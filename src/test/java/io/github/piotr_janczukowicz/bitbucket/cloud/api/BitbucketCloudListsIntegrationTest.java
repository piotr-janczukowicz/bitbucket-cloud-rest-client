package io.github.piotr_janczukowicz.bitbucket.cloud.api;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.tuple;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.commits.BitbucketCommitsApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.commits.BitbucketListDiffStatsBetweenCommitsFilterBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketDiffStat;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketFileConflict;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepository;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketListPipelinesForRepositoryFilterBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelinesApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketListRepositoryPullRequestsFilterBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketListRepositoryPullRequestsState;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketPullRequestsApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories.BitbucketRepositoriesApi;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.test.http.StubHttpServer.RecordedRequest;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import java.util.List;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class BitbucketCloudListsIntegrationTest {

    private static final String REPOSITORIES = "/2.0/repositories/ws";
    private static final String PULL_REQUESTS = "/2.0/repositories/ws/repo/pullrequests";
    private static final String DIFF_STAT = "/2.0/repositories/ws/repo/diffstat/a..b";
    private static final String FILE_CONFLICTS = "/2.0/repositories/ws/repo/file-conflicts/a..b";
    private static final String PIPELINES = "/2.0/repositories/ws/repo/pipelines";

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static void stubComparison(final String redirecting, final String comparison, final String... items) {
        final String address = BitbucketApiStubSupport.baseUrl(HTTP) + comparison;
        HTTP.stubRedirect(redirecting, address + "?from_pullrequest_id=7&pagelen=2", 302);
        HTTP.stub(
                GET,
                comparison,
                BitbucketApiStubSupport.okJson("{\"values\":[" + items[0] + "],\"next\":\"" + address
                        + "?from_pullrequest_id=7&pagelen=2&page=2\"}"),
                BitbucketApiStubSupport.okJson("{\"values\":[" + items[1] + "]}"));
    }

    private static void assertComparisonWalked(
            final SoftAssertions softly, final String redirecting, final String comparison) {
        final List<RecordedRequest> requests = HTTP.requests();
        softly.assertThat(requests)
                .extracting(RecordedRequest::path, RecordedRequest::rawQuery)
                .containsExactly(
                        tuple(redirecting, "pagelen=2"),
                        tuple(comparison, "from_pullrequest_id=7&pagelen=2"),
                        tuple(comparison, "from_pullrequest_id=7&pagelen=2&page=2"));
        softly.assertThat(requests)
                .extracting(request -> request.header("Authorization").orElse(""))
                .containsOnly("Bearer token");
    }

    @Test
    void listRepositoriesInWorkspace_shouldFollowTheNextLink_whenTheFirstPageHasOne() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP) + REPOSITORIES + "?page=2";
        HTTP.stub(
                GET,
                REPOSITORIES,
                BitbucketApiStubSupport.okJson(
                        "{\"values\":[{\"name\":\"a\"},{\"name\":\"b\"}],\"next\":\"" + next + "\"}"),
                BitbucketApiStubSupport.okJson("{\"values\":[{\"name\":\"c\"}]}"));

        final List<BitbucketRepository> items;
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            items = new BitbucketRepositoriesApi(BitbucketCaller.of(client))
                    .listRepositoriesInWorkspace("ws", BitbucketPageRequest.byPage(2))
                    .all();
        }

        assertSoftly(softly -> {
            softly.assertThat(items).extracting(BitbucketRepository::name).containsExactly("a", "b", "c");
            softly.assertThat(HTTP.requests()).hasSize(2);
            softly.assertThat(HTTP.requests().getFirst().rawQuery()).isEqualTo("pagelen=2");
            softly.assertThat(HTTP.requests().getLast().rawQuery()).isEqualTo("page=2");
        });
    }

    @Test
    void listPipelinesForRepository_shouldKeepThePageNumber_whenTheFilterSetsOne() throws Exception {
        HTTP.stub(GET, PIPELINES, BitbucketApiStubSupport.okJson("{\"values\":[]}"));

        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            new BitbucketPipelinesApi(BitbucketCaller.of(client))
                    .listPipelinesForRepository(
                            "ws",
                            "repo",
                            BitbucketListPipelinesForRepositoryFilterBuilder.builder()
                                    .page(3)
                                    .build(),
                            BitbucketPageRequest.byPage(2));
        }

        assertSoftly(softly -> {
            softly.assertThat(HTTP.requests()).hasSize(1);
            softly.assertThat(HTTP.requests().getFirst().rawQuery()).isEqualTo("page=3&pagelen=2");
        });
    }

    @Test
    void listRepositoryPullRequests_shouldRepeatTheStateAndAskForFiftyItems_whenTheFilterHasTwoStates()
            throws Exception {
        HTTP.stub(GET, PULL_REQUESTS, BitbucketApiStubSupport.okJson("{\"values\":[]}"));

        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            new BitbucketPullRequestsApi(BitbucketCaller.of(client))
                    .listRepositoryPullRequests(
                            "ws",
                            "repo",
                            BitbucketListRepositoryPullRequestsFilterBuilder.builder()
                                    .state(List.of(
                                            BitbucketListRepositoryPullRequestsState.OPEN,
                                            BitbucketListRepositoryPullRequestsState.MERGED))
                                    .sort("-updated_on")
                                    .build());
        }

        assertThat(HTTP.requests())
                .extracting(RecordedRequest::rawQuery)
                .containsExactly("state=OPEN&state=MERGED&sort=-updated_on&pagelen=50");
    }

    @Test
    void listRepositoryPullRequests_shouldRefuseTheRequest_whenThePageSizeIsAboveFifty() throws Exception {
        final Throwable thrown;
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            final BitbucketPullRequestsApi api = new BitbucketPullRequestsApi(BitbucketCaller.of(client));

            thrown =
                    catchThrowable(() -> api.listRepositoryPullRequests("ws", "repo", BitbucketPageRequest.byPage(51)));
        }

        assertSoftly(softly -> {
            softly.assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
            softly.assertThat(HTTP.requests()).isEmpty();
        });
    }

    @Test
    void listDiffStatsForPullRequest_shouldWalkTheComparison_whenBitbucketRedirectsToIt() throws Exception {
        final String redirecting = PULL_REQUESTS + "/7/diffstat";
        stubComparison(
                redirecting,
                DIFF_STAT,
                "{\"type\":\"diffstat\",\"lines_added\":1}",
                "{\"type\":\"diffstat\",\"lines_added\":2}");

        final List<BitbucketDiffStat> items;
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            items = new BitbucketPullRequestsApi(BitbucketCaller.of(client))
                    .listDiffStatsForPullRequest("ws", "repo", 7, BitbucketPageRequest.byPage(2))
                    .all();
        }

        assertSoftly(softly -> {
            softly.assertThat(items).extracting(BitbucketDiffStat::linesAdded).containsExactly(1, 2);
            assertComparisonWalked(softly, redirecting, DIFF_STAT);
        });
    }

    @Test
    void listFileConflictsForPullRequest_shouldWalkTheComparison_whenBitbucketRedirectsToIt() throws Exception {
        final String redirecting = PULL_REQUESTS + "/7/conflicts";
        stubComparison(redirecting, FILE_CONFLICTS, "{\"path\":\"a.txt\"}", "{\"path\":\"b.txt\"}");

        final List<BitbucketFileConflict> items;
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            items = new BitbucketPullRequestsApi(BitbucketCaller.of(client))
                    .listFileConflictsForPullRequest("ws", "repo", 7, BitbucketPageRequest.byPage(2))
                    .all();
        }

        assertSoftly(softly -> {
            softly.assertThat(items).extracting(BitbucketFileConflict::path).containsExactly("a.txt", "b.txt");
            assertComparisonWalked(softly, redirecting, FILE_CONFLICTS);
        });
    }

    @Test
    void listDiffStatsBetweenCommits_shouldRepeatThePath_whenTheFilterHasTwoPaths() throws Exception {
        HTTP.stub(GET, DIFF_STAT, BitbucketApiStubSupport.okJson("{\"values\":[]}"));

        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            new BitbucketCommitsApi(BitbucketCaller.of(client))
                    .listDiffStatsBetweenCommits(
                            "ws",
                            "repo",
                            "a..b",
                            BitbucketListDiffStatsBetweenCommitsFilterBuilder.builder()
                                    .path(List.of("a.txt", "docs/b.md"))
                                    .build());
        }

        assertThat(HTTP.requests())
                .extracting(RecordedRequest::rawQuery)
                .containsExactly("path=a.txt&path=docs%2Fb.md&pagelen=100");
    }
}
