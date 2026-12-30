package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestSummaryBuilder {

    private String raw;
    private BitbucketPullRequestSummaryMarkup markup;
    private String html;

    private BitbucketPullRequestSummaryBuilder() {}

    public static BitbucketPullRequestSummaryBuilder builder() {
        return new BitbucketPullRequestSummaryBuilder();
    }

    public static BitbucketPullRequestSummaryBuilder builder(final BitbucketPullRequestSummary from) {
        return new BitbucketPullRequestSummaryBuilder()
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html());
    }

    public BitbucketPullRequestSummaryBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketPullRequestSummaryBuilder markup(final BitbucketPullRequestSummaryMarkup markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketPullRequestSummaryBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketPullRequestSummary build() {
        return new BitbucketPullRequestSummary(raw, markup, html);
    }
}
