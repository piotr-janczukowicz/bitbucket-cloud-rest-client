package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestLinksActivityBuilder {

    private String href;
    private String name;

    private BitbucketPullRequestLinksActivityBuilder() {}

    public static BitbucketPullRequestLinksActivityBuilder builder() {
        return new BitbucketPullRequestLinksActivityBuilder();
    }

    public static BitbucketPullRequestLinksActivityBuilder builder(final BitbucketPullRequestLinksActivity from) {
        return new BitbucketPullRequestLinksActivityBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketPullRequestLinksActivityBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketPullRequestLinksActivityBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPullRequestLinksActivity build() {
        return new BitbucketPullRequestLinksActivity(href, name);
    }
}
