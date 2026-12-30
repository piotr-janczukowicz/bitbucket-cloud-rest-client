package io.github.piotr_janczukowicz.bitbucket.cloud.api.mergequeues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListMergeQueuesFilterBuilder {

    private String targetBranch;
    private Integer page;

    private BitbucketListMergeQueuesFilterBuilder() {}

    public static BitbucketListMergeQueuesFilterBuilder builder() {
        return new BitbucketListMergeQueuesFilterBuilder();
    }

    public static BitbucketListMergeQueuesFilterBuilder builder(final BitbucketListMergeQueuesFilter from) {
        return new BitbucketListMergeQueuesFilterBuilder()
                .targetBranch(from.targetBranch())
                .page(from.page());
    }

    public BitbucketListMergeQueuesFilterBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public BitbucketListMergeQueuesFilterBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketListMergeQueuesFilter build() {
        return new BitbucketListMergeQueuesFilter(targetBranch, page);
    }
}
