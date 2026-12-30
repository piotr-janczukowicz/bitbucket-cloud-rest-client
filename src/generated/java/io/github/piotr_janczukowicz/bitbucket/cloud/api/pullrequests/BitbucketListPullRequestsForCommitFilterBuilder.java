package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListPullRequestsForCommitFilterBuilder {

    private Integer page;

    private BitbucketListPullRequestsForCommitFilterBuilder() {}

    public static BitbucketListPullRequestsForCommitFilterBuilder builder() {
        return new BitbucketListPullRequestsForCommitFilterBuilder();
    }

    public static BitbucketListPullRequestsForCommitFilterBuilder builder(final BitbucketListPullRequestsForCommitFilter from) {
        return new BitbucketListPullRequestsForCommitFilterBuilder()
                .page(from.page());
    }

    public BitbucketListPullRequestsForCommitFilterBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketListPullRequestsForCommitFilter build() {
        return new BitbucketListPullRequestsForCommitFilter(page);
    }
}
