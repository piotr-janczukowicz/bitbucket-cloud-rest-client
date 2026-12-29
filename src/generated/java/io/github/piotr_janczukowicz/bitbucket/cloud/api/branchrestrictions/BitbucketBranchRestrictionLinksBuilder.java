package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketBranchRestrictionLinksBuilder {

    private BitbucketBranchRestrictionLinksSelf self;

    private BitbucketBranchRestrictionLinksBuilder() {}

    public static BitbucketBranchRestrictionLinksBuilder builder() {
        return new BitbucketBranchRestrictionLinksBuilder();
    }

    public static BitbucketBranchRestrictionLinksBuilder builder(final BitbucketBranchRestrictionLinks from) {
        return new BitbucketBranchRestrictionLinksBuilder()
                .self(from.self());
    }

    public BitbucketBranchRestrictionLinksBuilder self(final BitbucketBranchRestrictionLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketBranchRestrictionLinks build() {
        return new BitbucketBranchRestrictionLinks(self);
    }
}
