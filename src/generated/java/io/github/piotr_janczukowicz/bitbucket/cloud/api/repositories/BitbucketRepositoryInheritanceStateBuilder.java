package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketRepositoryInheritanceStateBuilder {

    private Boolean defaultMergeStrategy;
    private Boolean branchingModel;
    private Map<String, Object> additionalProperties;

    private BitbucketRepositoryInheritanceStateBuilder() {}

    public static BitbucketRepositoryInheritanceStateBuilder builder() {
        return new BitbucketRepositoryInheritanceStateBuilder();
    }

    public static BitbucketRepositoryInheritanceStateBuilder builder(final BitbucketRepositoryInheritanceState from) {
        return new BitbucketRepositoryInheritanceStateBuilder()
                .defaultMergeStrategy(from.defaultMergeStrategy())
                .branchingModel(from.branchingModel())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketRepositoryInheritanceStateBuilder defaultMergeStrategy(final Boolean defaultMergeStrategy) {
        this.defaultMergeStrategy = defaultMergeStrategy;
        return this;
    }

    public BitbucketRepositoryInheritanceStateBuilder branchingModel(final Boolean branchingModel) {
        this.branchingModel = branchingModel;
        return this;
    }

    public BitbucketRepositoryInheritanceStateBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketRepositoryInheritanceState build() {
        return new BitbucketRepositoryInheritanceState(defaultMergeStrategy, branchingModel, additionalProperties);
    }
}
