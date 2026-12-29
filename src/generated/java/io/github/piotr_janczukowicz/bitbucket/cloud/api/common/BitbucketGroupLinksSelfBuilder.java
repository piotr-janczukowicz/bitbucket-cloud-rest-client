package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketGroupLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketGroupLinksSelfBuilder() {}

    public static BitbucketGroupLinksSelfBuilder builder() {
        return new BitbucketGroupLinksSelfBuilder();
    }

    public static BitbucketGroupLinksSelfBuilder builder(final BitbucketGroupLinksSelf from) {
        return new BitbucketGroupLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketGroupLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketGroupLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketGroupLinksSelf build() {
        return new BitbucketGroupLinksSelf(href, name);
    }
}
