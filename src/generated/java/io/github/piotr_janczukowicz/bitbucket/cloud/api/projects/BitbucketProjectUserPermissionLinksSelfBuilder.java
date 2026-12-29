package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketProjectUserPermissionLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketProjectUserPermissionLinksSelfBuilder() {}

    public static BitbucketProjectUserPermissionLinksSelfBuilder builder() {
        return new BitbucketProjectUserPermissionLinksSelfBuilder();
    }

    public static BitbucketProjectUserPermissionLinksSelfBuilder builder(final BitbucketProjectUserPermissionLinksSelf from) {
        return new BitbucketProjectUserPermissionLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketProjectUserPermissionLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketProjectUserPermissionLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketProjectUserPermissionLinksSelf build() {
        return new BitbucketProjectUserPermissionLinksSelf(href, name);
    }
}
