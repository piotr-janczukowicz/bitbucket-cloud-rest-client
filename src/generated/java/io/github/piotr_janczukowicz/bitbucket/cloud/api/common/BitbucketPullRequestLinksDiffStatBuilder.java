package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestLinksDiffStatBuilder {

    private String href;
    private String name;

    private BitbucketPullRequestLinksDiffStatBuilder() {}

    public static BitbucketPullRequestLinksDiffStatBuilder builder() {
        return new BitbucketPullRequestLinksDiffStatBuilder();
    }

    public static BitbucketPullRequestLinksDiffStatBuilder builder(final BitbucketPullRequestLinksDiffStat from) {
        return new BitbucketPullRequestLinksDiffStatBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketPullRequestLinksDiffStatBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketPullRequestLinksDiffStatBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPullRequestLinksDiffStat build() {
        return new BitbucketPullRequestLinksDiffStat(href, name);
    }
}
