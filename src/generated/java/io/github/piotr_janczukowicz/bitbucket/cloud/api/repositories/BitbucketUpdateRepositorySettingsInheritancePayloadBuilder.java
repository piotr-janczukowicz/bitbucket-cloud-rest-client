package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketUpdateRepositorySettingsInheritancePayloadBuilder {

    private Boolean defaultMergeStrategy;
    private Boolean branchingModel;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdateRepositorySettingsInheritancePayloadBuilder() {}

    public static BitbucketUpdateRepositorySettingsInheritancePayloadBuilder builder() {
        return new BitbucketUpdateRepositorySettingsInheritancePayloadBuilder();
    }

    public static BitbucketUpdateRepositorySettingsInheritancePayloadBuilder builder(final BitbucketUpdateRepositorySettingsInheritancePayload from) {
        return new BitbucketUpdateRepositorySettingsInheritancePayloadBuilder()
                .defaultMergeStrategy(from.defaultMergeStrategy())
                .branchingModel(from.branchingModel())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdateRepositorySettingsInheritancePayloadBuilder defaultMergeStrategy(final Boolean defaultMergeStrategy) {
        this.defaultMergeStrategy = defaultMergeStrategy;
        return this;
    }

    public BitbucketUpdateRepositorySettingsInheritancePayloadBuilder branchingModel(final Boolean branchingModel) {
        this.branchingModel = branchingModel;
        return this;
    }

    public BitbucketUpdateRepositorySettingsInheritancePayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateRepositorySettingsInheritancePayload build() {
        return new BitbucketUpdateRepositorySettingsInheritancePayload(defaultMergeStrategy, branchingModel, additionalProperties);
    }
}
