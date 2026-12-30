package io.github.piotr_janczukowicz.bitbucket.cloud.api.mergequeues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketMergeQueuePullRequest;
import java.util.List;

@Generated
public final class BitbucketPaginatedMergeQueuePullRequestsBuilder {

    private Integer page;
    private Integer size;
    private Integer pagelen;
    private List<BitbucketMergeQueuePullRequest> values;
    private String next;

    private BitbucketPaginatedMergeQueuePullRequestsBuilder() {}

    public static BitbucketPaginatedMergeQueuePullRequestsBuilder builder() {
        return new BitbucketPaginatedMergeQueuePullRequestsBuilder();
    }

    public static BitbucketPaginatedMergeQueuePullRequestsBuilder builder(final BitbucketPaginatedMergeQueuePullRequests from) {
        return new BitbucketPaginatedMergeQueuePullRequestsBuilder()
                .page(from.page())
                .size(from.size())
                .pagelen(from.pagelen())
                .values(from.values())
                .next(from.next());
    }

    public BitbucketPaginatedMergeQueuePullRequestsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedMergeQueuePullRequestsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedMergeQueuePullRequestsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedMergeQueuePullRequestsBuilder values(final List<BitbucketMergeQueuePullRequest> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedMergeQueuePullRequestsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedMergeQueuePullRequests build() {
        return new BitbucketPaginatedMergeQueuePullRequests(page, size, pagelen, values, next);
    }
}
