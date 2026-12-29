package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketProjectGroupPermissionLinksBuilder {

    private BitbucketProjectGroupPermissionLinksSelf self;

    private BitbucketProjectGroupPermissionLinksBuilder() {}

    public static BitbucketProjectGroupPermissionLinksBuilder builder() {
        return new BitbucketProjectGroupPermissionLinksBuilder();
    }

    public static BitbucketProjectGroupPermissionLinksBuilder builder(final BitbucketProjectGroupPermissionLinks from) {
        return new BitbucketProjectGroupPermissionLinksBuilder()
                .self(from.self());
    }

    public BitbucketProjectGroupPermissionLinksBuilder self(final BitbucketProjectGroupPermissionLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketProjectGroupPermissionLinks build() {
        return new BitbucketProjectGroupPermissionLinks(self);
    }
}
