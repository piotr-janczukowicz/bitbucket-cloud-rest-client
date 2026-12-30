package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListRepositoriesInWorkspaceFilterBuilder {

    private BitbucketListRepositoriesInWorkspaceRole role;
    private String q;
    private String sort;

    private BitbucketListRepositoriesInWorkspaceFilterBuilder() {}

    public static BitbucketListRepositoriesInWorkspaceFilterBuilder builder() {
        return new BitbucketListRepositoriesInWorkspaceFilterBuilder();
    }

    public static BitbucketListRepositoriesInWorkspaceFilterBuilder builder(final BitbucketListRepositoriesInWorkspaceFilter from) {
        return new BitbucketListRepositoriesInWorkspaceFilterBuilder()
                .role(from.role())
                .q(from.q())
                .sort(from.sort());
    }

    public BitbucketListRepositoriesInWorkspaceFilterBuilder role(final BitbucketListRepositoriesInWorkspaceRole role) {
        this.role = role;
        return this;
    }

    public BitbucketListRepositoriesInWorkspaceFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public BitbucketListRepositoriesInWorkspaceFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public BitbucketListRepositoriesInWorkspaceFilter build() {
        return new BitbucketListRepositoriesInWorkspaceFilter(role, q, sort);
    }
}
