package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestCommentLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketPullRequestCommentLinksSelfBuilder() {}

    public static BitbucketPullRequestCommentLinksSelfBuilder builder() {
        return new BitbucketPullRequestCommentLinksSelfBuilder();
    }

    public static BitbucketPullRequestCommentLinksSelfBuilder builder(final BitbucketPullRequestCommentLinksSelf from) {
        return new BitbucketPullRequestCommentLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketPullRequestCommentLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketPullRequestCommentLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPullRequestCommentLinksSelf build() {
        return new BitbucketPullRequestCommentLinksSelf(href, name);
    }
}
