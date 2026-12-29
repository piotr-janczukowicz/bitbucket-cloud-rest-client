package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketListRepositoryPullRequestsFilterBuilder {

    private List<BitbucketListRepositoryPullRequestsState> state;
    private String q;
    private String sort;

    private BitbucketListRepositoryPullRequestsFilterBuilder() {}

    public static BitbucketListRepositoryPullRequestsFilterBuilder builder() {
        return new BitbucketListRepositoryPullRequestsFilterBuilder();
    }

    public static BitbucketListRepositoryPullRequestsFilterBuilder builder(
            final BitbucketListRepositoryPullRequestsFilter from) {
        return new BitbucketListRepositoryPullRequestsFilterBuilder()
                .state(from.state())
                .q(from.q())
                .sort(from.sort());
    }

    public BitbucketListRepositoryPullRequestsFilterBuilder state(
            final List<BitbucketListRepositoryPullRequestsState> state) {
        this.state = state;
        return this;
    }

    public BitbucketListRepositoryPullRequestsFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public BitbucketListRepositoryPullRequestsFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public BitbucketListRepositoryPullRequestsFilter build() {
        return new BitbucketListRepositoryPullRequestsFilter(state, q, sort);
    }
}
