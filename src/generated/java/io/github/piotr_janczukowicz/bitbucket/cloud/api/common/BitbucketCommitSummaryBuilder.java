package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCommitSummaryBuilder {

    private String raw;
    private BitbucketCommitSummaryMarkup markup;
    private String html;

    private BitbucketCommitSummaryBuilder() {}

    public static BitbucketCommitSummaryBuilder builder() {
        return new BitbucketCommitSummaryBuilder();
    }

    public static BitbucketCommitSummaryBuilder builder(final BitbucketCommitSummary from) {
        return new BitbucketCommitSummaryBuilder()
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html());
    }

    public BitbucketCommitSummaryBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketCommitSummaryBuilder markup(final BitbucketCommitSummaryMarkup markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketCommitSummaryBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketCommitSummary build() {
        return new BitbucketCommitSummary(raw, markup, html);
    }
}
