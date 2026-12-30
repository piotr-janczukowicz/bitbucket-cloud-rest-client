package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestCommentLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketPullRequestCommentLinksHtmlBuilder() {}

    public static BitbucketPullRequestCommentLinksHtmlBuilder builder() {
        return new BitbucketPullRequestCommentLinksHtmlBuilder();
    }

    public static BitbucketPullRequestCommentLinksHtmlBuilder builder(final BitbucketPullRequestCommentLinksHtml from) {
        return new BitbucketPullRequestCommentLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketPullRequestCommentLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketPullRequestCommentLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPullRequestCommentLinksHtml build() {
        return new BitbucketPullRequestCommentLinksHtml(href, name);
    }
}
