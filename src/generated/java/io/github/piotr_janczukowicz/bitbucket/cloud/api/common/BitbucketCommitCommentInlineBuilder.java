package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCommitCommentInlineBuilder {

    private Integer from;
    private Integer to;
    private Integer startFrom;
    private Integer startTo;
    private String path;

    private BitbucketCommitCommentInlineBuilder() {}

    public static BitbucketCommitCommentInlineBuilder builder() {
        return new BitbucketCommitCommentInlineBuilder();
    }

    public static BitbucketCommitCommentInlineBuilder builder(final BitbucketCommitCommentInline source) {
        return new BitbucketCommitCommentInlineBuilder()
                .from(source.from())
                .to(source.to())
                .startFrom(source.startFrom())
                .startTo(source.startTo())
                .path(source.path());
    }

    public BitbucketCommitCommentInlineBuilder from(final Integer from) {
        this.from = from;
        return this;
    }

    public BitbucketCommitCommentInlineBuilder to(final Integer to) {
        this.to = to;
        return this;
    }

    public BitbucketCommitCommentInlineBuilder startFrom(final Integer startFrom) {
        this.startFrom = startFrom;
        return this;
    }

    public BitbucketCommitCommentInlineBuilder startTo(final Integer startTo) {
        this.startTo = startTo;
        return this;
    }

    public BitbucketCommitCommentInlineBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public BitbucketCommitCommentInline build() {
        return new BitbucketCommitCommentInline(from, to, startFrom, startTo, path);
    }
}
