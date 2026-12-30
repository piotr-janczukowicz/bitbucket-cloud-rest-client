package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketBranchingModelBranchTypeBuilder {

    private BitbucketBranchingModelBranchTypeKind kind;
    private String prefix;

    private BitbucketBranchingModelBranchTypeBuilder() {}

    public static BitbucketBranchingModelBranchTypeBuilder builder() {
        return new BitbucketBranchingModelBranchTypeBuilder();
    }

    public static BitbucketBranchingModelBranchTypeBuilder builder(final BitbucketBranchingModelBranchType from) {
        return new BitbucketBranchingModelBranchTypeBuilder()
                .kind(from.kind())
                .prefix(from.prefix());
    }

    public BitbucketBranchingModelBranchTypeBuilder kind(final BitbucketBranchingModelBranchTypeKind kind) {
        this.kind = kind;
        return this;
    }

    public BitbucketBranchingModelBranchTypeBuilder prefix(final String prefix) {
        this.prefix = prefix;
        return this;
    }

    public BitbucketBranchingModelBranchType build() {
        return new BitbucketBranchingModelBranchType(kind, prefix);
    }
}
