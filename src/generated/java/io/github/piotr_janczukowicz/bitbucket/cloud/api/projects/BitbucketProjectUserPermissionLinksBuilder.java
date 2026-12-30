package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketProjectUserPermissionLinksBuilder {

    private BitbucketProjectUserPermissionLinksSelf self;

    private BitbucketProjectUserPermissionLinksBuilder() {}

    public static BitbucketProjectUserPermissionLinksBuilder builder() {
        return new BitbucketProjectUserPermissionLinksBuilder();
    }

    public static BitbucketProjectUserPermissionLinksBuilder builder(final BitbucketProjectUserPermissionLinks from) {
        return new BitbucketProjectUserPermissionLinksBuilder()
                .self(from.self());
    }

    public BitbucketProjectUserPermissionLinksBuilder self(final BitbucketProjectUserPermissionLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketProjectUserPermissionLinks build() {
        return new BitbucketProjectUserPermissionLinks(self);
    }
}
