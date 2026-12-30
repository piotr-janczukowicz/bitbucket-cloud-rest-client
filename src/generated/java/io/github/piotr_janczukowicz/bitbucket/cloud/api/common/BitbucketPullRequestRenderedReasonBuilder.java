package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestRenderedReasonBuilder {

    private String raw;
    private BitbucketPullRequestRenderedReasonMarkup markup;
    private String html;

    private BitbucketPullRequestRenderedReasonBuilder() {}

    public static BitbucketPullRequestRenderedReasonBuilder builder() {
        return new BitbucketPullRequestRenderedReasonBuilder();
    }

    public static BitbucketPullRequestRenderedReasonBuilder builder(final BitbucketPullRequestRenderedReason from) {
        return new BitbucketPullRequestRenderedReasonBuilder()
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html());
    }

    public BitbucketPullRequestRenderedReasonBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketPullRequestRenderedReasonBuilder markup(final BitbucketPullRequestRenderedReasonMarkup markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketPullRequestRenderedReasonBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketPullRequestRenderedReason build() {
        return new BitbucketPullRequestRenderedReason(raw, markup, html);
    }
}
