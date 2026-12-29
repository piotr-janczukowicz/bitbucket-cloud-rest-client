package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPullRequestMergeabilityChecksBuilder {

    private Long size;
    private List<BitbucketPullRequestMergeabilityCheck> values;

    private BitbucketPullRequestMergeabilityChecksBuilder() {}

    public static BitbucketPullRequestMergeabilityChecksBuilder builder() {
        return new BitbucketPullRequestMergeabilityChecksBuilder();
    }

    public static BitbucketPullRequestMergeabilityChecksBuilder builder(final BitbucketPullRequestMergeabilityChecks from) {
        return new BitbucketPullRequestMergeabilityChecksBuilder()
                .size(from.size())
                .values(from.values());
    }

    public BitbucketPullRequestMergeabilityChecksBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public BitbucketPullRequestMergeabilityChecksBuilder values(final List<BitbucketPullRequestMergeabilityCheck> values) {
        this.values = values;
        return this;
    }

    public BitbucketPullRequestMergeabilityChecks build() {
        return new BitbucketPullRequestMergeabilityChecks(size, values);
    }
}
