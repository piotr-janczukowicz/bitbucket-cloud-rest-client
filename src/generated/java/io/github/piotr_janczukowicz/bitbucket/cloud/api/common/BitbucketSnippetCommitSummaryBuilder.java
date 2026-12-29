package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSnippetCommitSummaryBuilder {

    private String raw;
    private BitbucketSnippetCommitSummaryMarkup markup;
    private String html;

    private BitbucketSnippetCommitSummaryBuilder() {}

    public static BitbucketSnippetCommitSummaryBuilder builder() {
        return new BitbucketSnippetCommitSummaryBuilder();
    }

    public static BitbucketSnippetCommitSummaryBuilder builder(final BitbucketSnippetCommitSummary from) {
        return new BitbucketSnippetCommitSummaryBuilder()
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html());
    }

    public BitbucketSnippetCommitSummaryBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketSnippetCommitSummaryBuilder markup(final BitbucketSnippetCommitSummaryMarkup markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketSnippetCommitSummaryBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketSnippetCommitSummary build() {
        return new BitbucketSnippetCommitSummary(raw, markup, html);
    }
}
