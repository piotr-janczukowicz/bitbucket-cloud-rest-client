package io.github.piotr_janczukowicz.bitbucket.cloud.api.mergequeues;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketMergeQueue;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketMergeQueuePullRequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class BitbucketMergeQueuesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketMergeQueuesApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketMergeQueuesApi(BitbucketCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<BitbucketMergeQueuesApi> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            request.accept(new BitbucketMergeQueuesApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void listMergeQueues_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedMergeQueues page = BitbucketPaginatedMergeQueuesBuilder.builder(
                        MergeQueuesCatalogFixtures.paginatedMergeQueues())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/merge-queues",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketMergeQueue> items =
                call(api -> api.listMergeQueues("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/merge-queues");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/merge-queues", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/merge-queues", "target_branch");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/merge-queues", "page");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/merge-queues");
    }

    @Test
    void listMergeQueues_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/repositories/workspace/repo_slug/merge-queues?page=2";
        final BitbucketPaginatedMergeQueues last = BitbucketPaginatedMergeQueuesBuilder.builder(
                        MergeQueuesCatalogFixtures.paginatedMergeQueues())
                .next(null)
                .build();
        final BitbucketPaginatedMergeQueues first =
                BitbucketPaginatedMergeQueuesBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/merge-queues",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketMergeQueue> items =
                call(api -> api.listMergeQueues("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/merge-queues", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/merge-queues", "page", "2");
    }

    @Test
    void getMergeQueue_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketMergeQueue.class, "merge-queue.json")));

        final Optional<BitbucketMergeQueue> result =
                call(api -> api.getMergeQueue("workspace", "repo_slug", "merge_queue_uuid"));

        assertThat(result).contains(CommonCatalogFixtures.mergeQueue());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid");
    }

    @Test
    void getMergeQueue_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketMergeQueue> result =
                call(api -> api.getMergeQueue("workspace", "repo_slug", "merge_queue_uuid"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid");
    }

    @Test
    void listMergeQueuePullRequests_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedMergeQueuePullRequests page = BitbucketPaginatedMergeQueuePullRequestsBuilder.builder(
                        MergeQueuesCatalogFixtures.paginatedMergeQueuePullRequests())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketMergeQueuePullRequest> items =
                call(api -> api.listMergeQueuePullRequests("workspace", "repo_slug", "merge_queue_uuid")
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue");
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue", "pagelen", "100");
        HTTP.verifyNoQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue", "page");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue");
    }

    @Test
    void listMergeQueuePullRequests_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue?page=2";
        final BitbucketPaginatedMergeQueuePullRequests last = BitbucketPaginatedMergeQueuePullRequestsBuilder.builder(
                        MergeQueuesCatalogFixtures.paginatedMergeQueuePullRequests())
                .next(null)
                .build();
        final BitbucketPaginatedMergeQueuePullRequests first = BitbucketPaginatedMergeQueuePullRequestsBuilder.builder(
                        last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketMergeQueuePullRequest> items =
                call(api -> api.listMergeQueuePullRequests("workspace", "repo_slug", "merge_queue_uuid")
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue", 2);
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue", "page", "2");
    }

    @Test
    void getMergeQueuePullRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue/3000000000",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketMergeQueuePullRequest.class, "merge-queue-pull-request.json")));

        final Optional<BitbucketMergeQueuePullRequest> result =
                call(api -> api.getMergeQueuePullRequest("workspace", "repo_slug", "merge_queue_uuid", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.mergeQueuePullRequest());
        HTTP.verifyRequested(
                GET, "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue/3000000000");
        HTTP.verifyAbsentBody(
                GET, "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue/3000000000");
    }

    @Test
    void getMergeQueuePullRequest_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue/3000000000",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketMergeQueuePullRequest> result =
                call(api -> api.getMergeQueuePullRequest("workspace", "repo_slug", "merge_queue_uuid", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue/3000000000");
    }

    @Test
    void removePullRequestFromMergeQueue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue/3000000000",
                BitbucketApiStubSupport.noContent());

        run(api -> api.removePullRequestFromMergeQueue("workspace", "repo_slug", "merge_queue_uuid", 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE, "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue/3000000000");
    }

    @Test
    void removePullRequestFromMergeQueue_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue/3000000000",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketMergeQueuesApi> request = api ->
                api.removePullRequestFromMergeQueue("workspace", "repo_slug", "merge_queue_uuid", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue/3000000000");
    }
}
