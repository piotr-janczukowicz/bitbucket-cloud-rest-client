package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketPullRequestLinksHtmlBuilder() {}

    public static BitbucketPullRequestLinksHtmlBuilder builder() {
        return new BitbucketPullRequestLinksHtmlBuilder();
    }

    public static BitbucketPullRequestLinksHtmlBuilder builder(final BitbucketPullRequestLinksHtml from) {
        return new BitbucketPullRequestLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketPullRequestLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketPullRequestLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPullRequestLinksHtml build() {
        return new BitbucketPullRequestLinksHtml(href, name);
    }
}
