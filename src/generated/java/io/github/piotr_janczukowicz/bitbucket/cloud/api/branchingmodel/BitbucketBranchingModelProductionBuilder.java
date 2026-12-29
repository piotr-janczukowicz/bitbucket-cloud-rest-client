package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketBranch;

@Generated
public final class BitbucketBranchingModelProductionBuilder {

    private BitbucketBranch branch;
    private String name;
    private boolean useMainbranch;

    private BitbucketBranchingModelProductionBuilder() {}

    public static BitbucketBranchingModelProductionBuilder builder() {
        return new BitbucketBranchingModelProductionBuilder();
    }

    public static BitbucketBranchingModelProductionBuilder builder(final BitbucketBranchingModelProduction from) {
        return new BitbucketBranchingModelProductionBuilder()
                .branch(from.branch())
                .name(from.name())
                .useMainbranch(from.useMainbranch());
    }

    public BitbucketBranchingModelProductionBuilder branch(final BitbucketBranch branch) {
        this.branch = branch;
        return this;
    }

    public BitbucketBranchingModelProductionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketBranchingModelProductionBuilder useMainbranch(final boolean useMainbranch) {
        this.useMainbranch = useMainbranch;
        return this;
    }

    public BitbucketBranchingModelProduction build() {
        return new BitbucketBranchingModelProduction(branch, name, useMainbranch);
    }
}
