package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestLinksDiffBuilder {

    private String href;
    private String name;

    private BitbucketPullRequestLinksDiffBuilder() {}

    public static BitbucketPullRequestLinksDiffBuilder builder() {
        return new BitbucketPullRequestLinksDiffBuilder();
    }

    public static BitbucketPullRequestLinksDiffBuilder builder(final BitbucketPullRequestLinksDiff from) {
        return new BitbucketPullRequestLinksDiffBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketPullRequestLinksDiffBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketPullRequestLinksDiffBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPullRequestLinksDiff build() {
        return new BitbucketPullRequestLinksDiff(href, name);
    }
}
