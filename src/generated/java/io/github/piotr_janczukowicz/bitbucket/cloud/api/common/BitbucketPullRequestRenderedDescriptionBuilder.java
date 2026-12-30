package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestRenderedDescriptionBuilder {

    private String raw;
    private BitbucketPullRequestRenderedDescriptionMarkup markup;
    private String html;

    private BitbucketPullRequestRenderedDescriptionBuilder() {}

    public static BitbucketPullRequestRenderedDescriptionBuilder builder() {
        return new BitbucketPullRequestRenderedDescriptionBuilder();
    }

    public static BitbucketPullRequestRenderedDescriptionBuilder builder(final BitbucketPullRequestRenderedDescription from) {
        return new BitbucketPullRequestRenderedDescriptionBuilder()
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html());
    }

    public BitbucketPullRequestRenderedDescriptionBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketPullRequestRenderedDescriptionBuilder markup(final BitbucketPullRequestRenderedDescriptionMarkup markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketPullRequestRenderedDescriptionBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketPullRequestRenderedDescription build() {
        return new BitbucketPullRequestRenderedDescription(raw, markup, html);
    }
}
