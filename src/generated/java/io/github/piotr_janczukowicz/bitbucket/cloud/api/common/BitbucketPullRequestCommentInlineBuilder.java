package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestCommentInlineBuilder {

    private Integer from;
    private Integer to;
    private Integer startFrom;
    private Integer startTo;
    private String path;

    private BitbucketPullRequestCommentInlineBuilder() {}

    public static BitbucketPullRequestCommentInlineBuilder builder() {
        return new BitbucketPullRequestCommentInlineBuilder();
    }

    public static BitbucketPullRequestCommentInlineBuilder builder(final BitbucketPullRequestCommentInline source) {
        return new BitbucketPullRequestCommentInlineBuilder()
                .from(source.from())
                .to(source.to())
                .startFrom(source.startFrom())
                .startTo(source.startTo())
                .path(source.path());
    }

    public BitbucketPullRequestCommentInlineBuilder from(final Integer from) {
        this.from = from;
        return this;
    }

    public BitbucketPullRequestCommentInlineBuilder to(final Integer to) {
        this.to = to;
        return this;
    }

    public BitbucketPullRequestCommentInlineBuilder startFrom(final Integer startFrom) {
        this.startFrom = startFrom;
        return this;
    }

    public BitbucketPullRequestCommentInlineBuilder startTo(final Integer startTo) {
        this.startTo = startTo;
        return this;
    }

    public BitbucketPullRequestCommentInlineBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public BitbucketPullRequestCommentInline build() {
        return new BitbucketPullRequestCommentInline(from, to, startFrom, startTo, path);
    }
}
