package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSnippetFileLinksBuilder {

    private BitbucketSnippetFileLinksSelf self;
    private BitbucketSnippetFileLinksHtml html;

    private BitbucketSnippetFileLinksBuilder() {}

    public static BitbucketSnippetFileLinksBuilder builder() {
        return new BitbucketSnippetFileLinksBuilder();
    }

    public static BitbucketSnippetFileLinksBuilder builder(final BitbucketSnippetFileLinks from) {
        return new BitbucketSnippetFileLinksBuilder()
                .self(from.self())
                .html(from.html());
    }

    public BitbucketSnippetFileLinksBuilder self(final BitbucketSnippetFileLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketSnippetFileLinksBuilder html(final BitbucketSnippetFileLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketSnippetFileLinks build() {
        return new BitbucketSnippetFileLinks(self, html);
    }
}
