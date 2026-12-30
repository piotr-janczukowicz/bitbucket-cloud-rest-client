package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketBranchingModelSettingsLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketBranchingModelSettingsLinksSelfBuilder() {}

    public static BitbucketBranchingModelSettingsLinksSelfBuilder builder() {
        return new BitbucketBranchingModelSettingsLinksSelfBuilder();
    }

    public static BitbucketBranchingModelSettingsLinksSelfBuilder builder(final BitbucketBranchingModelSettingsLinksSelf from) {
        return new BitbucketBranchingModelSettingsLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketBranchingModelSettingsLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketBranchingModelSettingsLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketBranchingModelSettingsLinksSelf build() {
        return new BitbucketBranchingModelSettingsLinksSelf(href, name);
    }
}
