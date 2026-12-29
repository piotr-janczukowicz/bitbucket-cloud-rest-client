package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSnippetCommentLinksBuilder {

    private BitbucketSnippetCommentLinksSelf self;
    private BitbucketSnippetCommentLinksHtml html;

    private BitbucketSnippetCommentLinksBuilder() {}

    public static BitbucketSnippetCommentLinksBuilder builder() {
        return new BitbucketSnippetCommentLinksBuilder();
    }

    public static BitbucketSnippetCommentLinksBuilder builder(final BitbucketSnippetCommentLinks from) {
        return new BitbucketSnippetCommentLinksBuilder()
                .self(from.self())
                .html(from.html());
    }

    public BitbucketSnippetCommentLinksBuilder self(final BitbucketSnippetCommentLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketSnippetCommentLinksBuilder html(final BitbucketSnippetCommentLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketSnippetCommentLinks build() {
        return new BitbucketSnippetCommentLinks(self, html);
    }
}
