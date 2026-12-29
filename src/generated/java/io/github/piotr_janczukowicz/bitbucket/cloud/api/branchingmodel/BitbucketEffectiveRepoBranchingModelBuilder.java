package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketEffectiveRepoBranchingModelBuilder {

    private String type;
    private List<BitbucketEffectiveRepoBranchingModelBranchType> branchTypes;
    private BitbucketEffectiveRepoBranchingModelDevelopment development;
    private BitbucketEffectiveRepoBranchingModelProduction production;
    private Map<String, Object> additionalProperties;

    private BitbucketEffectiveRepoBranchingModelBuilder() {}

    public static BitbucketEffectiveRepoBranchingModelBuilder builder() {
        return new BitbucketEffectiveRepoBranchingModelBuilder();
    }

    public static BitbucketEffectiveRepoBranchingModelBuilder builder(final BitbucketEffectiveRepoBranchingModel from) {
        return new BitbucketEffectiveRepoBranchingModelBuilder()
                .type(from.type())
                .branchTypes(from.branchTypes())
                .development(from.development())
                .production(from.production())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketEffectiveRepoBranchingModelBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketEffectiveRepoBranchingModelBuilder branchTypes(final List<BitbucketEffectiveRepoBranchingModelBranchType> branchTypes) {
        this.branchTypes = branchTypes;
        return this;
    }

    public BitbucketEffectiveRepoBranchingModelBuilder development(final BitbucketEffectiveRepoBranchingModelDevelopment development) {
        this.development = development;
        return this;
    }

    public BitbucketEffectiveRepoBranchingModelBuilder production(final BitbucketEffectiveRepoBranchingModelProduction production) {
        this.production = production;
        return this;
    }

    public BitbucketEffectiveRepoBranchingModelBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketEffectiveRepoBranchingModel build() {
        return new BitbucketEffectiveRepoBranchingModel(type, branchTypes, development, production, additionalProperties);
    }
}
