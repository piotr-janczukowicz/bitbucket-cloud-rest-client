package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketBranchRestrictionLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketBranchRestrictionLinksSelfBuilder() {}

    public static BitbucketBranchRestrictionLinksSelfBuilder builder() {
        return new BitbucketBranchRestrictionLinksSelfBuilder();
    }

    public static BitbucketBranchRestrictionLinksSelfBuilder builder(final BitbucketBranchRestrictionLinksSelf from) {
        return new BitbucketBranchRestrictionLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketBranchRestrictionLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketBranchRestrictionLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketBranchRestrictionLinksSelf build() {
        return new BitbucketBranchRestrictionLinksSelf(href, name);
    }
}
