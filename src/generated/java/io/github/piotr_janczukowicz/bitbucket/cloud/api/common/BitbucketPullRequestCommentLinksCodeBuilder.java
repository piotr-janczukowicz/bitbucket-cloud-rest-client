package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestCommentLinksCodeBuilder {

    private String href;
    private String name;

    private BitbucketPullRequestCommentLinksCodeBuilder() {}

    public static BitbucketPullRequestCommentLinksCodeBuilder builder() {
        return new BitbucketPullRequestCommentLinksCodeBuilder();
    }

    public static BitbucketPullRequestCommentLinksCodeBuilder builder(final BitbucketPullRequestCommentLinksCode from) {
        return new BitbucketPullRequestCommentLinksCodeBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketPullRequestCommentLinksCodeBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketPullRequestCommentLinksCodeBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPullRequestCommentLinksCode build() {
        return new BitbucketPullRequestCommentLinksCode(href, name);
    }
}
