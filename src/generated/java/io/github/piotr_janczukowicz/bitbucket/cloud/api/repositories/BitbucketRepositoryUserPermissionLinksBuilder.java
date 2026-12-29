package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketRepositoryUserPermissionLinksBuilder {

    private BitbucketRepositoryUserPermissionLinksSelf self;

    private BitbucketRepositoryUserPermissionLinksBuilder() {}

    public static BitbucketRepositoryUserPermissionLinksBuilder builder() {
        return new BitbucketRepositoryUserPermissionLinksBuilder();
    }

    public static BitbucketRepositoryUserPermissionLinksBuilder builder(final BitbucketRepositoryUserPermissionLinks from) {
        return new BitbucketRepositoryUserPermissionLinksBuilder()
                .self(from.self());
    }

    public BitbucketRepositoryUserPermissionLinksBuilder self(final BitbucketRepositoryUserPermissionLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketRepositoryUserPermissionLinks build() {
        return new BitbucketRepositoryUserPermissionLinks(self);
    }
}
