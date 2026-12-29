package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestCommentContentBuilder {

    private String raw;
    private BitbucketPullRequestCommentContentMarkup markup;
    private String html;

    private BitbucketPullRequestCommentContentBuilder() {}

    public static BitbucketPullRequestCommentContentBuilder builder() {
        return new BitbucketPullRequestCommentContentBuilder();
    }

    public static BitbucketPullRequestCommentContentBuilder builder(final BitbucketPullRequestCommentContent from) {
        return new BitbucketPullRequestCommentContentBuilder()
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html());
    }

    public BitbucketPullRequestCommentContentBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketPullRequestCommentContentBuilder markup(final BitbucketPullRequestCommentContentMarkup markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketPullRequestCommentContentBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketPullRequestCommentContent build() {
        return new BitbucketPullRequestCommentContent(raw, markup, html);
    }
}
