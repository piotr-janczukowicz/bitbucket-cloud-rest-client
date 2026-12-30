package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestLinksApproveBuilder {

    private String href;
    private String name;

    private BitbucketPullRequestLinksApproveBuilder() {}

    public static BitbucketPullRequestLinksApproveBuilder builder() {
        return new BitbucketPullRequestLinksApproveBuilder();
    }

    public static BitbucketPullRequestLinksApproveBuilder builder(final BitbucketPullRequestLinksApprove from) {
        return new BitbucketPullRequestLinksApproveBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketPullRequestLinksApproveBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketPullRequestLinksApproveBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPullRequestLinksApprove build() {
        return new BitbucketPullRequestLinksApprove(href, name);
    }
}
