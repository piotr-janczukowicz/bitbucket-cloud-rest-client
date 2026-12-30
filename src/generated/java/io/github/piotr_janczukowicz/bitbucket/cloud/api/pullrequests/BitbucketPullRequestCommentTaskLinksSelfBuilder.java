package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestCommentTaskLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketPullRequestCommentTaskLinksSelfBuilder() {}

    public static BitbucketPullRequestCommentTaskLinksSelfBuilder builder() {
        return new BitbucketPullRequestCommentTaskLinksSelfBuilder();
    }

    public static BitbucketPullRequestCommentTaskLinksSelfBuilder builder(final BitbucketPullRequestCommentTaskLinksSelf from) {
        return new BitbucketPullRequestCommentTaskLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketPullRequestCommentTaskLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketPullRequestCommentTaskLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPullRequestCommentTaskLinksSelf build() {
        return new BitbucketPullRequestCommentTaskLinksSelf(href, name);
    }
}
