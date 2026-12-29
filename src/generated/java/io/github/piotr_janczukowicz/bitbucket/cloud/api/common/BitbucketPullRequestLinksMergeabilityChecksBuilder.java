package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestLinksMergeabilityChecksBuilder {

    private String href;
    private String name;

    private BitbucketPullRequestLinksMergeabilityChecksBuilder() {}

    public static BitbucketPullRequestLinksMergeabilityChecksBuilder builder() {
        return new BitbucketPullRequestLinksMergeabilityChecksBuilder();
    }

    public static BitbucketPullRequestLinksMergeabilityChecksBuilder builder(final BitbucketPullRequestLinksMergeabilityChecks from) {
        return new BitbucketPullRequestLinksMergeabilityChecksBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketPullRequestLinksMergeabilityChecksBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketPullRequestLinksMergeabilityChecksBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPullRequestLinksMergeabilityChecks build() {
        return new BitbucketPullRequestLinksMergeabilityChecks(href, name);
    }
}
