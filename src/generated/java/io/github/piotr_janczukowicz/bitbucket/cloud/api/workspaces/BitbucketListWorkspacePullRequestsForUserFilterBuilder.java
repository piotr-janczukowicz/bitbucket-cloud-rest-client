package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketListWorkspacePullRequestsForUserFilterBuilder {

    private List<BitbucketListWorkspacePullRequestsForUserState> state;
    private String q;
    private String sort;

    private BitbucketListWorkspacePullRequestsForUserFilterBuilder() {}

    public static BitbucketListWorkspacePullRequestsForUserFilterBuilder builder() {
        return new BitbucketListWorkspacePullRequestsForUserFilterBuilder();
    }

    public static BitbucketListWorkspacePullRequestsForUserFilterBuilder builder(
            final BitbucketListWorkspacePullRequestsForUserFilter from) {
        return new BitbucketListWorkspacePullRequestsForUserFilterBuilder()
                .state(from.state())
                .q(from.q())
                .sort(from.sort());
    }

    public BitbucketListWorkspacePullRequestsForUserFilterBuilder state(
            final List<BitbucketListWorkspacePullRequestsForUserState> state) {
        this.state = state;
        return this;
    }

    public BitbucketListWorkspacePullRequestsForUserFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public BitbucketListWorkspacePullRequestsForUserFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public BitbucketListWorkspacePullRequestsForUserFilter build() {
        return new BitbucketListWorkspacePullRequestsForUserFilter(state, q, sort);
    }
}
