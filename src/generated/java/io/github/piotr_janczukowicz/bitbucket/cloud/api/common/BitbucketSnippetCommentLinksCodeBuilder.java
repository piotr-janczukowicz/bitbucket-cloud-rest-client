package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSnippetCommentLinksCodeBuilder {

    private String href;
    private String name;

    private BitbucketSnippetCommentLinksCodeBuilder() {}

    public static BitbucketSnippetCommentLinksCodeBuilder builder() {
        return new BitbucketSnippetCommentLinksCodeBuilder();
    }

    public static BitbucketSnippetCommentLinksCodeBuilder builder(final BitbucketSnippetCommentLinksCode from) {
        return new BitbucketSnippetCommentLinksCodeBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketSnippetCommentLinksCodeBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketSnippetCommentLinksCodeBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketSnippetCommentLinksCode build() {
        return new BitbucketSnippetCommentLinksCode(href, name);
    }
}
