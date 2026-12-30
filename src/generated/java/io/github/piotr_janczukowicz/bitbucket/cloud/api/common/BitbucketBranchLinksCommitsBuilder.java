package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketBranchLinksCommitsBuilder {

    private String href;
    private String name;

    private BitbucketBranchLinksCommitsBuilder() {}

    public static BitbucketBranchLinksCommitsBuilder builder() {
        return new BitbucketBranchLinksCommitsBuilder();
    }

    public static BitbucketBranchLinksCommitsBuilder builder(final BitbucketBranchLinksCommits from) {
        return new BitbucketBranchLinksCommitsBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketBranchLinksCommitsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketBranchLinksCommitsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketBranchLinksCommits build() {
        return new BitbucketBranchLinksCommits(href, name);
    }
}
