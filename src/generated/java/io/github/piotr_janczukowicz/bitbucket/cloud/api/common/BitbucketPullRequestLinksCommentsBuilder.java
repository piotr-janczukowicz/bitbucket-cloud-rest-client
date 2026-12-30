package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestLinksCommentsBuilder {

    private String href;
    private String name;

    private BitbucketPullRequestLinksCommentsBuilder() {}

    public static BitbucketPullRequestLinksCommentsBuilder builder() {
        return new BitbucketPullRequestLinksCommentsBuilder();
    }

    public static BitbucketPullRequestLinksCommentsBuilder builder(final BitbucketPullRequestLinksComments from) {
        return new BitbucketPullRequestLinksCommentsBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketPullRequestLinksCommentsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketPullRequestLinksCommentsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPullRequestLinksComments build() {
        return new BitbucketPullRequestLinksComments(href, name);
    }
}
