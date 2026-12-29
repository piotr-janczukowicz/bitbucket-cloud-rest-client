package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketDeleteRepositoryFilterBuilder {

    private String redirectTo;

    private BitbucketDeleteRepositoryFilterBuilder() {}

    public static BitbucketDeleteRepositoryFilterBuilder builder() {
        return new BitbucketDeleteRepositoryFilterBuilder();
    }

    public static BitbucketDeleteRepositoryFilterBuilder builder(final BitbucketDeleteRepositoryFilter from) {
        return new BitbucketDeleteRepositoryFilterBuilder()
                .redirectTo(from.redirectTo());
    }

    public BitbucketDeleteRepositoryFilterBuilder redirectTo(final String redirectTo) {
        this.redirectTo = redirectTo;
        return this;
    }

    public BitbucketDeleteRepositoryFilter build() {
        return new BitbucketDeleteRepositoryFilter(redirectTo);
    }
}
