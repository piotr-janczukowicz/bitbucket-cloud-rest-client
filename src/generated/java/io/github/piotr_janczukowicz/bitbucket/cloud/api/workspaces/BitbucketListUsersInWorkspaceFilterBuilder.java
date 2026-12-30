package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListUsersInWorkspaceFilterBuilder {

    private String q;

    private BitbucketListUsersInWorkspaceFilterBuilder() {}

    public static BitbucketListUsersInWorkspaceFilterBuilder builder() {
        return new BitbucketListUsersInWorkspaceFilterBuilder();
    }

    public static BitbucketListUsersInWorkspaceFilterBuilder builder(final BitbucketListUsersInWorkspaceFilter from) {
        return new BitbucketListUsersInWorkspaceFilterBuilder().q(from.q());
    }

    public BitbucketListUsersInWorkspaceFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public BitbucketListUsersInWorkspaceFilter build() {
        return new BitbucketListUsersInWorkspaceFilter(q);
    }
}
