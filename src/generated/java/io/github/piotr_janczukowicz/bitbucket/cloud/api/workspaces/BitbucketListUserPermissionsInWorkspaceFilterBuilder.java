package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListUserPermissionsInWorkspaceFilterBuilder {

    private String q;

    private BitbucketListUserPermissionsInWorkspaceFilterBuilder() {}

    public static BitbucketListUserPermissionsInWorkspaceFilterBuilder builder() {
        return new BitbucketListUserPermissionsInWorkspaceFilterBuilder();
    }

    public static BitbucketListUserPermissionsInWorkspaceFilterBuilder builder(final BitbucketListUserPermissionsInWorkspaceFilter from) {
        return new BitbucketListUserPermissionsInWorkspaceFilterBuilder()
                .q(from.q());
    }

    public BitbucketListUserPermissionsInWorkspaceFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public BitbucketListUserPermissionsInWorkspaceFilter build() {
        return new BitbucketListUserPermissionsInWorkspaceFilter(q);
    }
}
