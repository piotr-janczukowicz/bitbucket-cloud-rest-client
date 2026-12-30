package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestRenderedTitleBuilder {

    private String raw;
    private BitbucketPullRequestRenderedTitleMarkup markup;
    private String html;

    private BitbucketPullRequestRenderedTitleBuilder() {}

    public static BitbucketPullRequestRenderedTitleBuilder builder() {
        return new BitbucketPullRequestRenderedTitleBuilder();
    }

    public static BitbucketPullRequestRenderedTitleBuilder builder(final BitbucketPullRequestRenderedTitle from) {
        return new BitbucketPullRequestRenderedTitleBuilder()
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html());
    }

    public BitbucketPullRequestRenderedTitleBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketPullRequestRenderedTitleBuilder markup(final BitbucketPullRequestRenderedTitleMarkup markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketPullRequestRenderedTitleBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketPullRequestRenderedTitle build() {
        return new BitbucketPullRequestRenderedTitle(raw, markup, html);
    }
}
