package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestCommentTaskLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketPullRequestCommentTaskLinksHtmlBuilder() {}

    public static BitbucketPullRequestCommentTaskLinksHtmlBuilder builder() {
        return new BitbucketPullRequestCommentTaskLinksHtmlBuilder();
    }

    public static BitbucketPullRequestCommentTaskLinksHtmlBuilder builder(final BitbucketPullRequestCommentTaskLinksHtml from) {
        return new BitbucketPullRequestCommentTaskLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketPullRequestCommentTaskLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketPullRequestCommentTaskLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPullRequestCommentTaskLinksHtml build() {
        return new BitbucketPullRequestCommentTaskLinksHtml(href, name);
    }
}
