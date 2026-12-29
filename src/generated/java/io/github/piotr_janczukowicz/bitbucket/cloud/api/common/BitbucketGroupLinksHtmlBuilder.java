package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketGroupLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketGroupLinksHtmlBuilder() {}

    public static BitbucketGroupLinksHtmlBuilder builder() {
        return new BitbucketGroupLinksHtmlBuilder();
    }

    public static BitbucketGroupLinksHtmlBuilder builder(final BitbucketGroupLinksHtml from) {
        return new BitbucketGroupLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketGroupLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketGroupLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketGroupLinksHtml build() {
        return new BitbucketGroupLinksHtml(href, name);
    }
}
