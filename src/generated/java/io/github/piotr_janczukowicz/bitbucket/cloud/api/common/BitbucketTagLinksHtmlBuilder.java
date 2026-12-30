package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketTagLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketTagLinksHtmlBuilder() {}

    public static BitbucketTagLinksHtmlBuilder builder() {
        return new BitbucketTagLinksHtmlBuilder();
    }

    public static BitbucketTagLinksHtmlBuilder builder(final BitbucketTagLinksHtml from) {
        return new BitbucketTagLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketTagLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketTagLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketTagLinksHtml build() {
        return new BitbucketTagLinksHtml(href, name);
    }
}
