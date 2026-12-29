package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketRepositoryGroupPermissionLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketRepositoryGroupPermissionLinksSelfBuilder() {}

    public static BitbucketRepositoryGroupPermissionLinksSelfBuilder builder() {
        return new BitbucketRepositoryGroupPermissionLinksSelfBuilder();
    }

    public static BitbucketRepositoryGroupPermissionLinksSelfBuilder builder(final BitbucketRepositoryGroupPermissionLinksSelf from) {
        return new BitbucketRepositoryGroupPermissionLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketRepositoryGroupPermissionLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketRepositoryGroupPermissionLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketRepositoryGroupPermissionLinksSelf build() {
        return new BitbucketRepositoryGroupPermissionLinksSelf(href, name);
    }
}
