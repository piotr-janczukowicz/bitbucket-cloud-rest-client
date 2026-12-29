package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCommitStatusLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketCommitStatusLinksSelfBuilder() {}

    public static BitbucketCommitStatusLinksSelfBuilder builder() {
        return new BitbucketCommitStatusLinksSelfBuilder();
    }

    public static BitbucketCommitStatusLinksSelfBuilder builder(final BitbucketCommitStatusLinksSelf from) {
        return new BitbucketCommitStatusLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCommitStatusLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCommitStatusLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCommitStatusLinksSelf build() {
        return new BitbucketCommitStatusLinksSelf(href, name);
    }
}
