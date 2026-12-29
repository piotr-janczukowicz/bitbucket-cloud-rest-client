package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListPullRequestCommentsFilterBuilder {

    private String q;
    private String sort;

    private BitbucketListPullRequestCommentsFilterBuilder() {}

    public static BitbucketListPullRequestCommentsFilterBuilder builder() {
        return new BitbucketListPullRequestCommentsFilterBuilder();
    }

    public static BitbucketListPullRequestCommentsFilterBuilder builder(
            final BitbucketListPullRequestCommentsFilter from) {
        return new BitbucketListPullRequestCommentsFilterBuilder().q(from.q()).sort(from.sort());
    }

    public BitbucketListPullRequestCommentsFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public BitbucketListPullRequestCommentsFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public BitbucketListPullRequestCommentsFilter build() {
        return new BitbucketListPullRequestCommentsFilter(q, sort);
    }
}
