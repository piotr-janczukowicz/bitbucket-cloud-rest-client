package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestCommentTaskLinksBuilder {

    private BitbucketPullRequestCommentTaskLinksSelf self;
    private BitbucketPullRequestCommentTaskLinksHtml html;

    private BitbucketPullRequestCommentTaskLinksBuilder() {}

    public static BitbucketPullRequestCommentTaskLinksBuilder builder() {
        return new BitbucketPullRequestCommentTaskLinksBuilder();
    }

    public static BitbucketPullRequestCommentTaskLinksBuilder builder(final BitbucketPullRequestCommentTaskLinks from) {
        return new BitbucketPullRequestCommentTaskLinksBuilder()
                .self(from.self())
                .html(from.html());
    }

    public BitbucketPullRequestCommentTaskLinksBuilder self(final BitbucketPullRequestCommentTaskLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketPullRequestCommentTaskLinksBuilder html(final BitbucketPullRequestCommentTaskLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketPullRequestCommentTaskLinks build() {
        return new BitbucketPullRequestCommentTaskLinks(self, html);
    }
}
