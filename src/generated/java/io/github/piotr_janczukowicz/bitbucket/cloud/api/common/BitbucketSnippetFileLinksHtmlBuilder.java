package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSnippetFileLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketSnippetFileLinksHtmlBuilder() {}

    public static BitbucketSnippetFileLinksHtmlBuilder builder() {
        return new BitbucketSnippetFileLinksHtmlBuilder();
    }

    public static BitbucketSnippetFileLinksHtmlBuilder builder(final BitbucketSnippetFileLinksHtml from) {
        return new BitbucketSnippetFileLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketSnippetFileLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketSnippetFileLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketSnippetFileLinksHtml build() {
        return new BitbucketSnippetFileLinksHtml(href, name);
    }
}
