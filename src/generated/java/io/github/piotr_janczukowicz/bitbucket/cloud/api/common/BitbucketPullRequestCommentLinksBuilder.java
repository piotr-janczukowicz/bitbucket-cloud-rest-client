package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestCommentLinksBuilder {

    private BitbucketPullRequestCommentLinksSelf self;
    private BitbucketPullRequestCommentLinksHtml html;
    private BitbucketPullRequestCommentLinksCode code;

    private BitbucketPullRequestCommentLinksBuilder() {}

    public static BitbucketPullRequestCommentLinksBuilder builder() {
        return new BitbucketPullRequestCommentLinksBuilder();
    }

    public static BitbucketPullRequestCommentLinksBuilder builder(final BitbucketPullRequestCommentLinks from) {
        return new BitbucketPullRequestCommentLinksBuilder()
                .self(from.self())
                .html(from.html())
                .code(from.code());
    }

    public BitbucketPullRequestCommentLinksBuilder self(final BitbucketPullRequestCommentLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketPullRequestCommentLinksBuilder html(final BitbucketPullRequestCommentLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketPullRequestCommentLinksBuilder code(final BitbucketPullRequestCommentLinksCode code) {
        this.code = code;
        return this;
    }

    public BitbucketPullRequestCommentLinks build() {
        return new BitbucketPullRequestCommentLinks(self, html, code);
    }
}
