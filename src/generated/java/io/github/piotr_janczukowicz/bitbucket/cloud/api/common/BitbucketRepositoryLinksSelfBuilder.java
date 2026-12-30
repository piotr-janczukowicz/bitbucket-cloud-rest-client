package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketRepositoryLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketRepositoryLinksSelfBuilder() {}

    public static BitbucketRepositoryLinksSelfBuilder builder() {
        return new BitbucketRepositoryLinksSelfBuilder();
    }

    public static BitbucketRepositoryLinksSelfBuilder builder(final BitbucketRepositoryLinksSelf from) {
        return new BitbucketRepositoryLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketRepositoryLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketRepositoryLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketRepositoryLinksSelf build() {
        return new BitbucketRepositoryLinksSelf(href, name);
    }
}
