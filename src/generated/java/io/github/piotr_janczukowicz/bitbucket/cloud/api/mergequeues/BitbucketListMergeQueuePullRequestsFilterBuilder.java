package io.github.piotr_janczukowicz.bitbucket.cloud.api.mergequeues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListMergeQueuePullRequestsFilterBuilder {

    private Integer page;

    private BitbucketListMergeQueuePullRequestsFilterBuilder() {}

    public static BitbucketListMergeQueuePullRequestsFilterBuilder builder() {
        return new BitbucketListMergeQueuePullRequestsFilterBuilder();
    }

    public static BitbucketListMergeQueuePullRequestsFilterBuilder builder(final BitbucketListMergeQueuePullRequestsFilter from) {
        return new BitbucketListMergeQueuePullRequestsFilterBuilder()
                .page(from.page());
    }

    public BitbucketListMergeQueuePullRequestsFilterBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketListMergeQueuePullRequestsFilter build() {
        return new BitbucketListMergeQueuePullRequestsFilter(page);
    }
}
