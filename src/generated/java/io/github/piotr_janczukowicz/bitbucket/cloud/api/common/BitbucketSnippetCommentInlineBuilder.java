package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSnippetCommentInlineBuilder {

    private Integer from;
    private Integer to;
    private Integer startFrom;
    private Integer startTo;
    private String path;

    private BitbucketSnippetCommentInlineBuilder() {}

    public static BitbucketSnippetCommentInlineBuilder builder() {
        return new BitbucketSnippetCommentInlineBuilder();
    }

    public static BitbucketSnippetCommentInlineBuilder builder(final BitbucketSnippetCommentInline source) {
        return new BitbucketSnippetCommentInlineBuilder()
                .from(source.from())
                .to(source.to())
                .startFrom(source.startFrom())
                .startTo(source.startTo())
                .path(source.path());
    }

    public BitbucketSnippetCommentInlineBuilder from(final Integer from) {
        this.from = from;
        return this;
    }

    public BitbucketSnippetCommentInlineBuilder to(final Integer to) {
        this.to = to;
        return this;
    }

    public BitbucketSnippetCommentInlineBuilder startFrom(final Integer startFrom) {
        this.startFrom = startFrom;
        return this;
    }

    public BitbucketSnippetCommentInlineBuilder startTo(final Integer startTo) {
        this.startTo = startTo;
        return this;
    }

    public BitbucketSnippetCommentInlineBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public BitbucketSnippetCommentInline build() {
        return new BitbucketSnippetCommentInline(from, to, startFrom, startTo, path);
    }
}
