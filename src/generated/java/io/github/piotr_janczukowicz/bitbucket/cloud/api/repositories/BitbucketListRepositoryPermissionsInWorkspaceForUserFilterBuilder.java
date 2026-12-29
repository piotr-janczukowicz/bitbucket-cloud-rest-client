package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListRepositoryPermissionsInWorkspaceForUserFilterBuilder {

    private String q;
    private String sort;

    private BitbucketListRepositoryPermissionsInWorkspaceForUserFilterBuilder() {}

    public static BitbucketListRepositoryPermissionsInWorkspaceForUserFilterBuilder builder() {
        return new BitbucketListRepositoryPermissionsInWorkspaceForUserFilterBuilder();
    }

    public static BitbucketListRepositoryPermissionsInWorkspaceForUserFilterBuilder builder(final BitbucketListRepositoryPermissionsInWorkspaceForUserFilter from) {
        return new BitbucketListRepositoryPermissionsInWorkspaceForUserFilterBuilder()
                .q(from.q())
                .sort(from.sort());
    }

    public BitbucketListRepositoryPermissionsInWorkspaceForUserFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public BitbucketListRepositoryPermissionsInWorkspaceForUserFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public BitbucketListRepositoryPermissionsInWorkspaceForUserFilter build() {
        return new BitbucketListRepositoryPermissionsInWorkspaceForUserFilter(q, sort);
    }
}
