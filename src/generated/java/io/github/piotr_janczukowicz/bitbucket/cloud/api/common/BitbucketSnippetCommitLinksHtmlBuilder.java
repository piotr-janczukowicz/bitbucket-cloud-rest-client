package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSnippetCommitLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketSnippetCommitLinksHtmlBuilder() {}

    public static BitbucketSnippetCommitLinksHtmlBuilder builder() {
        return new BitbucketSnippetCommitLinksHtmlBuilder();
    }

    public static BitbucketSnippetCommitLinksHtmlBuilder builder(final BitbucketSnippetCommitLinksHtml from) {
        return new BitbucketSnippetCommitLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketSnippetCommitLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketSnippetCommitLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketSnippetCommitLinksHtml build() {
        return new BitbucketSnippetCommitLinksHtml(href, name);
    }
}
