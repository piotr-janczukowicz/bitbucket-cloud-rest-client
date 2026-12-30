package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestLinksDeclineBuilder {

    private String href;
    private String name;

    private BitbucketPullRequestLinksDeclineBuilder() {}

    public static BitbucketPullRequestLinksDeclineBuilder builder() {
        return new BitbucketPullRequestLinksDeclineBuilder();
    }

    public static BitbucketPullRequestLinksDeclineBuilder builder(final BitbucketPullRequestLinksDecline from) {
        return new BitbucketPullRequestLinksDeclineBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketPullRequestLinksDeclineBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketPullRequestLinksDeclineBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPullRequestLinksDecline build() {
        return new BitbucketPullRequestLinksDecline(href, name);
    }
}
