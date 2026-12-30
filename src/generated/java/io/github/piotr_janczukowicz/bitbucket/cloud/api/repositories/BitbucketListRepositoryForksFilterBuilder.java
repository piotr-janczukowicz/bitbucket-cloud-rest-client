package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListRepositoryForksFilterBuilder {

    private BitbucketListRepositoryForksRole role;
    private String q;
    private String sort;

    private BitbucketListRepositoryForksFilterBuilder() {}

    public static BitbucketListRepositoryForksFilterBuilder builder() {
        return new BitbucketListRepositoryForksFilterBuilder();
    }

    public static BitbucketListRepositoryForksFilterBuilder builder(final BitbucketListRepositoryForksFilter from) {
        return new BitbucketListRepositoryForksFilterBuilder()
                .role(from.role())
                .q(from.q())
                .sort(from.sort());
    }

    public BitbucketListRepositoryForksFilterBuilder role(final BitbucketListRepositoryForksRole role) {
        this.role = role;
        return this;
    }

    public BitbucketListRepositoryForksFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public BitbucketListRepositoryForksFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public BitbucketListRepositoryForksFilter build() {
        return new BitbucketListRepositoryForksFilter(role, q, sort);
    }
}
