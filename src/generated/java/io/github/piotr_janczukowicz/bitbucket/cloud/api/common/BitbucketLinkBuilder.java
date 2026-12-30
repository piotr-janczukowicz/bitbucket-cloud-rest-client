package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketLinkBuilder {

    private String href;
    private String name;

    private BitbucketLinkBuilder() {}

    public static BitbucketLinkBuilder builder() {
        return new BitbucketLinkBuilder();
    }

    public static BitbucketLinkBuilder builder(final BitbucketLink from) {
        return new BitbucketLinkBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketLinkBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketLinkBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketLink build() {
        return new BitbucketLink(href, name);
    }
}
