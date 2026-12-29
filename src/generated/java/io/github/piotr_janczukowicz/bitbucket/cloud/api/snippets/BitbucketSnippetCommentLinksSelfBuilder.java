package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSnippetCommentLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketSnippetCommentLinksSelfBuilder() {}

    public static BitbucketSnippetCommentLinksSelfBuilder builder() {
        return new BitbucketSnippetCommentLinksSelfBuilder();
    }

    public static BitbucketSnippetCommentLinksSelfBuilder builder(final BitbucketSnippetCommentLinksSelf from) {
        return new BitbucketSnippetCommentLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketSnippetCommentLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketSnippetCommentLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketSnippetCommentLinksSelf build() {
        return new BitbucketSnippetCommentLinksSelf(href, name);
    }
}
