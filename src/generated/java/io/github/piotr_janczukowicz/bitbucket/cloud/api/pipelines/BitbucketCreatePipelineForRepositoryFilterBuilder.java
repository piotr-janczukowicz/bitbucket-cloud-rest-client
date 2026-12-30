package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCreatePipelineForRepositoryFilterBuilder {

    private Boolean mergeDefaults;
    private String targetBranchToCreate;

    private BitbucketCreatePipelineForRepositoryFilterBuilder() {}

    public static BitbucketCreatePipelineForRepositoryFilterBuilder builder() {
        return new BitbucketCreatePipelineForRepositoryFilterBuilder();
    }

    public static BitbucketCreatePipelineForRepositoryFilterBuilder builder(final BitbucketCreatePipelineForRepositoryFilter from) {
        return new BitbucketCreatePipelineForRepositoryFilterBuilder()
                .mergeDefaults(from.mergeDefaults())
                .targetBranchToCreate(from.targetBranchToCreate());
    }

    public BitbucketCreatePipelineForRepositoryFilterBuilder mergeDefaults(final Boolean mergeDefaults) {
        this.mergeDefaults = mergeDefaults;
        return this;
    }

    public BitbucketCreatePipelineForRepositoryFilterBuilder targetBranchToCreate(final String targetBranchToCreate) {
        this.targetBranchToCreate = targetBranchToCreate;
        return this;
    }

    public BitbucketCreatePipelineForRepositoryFilter build() {
        return new BitbucketCreatePipelineForRepositoryFilter(mergeDefaults, targetBranchToCreate);
    }
}
