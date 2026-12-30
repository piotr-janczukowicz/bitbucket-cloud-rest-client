package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListPullRequestMergeabilityChecksFilterBuilder {

    private String q;

    private BitbucketListPullRequestMergeabilityChecksFilterBuilder() {}

    public static BitbucketListPullRequestMergeabilityChecksFilterBuilder builder() {
        return new BitbucketListPullRequestMergeabilityChecksFilterBuilder();
    }

    public static BitbucketListPullRequestMergeabilityChecksFilterBuilder builder(final BitbucketListPullRequestMergeabilityChecksFilter from) {
        return new BitbucketListPullRequestMergeabilityChecksFilterBuilder()
                .q(from.q());
    }

    public BitbucketListPullRequestMergeabilityChecksFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public BitbucketListPullRequestMergeabilityChecksFilter build() {
        return new BitbucketListPullRequestMergeabilityChecksFilter(q);
    }
}
