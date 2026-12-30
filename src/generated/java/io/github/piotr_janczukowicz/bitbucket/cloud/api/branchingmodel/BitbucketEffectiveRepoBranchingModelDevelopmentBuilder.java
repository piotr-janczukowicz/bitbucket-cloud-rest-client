package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketBranch;

@Generated
public final class BitbucketEffectiveRepoBranchingModelDevelopmentBuilder {

    private BitbucketBranch branch;
    private String name;
    private boolean useMainbranch;

    private BitbucketEffectiveRepoBranchingModelDevelopmentBuilder() {}

    public static BitbucketEffectiveRepoBranchingModelDevelopmentBuilder builder() {
        return new BitbucketEffectiveRepoBranchingModelDevelopmentBuilder();
    }

    public static BitbucketEffectiveRepoBranchingModelDevelopmentBuilder builder(final BitbucketEffectiveRepoBranchingModelDevelopment from) {
        return new BitbucketEffectiveRepoBranchingModelDevelopmentBuilder()
                .branch(from.branch())
                .name(from.name())
                .useMainbranch(from.useMainbranch());
    }

    public BitbucketEffectiveRepoBranchingModelDevelopmentBuilder branch(final BitbucketBranch branch) {
        this.branch = branch;
        return this;
    }

    public BitbucketEffectiveRepoBranchingModelDevelopmentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketEffectiveRepoBranchingModelDevelopmentBuilder useMainbranch(final boolean useMainbranch) {
        this.useMainbranch = useMainbranch;
        return this;
    }

    public BitbucketEffectiveRepoBranchingModelDevelopment build() {
        return new BitbucketEffectiveRepoBranchingModelDevelopment(branch, name, useMainbranch);
    }
}
