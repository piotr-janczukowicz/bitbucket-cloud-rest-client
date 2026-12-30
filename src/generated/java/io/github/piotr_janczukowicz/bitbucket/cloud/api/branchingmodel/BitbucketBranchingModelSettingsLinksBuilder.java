package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketBranchingModelSettingsLinksBuilder {

    private BitbucketBranchingModelSettingsLinksSelf self;

    private BitbucketBranchingModelSettingsLinksBuilder() {}

    public static BitbucketBranchingModelSettingsLinksBuilder builder() {
        return new BitbucketBranchingModelSettingsLinksBuilder();
    }

    public static BitbucketBranchingModelSettingsLinksBuilder builder(final BitbucketBranchingModelSettingsLinks from) {
        return new BitbucketBranchingModelSettingsLinksBuilder()
                .self(from.self());
    }

    public BitbucketBranchingModelSettingsLinksBuilder self(final BitbucketBranchingModelSettingsLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketBranchingModelSettingsLinks build() {
        return new BitbucketBranchingModelSettingsLinks(self);
    }
}
