package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestLinksCommitsBuilder {

    private String href;
    private String name;

    private BitbucketPullRequestLinksCommitsBuilder() {}

    public static BitbucketPullRequestLinksCommitsBuilder builder() {
        return new BitbucketPullRequestLinksCommitsBuilder();
    }

    public static BitbucketPullRequestLinksCommitsBuilder builder(final BitbucketPullRequestLinksCommits from) {
        return new BitbucketPullRequestLinksCommitsBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketPullRequestLinksCommitsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketPullRequestLinksCommitsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPullRequestLinksCommits build() {
        return new BitbucketPullRequestLinksCommits(href, name);
    }
}
