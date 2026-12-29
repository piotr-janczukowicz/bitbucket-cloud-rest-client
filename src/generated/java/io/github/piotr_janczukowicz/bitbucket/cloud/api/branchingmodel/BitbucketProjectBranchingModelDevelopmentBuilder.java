package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketProjectBranchingModelDevelopmentBuilder {

    private String name;
    private boolean useMainbranch;

    private BitbucketProjectBranchingModelDevelopmentBuilder() {}

    public static BitbucketProjectBranchingModelDevelopmentBuilder builder() {
        return new BitbucketProjectBranchingModelDevelopmentBuilder();
    }

    public static BitbucketProjectBranchingModelDevelopmentBuilder builder(final BitbucketProjectBranchingModelDevelopment from) {
        return new BitbucketProjectBranchingModelDevelopmentBuilder()
                .name(from.name())
                .useMainbranch(from.useMainbranch());
    }

    public BitbucketProjectBranchingModelDevelopmentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketProjectBranchingModelDevelopmentBuilder useMainbranch(final boolean useMainbranch) {
        this.useMainbranch = useMainbranch;
        return this;
    }

    public BitbucketProjectBranchingModelDevelopment build() {
        return new BitbucketProjectBranchingModelDevelopment(name, useMainbranch);
    }
}
