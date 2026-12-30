package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListRepositoryPermissionsForWorkspaceFilterBuilder {

    private String q;
    private String sort;

    private BitbucketListRepositoryPermissionsForWorkspaceFilterBuilder() {}

    public static BitbucketListRepositoryPermissionsForWorkspaceFilterBuilder builder() {
        return new BitbucketListRepositoryPermissionsForWorkspaceFilterBuilder();
    }

    public static BitbucketListRepositoryPermissionsForWorkspaceFilterBuilder builder(final BitbucketListRepositoryPermissionsForWorkspaceFilter from) {
        return new BitbucketListRepositoryPermissionsForWorkspaceFilterBuilder()
                .q(from.q())
                .sort(from.sort());
    }

    public BitbucketListRepositoryPermissionsForWorkspaceFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public BitbucketListRepositoryPermissionsForWorkspaceFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public BitbucketListRepositoryPermissionsForWorkspaceFilter build() {
        return new BitbucketListRepositoryPermissionsForWorkspaceFilter(q, sort);
    }
}
