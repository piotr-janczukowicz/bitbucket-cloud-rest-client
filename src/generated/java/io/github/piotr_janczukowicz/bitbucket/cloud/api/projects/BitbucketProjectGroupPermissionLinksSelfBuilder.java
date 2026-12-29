package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketProjectGroupPermissionLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketProjectGroupPermissionLinksSelfBuilder() {}

    public static BitbucketProjectGroupPermissionLinksSelfBuilder builder() {
        return new BitbucketProjectGroupPermissionLinksSelfBuilder();
    }

    public static BitbucketProjectGroupPermissionLinksSelfBuilder builder(final BitbucketProjectGroupPermissionLinksSelf from) {
        return new BitbucketProjectGroupPermissionLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketProjectGroupPermissionLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketProjectGroupPermissionLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketProjectGroupPermissionLinksSelf build() {
        return new BitbucketProjectGroupPermissionLinksSelf(href, name);
    }
}
