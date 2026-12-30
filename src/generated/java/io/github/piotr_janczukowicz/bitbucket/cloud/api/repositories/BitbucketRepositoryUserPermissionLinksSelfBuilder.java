package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketRepositoryUserPermissionLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketRepositoryUserPermissionLinksSelfBuilder() {}

    public static BitbucketRepositoryUserPermissionLinksSelfBuilder builder() {
        return new BitbucketRepositoryUserPermissionLinksSelfBuilder();
    }

    public static BitbucketRepositoryUserPermissionLinksSelfBuilder builder(final BitbucketRepositoryUserPermissionLinksSelf from) {
        return new BitbucketRepositoryUserPermissionLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketRepositoryUserPermissionLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketRepositoryUserPermissionLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketRepositoryUserPermissionLinksSelf build() {
        return new BitbucketRepositoryUserPermissionLinksSelf(href, name);
    }
}
