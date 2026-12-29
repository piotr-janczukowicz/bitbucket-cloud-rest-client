package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListAllRepositoryPermissionsForWorkspaceFilterBuilder {

    private String q;
    private String sort;

    private BitbucketListAllRepositoryPermissionsForWorkspaceFilterBuilder() {}

    public static BitbucketListAllRepositoryPermissionsForWorkspaceFilterBuilder builder() {
        return new BitbucketListAllRepositoryPermissionsForWorkspaceFilterBuilder();
    }

    public static BitbucketListAllRepositoryPermissionsForWorkspaceFilterBuilder builder(final BitbucketListAllRepositoryPermissionsForWorkspaceFilter from) {
        return new BitbucketListAllRepositoryPermissionsForWorkspaceFilterBuilder()
                .q(from.q())
                .sort(from.sort());
    }

    public BitbucketListAllRepositoryPermissionsForWorkspaceFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public BitbucketListAllRepositoryPermissionsForWorkspaceFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public BitbucketListAllRepositoryPermissionsForWorkspaceFilter build() {
        return new BitbucketListAllRepositoryPermissionsForWorkspaceFilter(q, sort);
    }
}
