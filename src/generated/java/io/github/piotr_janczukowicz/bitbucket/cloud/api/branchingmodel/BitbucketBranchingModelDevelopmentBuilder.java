package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketBranch;

@Generated
public final class BitbucketBranchingModelDevelopmentBuilder {

    private BitbucketBranch branch;
    private String name;
    private boolean useMainbranch;

    private BitbucketBranchingModelDevelopmentBuilder() {}

    public static BitbucketBranchingModelDevelopmentBuilder builder() {
        return new BitbucketBranchingModelDevelopmentBuilder();
    }

    public static BitbucketBranchingModelDevelopmentBuilder builder(final BitbucketBranchingModelDevelopment from) {
        return new BitbucketBranchingModelDevelopmentBuilder()
                .branch(from.branch())
                .name(from.name())
                .useMainbranch(from.useMainbranch());
    }

    public BitbucketBranchingModelDevelopmentBuilder branch(final BitbucketBranch branch) {
        this.branch = branch;
        return this;
    }

    public BitbucketBranchingModelDevelopmentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketBranchingModelDevelopmentBuilder useMainbranch(final boolean useMainbranch) {
        this.useMainbranch = useMainbranch;
        return this;
    }

    public BitbucketBranchingModelDevelopment build() {
        return new BitbucketBranchingModelDevelopment(branch, name, useMainbranch);
    }
}
