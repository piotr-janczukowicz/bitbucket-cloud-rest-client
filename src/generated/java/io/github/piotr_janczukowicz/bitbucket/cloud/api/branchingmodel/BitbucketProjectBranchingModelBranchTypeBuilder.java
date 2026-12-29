package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketProjectBranchingModelBranchTypeBuilder {

    private BitbucketProjectBranchingModelBranchTypeKind kind;
    private String prefix;

    private BitbucketProjectBranchingModelBranchTypeBuilder() {}

    public static BitbucketProjectBranchingModelBranchTypeBuilder builder() {
        return new BitbucketProjectBranchingModelBranchTypeBuilder();
    }

    public static BitbucketProjectBranchingModelBranchTypeBuilder builder(final BitbucketProjectBranchingModelBranchType from) {
        return new BitbucketProjectBranchingModelBranchTypeBuilder()
                .kind(from.kind())
                .prefix(from.prefix());
    }

    public BitbucketProjectBranchingModelBranchTypeBuilder kind(final BitbucketProjectBranchingModelBranchTypeKind kind) {
        this.kind = kind;
        return this;
    }

    public BitbucketProjectBranchingModelBranchTypeBuilder prefix(final String prefix) {
        this.prefix = prefix;
        return this;
    }

    public BitbucketProjectBranchingModelBranchType build() {
        return new BitbucketProjectBranchingModelBranchType(kind, prefix);
    }
}
