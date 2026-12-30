package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketRepositoryLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketRepositoryLinksHtmlBuilder() {}

    public static BitbucketRepositoryLinksHtmlBuilder builder() {
        return new BitbucketRepositoryLinksHtmlBuilder();
    }

    public static BitbucketRepositoryLinksHtmlBuilder builder(final BitbucketRepositoryLinksHtml from) {
        return new BitbucketRepositoryLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketRepositoryLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketRepositoryLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketRepositoryLinksHtml build() {
        return new BitbucketRepositoryLinksHtml(href, name);
    }
}
