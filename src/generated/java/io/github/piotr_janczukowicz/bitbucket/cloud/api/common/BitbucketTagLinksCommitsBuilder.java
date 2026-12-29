package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketTagLinksCommitsBuilder {

    private String href;
    private String name;

    private BitbucketTagLinksCommitsBuilder() {}

    public static BitbucketTagLinksCommitsBuilder builder() {
        return new BitbucketTagLinksCommitsBuilder();
    }

    public static BitbucketTagLinksCommitsBuilder builder(final BitbucketTagLinksCommits from) {
        return new BitbucketTagLinksCommitsBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketTagLinksCommitsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketTagLinksCommitsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketTagLinksCommits build() {
        return new BitbucketTagLinksCommits(href, name);
    }
}
