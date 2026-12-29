package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestMergeCommitBuilder {

    private String hash;

    private BitbucketPullRequestMergeCommitBuilder() {}

    public static BitbucketPullRequestMergeCommitBuilder builder() {
        return new BitbucketPullRequestMergeCommitBuilder();
    }

    public static BitbucketPullRequestMergeCommitBuilder builder(final BitbucketPullRequestMergeCommit from) {
        return new BitbucketPullRequestMergeCommitBuilder()
                .hash(from.hash());
    }

    public BitbucketPullRequestMergeCommitBuilder hash(final String hash) {
        this.hash = hash;
        return this;
    }

    public BitbucketPullRequestMergeCommit build() {
        return new BitbucketPullRequestMergeCommit(hash);
    }
}
