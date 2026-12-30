package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListPullRequestTasksFilterBuilder {

    private String q;
    private String sort;

    private BitbucketListPullRequestTasksFilterBuilder() {}

    public static BitbucketListPullRequestTasksFilterBuilder builder() {
        return new BitbucketListPullRequestTasksFilterBuilder();
    }

    public static BitbucketListPullRequestTasksFilterBuilder builder(final BitbucketListPullRequestTasksFilter from) {
        return new BitbucketListPullRequestTasksFilterBuilder()
                .q(from.q())
                .sort(from.sort());
    }

    public BitbucketListPullRequestTasksFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public BitbucketListPullRequestTasksFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public BitbucketListPullRequestTasksFilter build() {
        return new BitbucketListPullRequestTasksFilter(q, sort);
    }
}
