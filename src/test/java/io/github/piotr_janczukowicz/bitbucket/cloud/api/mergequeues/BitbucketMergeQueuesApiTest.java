package io.github.piotr_janczukowicz.bitbucket.cloud.api.mergequeues;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketMergeQueue;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketMergeQueuePullRequest;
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
class BitbucketMergeQueuesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private BitbucketMergeQueuesApi api() {
        return new BitbucketMergeQueuesApi(BitbucketApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketMergeQueuesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listMergeQueues_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedMergeQueues.class, "paginated-merge-queues.json")));

        final BitbucketPage<BitbucketMergeQueue> page = api().listMergeQueues("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            MergeQueuesCatalogFixtures.paginatedMergeQueues().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/merge-queues");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listMergeQueues_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedMergeQueues.class, "paginated-merge-queues.json")));

        final BitbucketPage<BitbucketMergeQueue> page =
                api().listMergeQueues("workspace", "repo_slug", MergeQueuesCatalogFixtures.listMergeQueuesFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            MergeQueuesCatalogFixtures.paginatedMergeQueues().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/merge-queues");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("target_branch", "target_branch");
        });
    }

    @Test
    void listMergeQueues_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedMergeQueues.class, "paginated-merge-queues.json")));

        final BitbucketPage<BitbucketMergeQueue> page =
                api().listMergeQueues("workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            MergeQueuesCatalogFixtures.paginatedMergeQueues().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/merge-queues");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listMergeQueues_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedMergeQueues.class, "paginated-merge-queues.json")));

        final BitbucketPage<BitbucketMergeQueue> page = api().listMergeQueues(
                        "workspace",
                        "repo_slug",
                        MergeQueuesCatalogFixtures.listMergeQueuesFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            MergeQueuesCatalogFixtures.paginatedMergeQueues().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/merge-queues");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("target_branch", "target_branch");
        });
    }

    @Test
    void listMergeQueues_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketMergeQueuesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listMergeQueues("workspace", "repo_slug", (BitbucketListMergeQueuesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listMergeQueues_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketMergeQueuesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listMergeQueues("workspace", "repo_slug", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listMergeQueues_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketMergeQueuesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listMergeQueues(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMergeQueue_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketMergeQueue.class, "merge-queue.json")));

        final Optional<BitbucketMergeQueue> result = api().getMergeQueue("workspace", "repo_slug", "merge_queue_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.mergeQueue());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getMergeQueue_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketMergeQueue> result = api().getMergeQueue("workspace", "repo_slug", "merge_queue_uuid");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMergeQueue_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketMergeQueuesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getMergeQueue(value, "repo_slug", "merge_queue_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listMergeQueuePullRequests_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedMergeQueuePullRequests.class,
                                "paginated-merge-queue-pull-requests.json")));

        final BitbucketPage<BitbucketMergeQueuePullRequest> page =
                api().listMergeQueuePullRequests("workspace", "repo_slug", "merge_queue_uuid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(MergeQueuesCatalogFixtures.paginatedMergeQueuePullRequests()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listMergeQueuePullRequests_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedMergeQueuePullRequests.class,
                                "paginated-merge-queue-pull-requests.json")));

        final BitbucketPage<BitbucketMergeQueuePullRequest> page = api().listMergeQueuePullRequests(
                        "workspace",
                        "repo_slug",
                        "merge_queue_uuid",
                        MergeQueuesCatalogFixtures.listMergeQueuePullRequestsFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(MergeQueuesCatalogFixtures.paginatedMergeQueuePullRequests()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("page", "1");
        });
    }

    @Test
    void listMergeQueuePullRequests_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedMergeQueuePullRequests.class,
                                "paginated-merge-queue-pull-requests.json")));

        final BitbucketPage<BitbucketMergeQueuePullRequest> page = api().listMergeQueuePullRequests(
                        "workspace", "repo_slug", "merge_queue_uuid", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(MergeQueuesCatalogFixtures.paginatedMergeQueuePullRequests()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listMergeQueuePullRequests_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedMergeQueuePullRequests.class,
                                "paginated-merge-queue-pull-requests.json")));

        final BitbucketPage<BitbucketMergeQueuePullRequest> page = api().listMergeQueuePullRequests(
                        "workspace",
                        "repo_slug",
                        "merge_queue_uuid",
                        MergeQueuesCatalogFixtures.listMergeQueuePullRequestsFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(MergeQueuesCatalogFixtures.paginatedMergeQueuePullRequests()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("page", "1");
        });
    }

    @Test
    void listMergeQueuePullRequests_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketMergeQueuesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listMergeQueuePullRequests(
                "workspace", "repo_slug", "merge_queue_uuid", (BitbucketListMergeQueuePullRequestsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listMergeQueuePullRequests_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketMergeQueuesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listMergeQueuePullRequests(
                "workspace", "repo_slug", "merge_queue_uuid", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listMergeQueuePullRequests_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketMergeQueuesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listMergeQueuePullRequests(value, "repo_slug", "merge_queue_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMergeQueuePullRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketMergeQueuePullRequest.class, "merge-queue-pull-request.json")));

        final Optional<BitbucketMergeQueuePullRequest> result =
                api().getMergeQueuePullRequest("workspace", "repo_slug", "merge_queue_uuid", 3_000_000_000L);
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.mergeQueuePullRequest());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "GET /2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue/3000000000");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getMergeQueuePullRequest_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketMergeQueuePullRequest> result =
                api().getMergeQueuePullRequest("workspace", "repo_slug", "merge_queue_uuid", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMergeQueuePullRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketMergeQueuesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getMergeQueuePullRequest(value, "repo_slug", "merge_queue_uuid", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removePullRequestFromMergeQueue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removePullRequestFromMergeQueue("workspace", "repo_slug", "merge_queue_uuid", 3_000_000_000L);

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /2.0/repositories/workspace/repo_slug/merge-queues/merge_queue_uuid/queue/3000000000");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removePullRequestFromMergeQueue_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().removePullRequestFromMergeQueue("workspace", "repo_slug", "merge_queue_uuid", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removePullRequestFromMergeQueue_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketMergeQueuesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.removePullRequestFromMergeQueue(value, "repo_slug", "merge_queue_uuid", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }
}
