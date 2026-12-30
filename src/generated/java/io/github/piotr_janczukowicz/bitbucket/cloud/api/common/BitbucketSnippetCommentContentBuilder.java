package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSnippetCommentContentBuilder {

    private String raw;
    private BitbucketSnippetCommentContentMarkup markup;
    private String html;

    private BitbucketSnippetCommentContentBuilder() {}

    public static BitbucketSnippetCommentContentBuilder builder() {
        return new BitbucketSnippetCommentContentBuilder();
    }

    public static BitbucketSnippetCommentContentBuilder builder(final BitbucketSnippetCommentContent from) {
        return new BitbucketSnippetCommentContentBuilder()
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html());
    }

    public BitbucketSnippetCommentContentBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketSnippetCommentContentBuilder markup(final BitbucketSnippetCommentContentMarkup markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketSnippetCommentContentBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketSnippetCommentContent build() {
        return new BitbucketSnippetCommentContent(raw, markup, html);
    }
}
