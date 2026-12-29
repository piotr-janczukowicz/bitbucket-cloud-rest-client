package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSnippetCommitLinksBuilder {

    private BitbucketSnippetCommitLinksSelf self;
    private BitbucketSnippetCommitLinksHtml html;
    private BitbucketSnippetCommitLinksDiff diff;

    private BitbucketSnippetCommitLinksBuilder() {}

    public static BitbucketSnippetCommitLinksBuilder builder() {
        return new BitbucketSnippetCommitLinksBuilder();
    }

    public static BitbucketSnippetCommitLinksBuilder builder(final BitbucketSnippetCommitLinks from) {
        return new BitbucketSnippetCommitLinksBuilder()
                .self(from.self())
                .html(from.html())
                .diff(from.diff());
    }

    public BitbucketSnippetCommitLinksBuilder self(final BitbucketSnippetCommitLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketSnippetCommitLinksBuilder html(final BitbucketSnippetCommitLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketSnippetCommitLinksBuilder diff(final BitbucketSnippetCommitLinksDiff diff) {
        this.diff = diff;
        return this;
    }

    public BitbucketSnippetCommitLinks build() {
        return new BitbucketSnippetCommitLinks(self, html, diff);
    }
}
