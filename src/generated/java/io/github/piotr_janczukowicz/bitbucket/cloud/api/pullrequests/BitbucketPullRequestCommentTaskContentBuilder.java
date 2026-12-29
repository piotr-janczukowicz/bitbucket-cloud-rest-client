package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestCommentTaskContentBuilder {

    private String raw;
    private BitbucketPullRequestCommentTaskContentMarkup markup;
    private String html;

    private BitbucketPullRequestCommentTaskContentBuilder() {}

    public static BitbucketPullRequestCommentTaskContentBuilder builder() {
        return new BitbucketPullRequestCommentTaskContentBuilder();
    }

    public static BitbucketPullRequestCommentTaskContentBuilder builder(final BitbucketPullRequestCommentTaskContent from) {
        return new BitbucketPullRequestCommentTaskContentBuilder()
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html());
    }

    public BitbucketPullRequestCommentTaskContentBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketPullRequestCommentTaskContentBuilder markup(final BitbucketPullRequestCommentTaskContentMarkup markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketPullRequestCommentTaskContentBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketPullRequestCommentTaskContent build() {
        return new BitbucketPullRequestCommentTaskContent(raw, markup, html);
    }
}
