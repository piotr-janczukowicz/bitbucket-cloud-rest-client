package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketEffectiveRepoBranchingModelBranchTypeBuilder {

    private BitbucketEffectiveRepoBranchingModelBranchTypeKind kind;
    private String prefix;

    private BitbucketEffectiveRepoBranchingModelBranchTypeBuilder() {}

    public static BitbucketEffectiveRepoBranchingModelBranchTypeBuilder builder() {
        return new BitbucketEffectiveRepoBranchingModelBranchTypeBuilder();
    }

    public static BitbucketEffectiveRepoBranchingModelBranchTypeBuilder builder(final BitbucketEffectiveRepoBranchingModelBranchType from) {
        return new BitbucketEffectiveRepoBranchingModelBranchTypeBuilder()
                .kind(from.kind())
                .prefix(from.prefix());
    }

    public BitbucketEffectiveRepoBranchingModelBranchTypeBuilder kind(final BitbucketEffectiveRepoBranchingModelBranchTypeKind kind) {
        this.kind = kind;
        return this;
    }

    public BitbucketEffectiveRepoBranchingModelBranchTypeBuilder prefix(final String prefix) {
        this.prefix = prefix;
        return this;
    }

    public BitbucketEffectiveRepoBranchingModelBranchType build() {
        return new BitbucketEffectiveRepoBranchingModelBranchType(kind, prefix);
    }
}
