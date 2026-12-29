package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSnippetCommentLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketSnippetCommentLinksHtmlBuilder() {}

    public static BitbucketSnippetCommentLinksHtmlBuilder builder() {
        return new BitbucketSnippetCommentLinksHtmlBuilder();
    }

    public static BitbucketSnippetCommentLinksHtmlBuilder builder(final BitbucketSnippetCommentLinksHtml from) {
        return new BitbucketSnippetCommentLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketSnippetCommentLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketSnippetCommentLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketSnippetCommentLinksHtml build() {
        return new BitbucketSnippetCommentLinksHtml(href, name);
    }
}
