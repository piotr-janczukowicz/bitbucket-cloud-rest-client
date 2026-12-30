package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestLinksMergeBuilder {

    private String href;
    private String name;

    private BitbucketPullRequestLinksMergeBuilder() {}

    public static BitbucketPullRequestLinksMergeBuilder builder() {
        return new BitbucketPullRequestLinksMergeBuilder();
    }

    public static BitbucketPullRequestLinksMergeBuilder builder(final BitbucketPullRequestLinksMerge from) {
        return new BitbucketPullRequestLinksMergeBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketPullRequestLinksMergeBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketPullRequestLinksMergeBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPullRequestLinksMerge build() {
        return new BitbucketPullRequestLinksMerge(href, name);
    }
}
