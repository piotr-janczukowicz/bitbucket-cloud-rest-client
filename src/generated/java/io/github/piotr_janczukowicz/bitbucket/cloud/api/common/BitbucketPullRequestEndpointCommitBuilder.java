package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestEndpointCommitBuilder {

    private String hash;

    private BitbucketPullRequestEndpointCommitBuilder() {}

    public static BitbucketPullRequestEndpointCommitBuilder builder() {
        return new BitbucketPullRequestEndpointCommitBuilder();
    }

    public static BitbucketPullRequestEndpointCommitBuilder builder(final BitbucketPullRequestEndpointCommit from) {
        return new BitbucketPullRequestEndpointCommitBuilder()
                .hash(from.hash());
    }

    public BitbucketPullRequestEndpointCommitBuilder hash(final String hash) {
        this.hash = hash;
        return this;
    }

    public BitbucketPullRequestEndpointCommit build() {
        return new BitbucketPullRequestEndpointCommit(hash);
    }
}
