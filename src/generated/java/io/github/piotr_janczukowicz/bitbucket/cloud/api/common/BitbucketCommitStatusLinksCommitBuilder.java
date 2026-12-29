package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCommitStatusLinksCommitBuilder {

    private String href;
    private String name;

    private BitbucketCommitStatusLinksCommitBuilder() {}

    public static BitbucketCommitStatusLinksCommitBuilder builder() {
        return new BitbucketCommitStatusLinksCommitBuilder();
    }

    public static BitbucketCommitStatusLinksCommitBuilder builder(final BitbucketCommitStatusLinksCommit from) {
        return new BitbucketCommitStatusLinksCommitBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCommitStatusLinksCommitBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCommitStatusLinksCommitBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCommitStatusLinksCommit build() {
        return new BitbucketCommitStatusLinksCommit(href, name);
    }
}
