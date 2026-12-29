package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketRepositoryGroupPermissionLinksBuilder {

    private BitbucketRepositoryGroupPermissionLinksSelf self;

    private BitbucketRepositoryGroupPermissionLinksBuilder() {}

    public static BitbucketRepositoryGroupPermissionLinksBuilder builder() {
        return new BitbucketRepositoryGroupPermissionLinksBuilder();
    }

    public static BitbucketRepositoryGroupPermissionLinksBuilder builder(final BitbucketRepositoryGroupPermissionLinks from) {
        return new BitbucketRepositoryGroupPermissionLinksBuilder()
                .self(from.self());
    }

    public BitbucketRepositoryGroupPermissionLinksBuilder self(final BitbucketRepositoryGroupPermissionLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketRepositoryGroupPermissionLinks build() {
        return new BitbucketRepositoryGroupPermissionLinks(self);
    }
}
