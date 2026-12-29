package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketRepositoryLinksPullRequestsBuilder {

    private String href;
    private String name;

    private BitbucketRepositoryLinksPullRequestsBuilder() {}

    public static BitbucketRepositoryLinksPullRequestsBuilder builder() {
        return new BitbucketRepositoryLinksPullRequestsBuilder();
    }

    public static BitbucketRepositoryLinksPullRequestsBuilder builder(final BitbucketRepositoryLinksPullRequests from) {
        return new BitbucketRepositoryLinksPullRequestsBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketRepositoryLinksPullRequestsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketRepositoryLinksPullRequestsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketRepositoryLinksPullRequests build() {
        return new BitbucketRepositoryLinksPullRequests(href, name);
    }
}
