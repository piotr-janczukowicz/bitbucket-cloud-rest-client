package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestEndpointBuilder {

    private BitbucketRepository repository;
    private BitbucketPullRequestEndpointBranch branch;
    private BitbucketPullRequestEndpointCommit commit;

    private BitbucketPullRequestEndpointBuilder() {}

    public static BitbucketPullRequestEndpointBuilder builder() {
        return new BitbucketPullRequestEndpointBuilder();
    }

    public static BitbucketPullRequestEndpointBuilder builder(final BitbucketPullRequestEndpoint from) {
        return new BitbucketPullRequestEndpointBuilder()
                .repository(from.repository())
                .branch(from.branch())
                .commit(from.commit());
    }

    public BitbucketPullRequestEndpointBuilder repository(final BitbucketRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketPullRequestEndpointBuilder branch(final BitbucketPullRequestEndpointBranch branch) {
        this.branch = branch;
        return this;
    }

    public BitbucketPullRequestEndpointBuilder commit(final BitbucketPullRequestEndpointCommit commit) {
        this.commit = commit;
        return this;
    }

    public BitbucketPullRequestEndpoint build() {
        return new BitbucketPullRequestEndpoint(repository, branch, commit);
    }
}
