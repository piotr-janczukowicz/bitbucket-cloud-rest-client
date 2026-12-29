package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketProjectBranchingModelProductionBuilder {

    private String name;
    private boolean useMainbranch;

    private BitbucketProjectBranchingModelProductionBuilder() {}

    public static BitbucketProjectBranchingModelProductionBuilder builder() {
        return new BitbucketProjectBranchingModelProductionBuilder();
    }

    public static BitbucketProjectBranchingModelProductionBuilder builder(final BitbucketProjectBranchingModelProduction from) {
        return new BitbucketProjectBranchingModelProductionBuilder()
                .name(from.name())
                .useMainbranch(from.useMainbranch());
    }

    public BitbucketProjectBranchingModelProductionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketProjectBranchingModelProductionBuilder useMainbranch(final boolean useMainbranch) {
        this.useMainbranch = useMainbranch;
        return this;
    }

    public BitbucketProjectBranchingModelProduction build() {
        return new BitbucketProjectBranchingModelProduction(name, useMainbranch);
    }
}
