package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketRepositoryLinksCommitsBuilder {

    private String href;
    private String name;

    private BitbucketRepositoryLinksCommitsBuilder() {}

    public static BitbucketRepositoryLinksCommitsBuilder builder() {
        return new BitbucketRepositoryLinksCommitsBuilder();
    }

    public static BitbucketRepositoryLinksCommitsBuilder builder(final BitbucketRepositoryLinksCommits from) {
        return new BitbucketRepositoryLinksCommitsBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketRepositoryLinksCommitsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketRepositoryLinksCommitsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketRepositoryLinksCommits build() {
        return new BitbucketRepositoryLinksCommits(href, name);
    }
}
