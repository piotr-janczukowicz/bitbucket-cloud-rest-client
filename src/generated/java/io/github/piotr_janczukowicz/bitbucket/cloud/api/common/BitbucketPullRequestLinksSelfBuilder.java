package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketPullRequestLinksSelfBuilder() {}

    public static BitbucketPullRequestLinksSelfBuilder builder() {
        return new BitbucketPullRequestLinksSelfBuilder();
    }

    public static BitbucketPullRequestLinksSelfBuilder builder(final BitbucketPullRequestLinksSelf from) {
        return new BitbucketPullRequestLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketPullRequestLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketPullRequestLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPullRequestLinksSelf build() {
        return new BitbucketPullRequestLinksSelf(href, name);
    }
}
