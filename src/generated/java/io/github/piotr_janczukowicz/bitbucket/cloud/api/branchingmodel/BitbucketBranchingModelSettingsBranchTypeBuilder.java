package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketBranchingModelSettingsBranchTypeBuilder {

    private Boolean enabled;
    private BitbucketBranchingModelSettingsBranchTypeKind kind;
    private String prefix;

    private BitbucketBranchingModelSettingsBranchTypeBuilder() {}

    public static BitbucketBranchingModelSettingsBranchTypeBuilder builder() {
        return new BitbucketBranchingModelSettingsBranchTypeBuilder();
    }

    public static BitbucketBranchingModelSettingsBranchTypeBuilder builder(final BitbucketBranchingModelSettingsBranchType from) {
        return new BitbucketBranchingModelSettingsBranchTypeBuilder()
                .enabled(from.enabled())
                .kind(from.kind())
                .prefix(from.prefix());
    }

    public BitbucketBranchingModelSettingsBranchTypeBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public BitbucketBranchingModelSettingsBranchTypeBuilder kind(final BitbucketBranchingModelSettingsBranchTypeKind kind) {
        this.kind = kind;
        return this;
    }

    public BitbucketBranchingModelSettingsBranchTypeBuilder prefix(final String prefix) {
        this.prefix = prefix;
        return this;
    }

    public BitbucketBranchingModelSettingsBranchType build() {
        return new BitbucketBranchingModelSettingsBranchType(enabled, kind, prefix);
    }
}
