package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketProjectLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketProjectLinksHtmlBuilder() {}

    public static BitbucketProjectLinksHtmlBuilder builder() {
        return new BitbucketProjectLinksHtmlBuilder();
    }

    public static BitbucketProjectLinksHtmlBuilder builder(final BitbucketProjectLinksHtml from) {
        return new BitbucketProjectLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketProjectLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketProjectLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketProjectLinksHtml build() {
        return new BitbucketProjectLinksHtml(href, name);
    }
}
