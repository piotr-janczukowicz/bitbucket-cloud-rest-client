package io.github.piotr_janczukowicz.bitbucket.cloud.api.mergequeues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketListSpec;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketResourceApi;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketApiException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketMergeQueue;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketMergeQueuePullRequest;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class BitbucketMergeQueuesApi extends BitbucketResourceApi {
    private static final String PARAM_MERGEQUEUEUUID = "mergeQueueUuid";
    private static final String PARAM_REPOSLUG = "repoSlug";
    private static final String PARAM_WORKSPACE = "workspace";
    private static final PathTemplate LIST_MERGE_QUEUES =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/merge-queues");
    private static final PathTemplate GET_MERGE_QUEUE =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/merge-queues/{merge_queue_uuid}");
    private static final PathTemplate LIST_MERGE_QUEUE_PULL_REQUESTS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/merge-queues/{merge_queue_uuid}/queue");
    private static final PathTemplate GET_MERGE_QUEUE_PULL_REQUEST = PathTemplate.of(
            "/repositories/{workspace}/{repo_slug}/merge-queues/{merge_queue_uuid}/queue/{pullrequest_id}");
    private static final BitbucketListSpec<BitbucketMergeQueue> PAGINATED_MERGE_QUEUES_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedMergeQueues.class),
                    BitbucketPaginatedMergeQueues::values,
                    BitbucketPaginatedMergeQueues::next,
                    BitbucketPaginatedMergeQueues::size);
    private static final BitbucketListSpec<BitbucketMergeQueuePullRequest>
            PAGINATED_MERGE_QUEUE_PULL_REQUESTS_PAGE_SPEC = BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedMergeQueuePullRequests.class),
                    BitbucketPaginatedMergeQueuePullRequests::values,
                    BitbucketPaginatedMergeQueuePullRequests::next,
                    BitbucketPaginatedMergeQueuePullRequests::size);

    public BitbucketMergeQueuesApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * List merge queues ({@code GET /repositories/{workspace}/{repo_slug}/merge-queues}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketMergeQueue> listMergeQueues(final String workspace, final String repoSlug)
            throws IOException {
        return listMergeQueues(
                workspace, repoSlug, BitbucketListMergeQueuesFilter.empty(), BitbucketPageRequest.byPage());
    }

    /**
     * List merge queues ({@code GET /repositories/{workspace}/{repo_slug}/merge-queues}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketMergeQueue> listMergeQueues(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        return listMergeQueues(workspace, repoSlug, BitbucketListMergeQueuesFilter.empty(), request);
    }

    /**
     * List merge queues ({@code GET /repositories/{workspace}/{repo_slug}/merge-queues}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketMergeQueue> listMergeQueues(
            final String workspace, final String repoSlug, final BitbucketListMergeQueuesFilter filter)
            throws IOException {
        return listMergeQueues(workspace, repoSlug, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List merge queues ({@code GET /repositories/{workspace}/{repo_slug}/merge-queues}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketMergeQueue> listMergeQueues(
            final String workspace,
            final String repoSlug,
            final BitbucketListMergeQueuesFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(
                LIST_MERGE_QUEUES,
                filter.toQueryParameters(),
                request,
                PAGINATED_MERGE_QUEUES_PAGE_SPEC,
                workspace,
                repoSlug);
    }

    /**
     * Get merge queue ({@code GET /repositories/{workspace}/{repo_slug}/merge-queues/{merge_queue_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param mergeQueueUuid the merge queue uuid
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code mergeQueueUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketMergeQueue> getMergeQueue(
            final String workspace, final String repoSlug, final String mergeQueueUuid) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(mergeQueueUuid, PARAM_MERGEQUEUEUUID);
        return caller.find(get(GET_MERGE_QUEUE, workspace, repoSlug, mergeQueueUuid), BitbucketMergeQueue.class);
    }

    /**
     * List merge queue pull requests ({@code GET
     * /repositories/{workspace}/{repo_slug}/merge-queues/{merge_queue_uuid}/queue}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param mergeQueueUuid the merge queue uuid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code mergeQueueUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketMergeQueuePullRequest> listMergeQueuePullRequests(
            final String workspace, final String repoSlug, final String mergeQueueUuid) throws IOException {
        return listMergeQueuePullRequests(
                workspace,
                repoSlug,
                mergeQueueUuid,
                BitbucketListMergeQueuePullRequestsFilter.empty(),
                BitbucketPageRequest.byPage());
    }

    /**
     * List merge queue pull requests ({@code GET
     * /repositories/{workspace}/{repo_slug}/merge-queues/{merge_queue_uuid}/queue}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param mergeQueueUuid the merge queue uuid
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code mergeQueueUuid} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketMergeQueuePullRequest> listMergeQueuePullRequests(
            final String workspace,
            final String repoSlug,
            final String mergeQueueUuid,
            final BitbucketPageRequest request)
            throws IOException {
        return listMergeQueuePullRequests(
                workspace, repoSlug, mergeQueueUuid, BitbucketListMergeQueuePullRequestsFilter.empty(), request);
    }

    /**
     * List merge queue pull requests ({@code GET
     * /repositories/{workspace}/{repo_slug}/merge-queues/{merge_queue_uuid}/queue}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param mergeQueueUuid the merge queue uuid
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code mergeQueueUuid} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketMergeQueuePullRequest> listMergeQueuePullRequests(
            final String workspace,
            final String repoSlug,
            final String mergeQueueUuid,
            final BitbucketListMergeQueuePullRequestsFilter filter)
            throws IOException {
        return listMergeQueuePullRequests(workspace, repoSlug, mergeQueueUuid, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List merge queue pull requests ({@code GET
     * /repositories/{workspace}/{repo_slug}/merge-queues/{merge_queue_uuid}/queue}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param mergeQueueUuid the merge queue uuid
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code mergeQueueUuid} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketMergeQueuePullRequest> listMergeQueuePullRequests(
            final String workspace,
            final String repoSlug,
            final String mergeQueueUuid,
            final BitbucketListMergeQueuePullRequestsFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(mergeQueueUuid, PARAM_MERGEQUEUEUUID);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(
                LIST_MERGE_QUEUE_PULL_REQUESTS,
                filter.toQueryParameters(),
                request,
                PAGINATED_MERGE_QUEUE_PULL_REQUESTS_PAGE_SPEC,
                workspace,
                repoSlug,
                mergeQueueUuid);
    }

    /**
     * Get merge queue pull request ({@code GET
     * /repositories/{workspace}/{repo_slug}/merge-queues/{merge_queue_uuid}/queue/{pullrequest_id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param mergeQueueUuid the merge queue uuid
     * @param pullrequestId the pullrequest id
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code mergeQueueUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketMergeQueuePullRequest> getMergeQueuePullRequest(
            final String workspace, final String repoSlug, final String mergeQueueUuid, final long pullrequestId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(mergeQueueUuid, PARAM_MERGEQUEUEUUID);
        return caller.find(
                get(GET_MERGE_QUEUE_PULL_REQUEST, workspace, repoSlug, mergeQueueUuid, pullrequestId),
                BitbucketMergeQueuePullRequest.class);
    }

    /**
     * Remove pull request from merge queue ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/merge-queues/{merge_queue_uuid}/queue/{pullrequest_id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param mergeQueueUuid the merge queue uuid
     * @param pullrequestId the pullrequest id
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code mergeQueueUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void removePullRequestFromMergeQueue(
            final String workspace, final String repoSlug, final String mergeQueueUuid, final long pullrequestId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(mergeQueueUuid, PARAM_MERGEQUEUEUUID);
        caller.send(delete(GET_MERGE_QUEUE_PULL_REQUEST, workspace, repoSlug, mergeQueueUuid, pullrequestId));
    }
}
