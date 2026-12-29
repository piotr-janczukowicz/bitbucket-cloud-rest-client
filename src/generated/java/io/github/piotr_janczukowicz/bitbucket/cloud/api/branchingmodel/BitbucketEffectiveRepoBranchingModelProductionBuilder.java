package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketBranch;

@Generated
public final class BitbucketEffectiveRepoBranchingModelProductionBuilder {

    private BitbucketBranch branch;
    private String name;
    private boolean useMainbranch;

    private BitbucketEffectiveRepoBranchingModelProductionBuilder() {}

    public static BitbucketEffectiveRepoBranchingModelProductionBuilder builder() {
        return new BitbucketEffectiveRepoBranchingModelProductionBuilder();
    }

    public static BitbucketEffectiveRepoBranchingModelProductionBuilder builder(final BitbucketEffectiveRepoBranchingModelProduction from) {
        return new BitbucketEffectiveRepoBranchingModelProductionBuilder()
                .branch(from.branch())
                .name(from.name())
                .useMainbranch(from.useMainbranch());
    }

    public BitbucketEffectiveRepoBranchingModelProductionBuilder branch(final BitbucketBranch branch) {
        this.branch = branch;
        return this;
    }

    public BitbucketEffectiveRepoBranchingModelProductionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketEffectiveRepoBranchingModelProductionBuilder useMainbranch(final boolean useMainbranch) {
        this.useMainbranch = useMainbranch;
        return this;
    }

    public BitbucketEffectiveRepoBranchingModelProduction build() {
        return new BitbucketEffectiveRepoBranchingModelProduction(branch, name, useMainbranch);
    }
}
