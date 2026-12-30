package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketTagLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketTagLinksSelfBuilder() {}

    public static BitbucketTagLinksSelfBuilder builder() {
        return new BitbucketTagLinksSelfBuilder();
    }

    public static BitbucketTagLinksSelfBuilder builder(final BitbucketTagLinksSelf from) {
        return new BitbucketTagLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketTagLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketTagLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketTagLinksSelf build() {
        return new BitbucketTagLinksSelf(href, name);
    }
}
