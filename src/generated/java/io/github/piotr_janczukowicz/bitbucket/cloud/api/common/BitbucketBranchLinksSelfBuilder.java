package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketBranchLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketBranchLinksSelfBuilder() {}

    public static BitbucketBranchLinksSelfBuilder builder() {
        return new BitbucketBranchLinksSelfBuilder();
    }

    public static BitbucketBranchLinksSelfBuilder builder(final BitbucketBranchLinksSelf from) {
        return new BitbucketBranchLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketBranchLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketBranchLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketBranchLinksSelf build() {
        return new BitbucketBranchLinksSelf(href, name);
    }
}
