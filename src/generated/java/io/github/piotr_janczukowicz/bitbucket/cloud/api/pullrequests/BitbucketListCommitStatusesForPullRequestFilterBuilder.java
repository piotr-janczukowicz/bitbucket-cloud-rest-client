package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListCommitStatusesForPullRequestFilterBuilder {

    private String q;
    private String sort;

    private BitbucketListCommitStatusesForPullRequestFilterBuilder() {}

    public static BitbucketListCommitStatusesForPullRequestFilterBuilder builder() {
        return new BitbucketListCommitStatusesForPullRequestFilterBuilder();
    }

    public static BitbucketListCommitStatusesForPullRequestFilterBuilder builder(final BitbucketListCommitStatusesForPullRequestFilter from) {
        return new BitbucketListCommitStatusesForPullRequestFilterBuilder()
                .q(from.q())
                .sort(from.sort());
    }

    public BitbucketListCommitStatusesForPullRequestFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public BitbucketListCommitStatusesForPullRequestFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public BitbucketListCommitStatusesForPullRequestFilter build() {
        return new BitbucketListCommitStatusesForPullRequestFilter(q, sort);
    }
}
