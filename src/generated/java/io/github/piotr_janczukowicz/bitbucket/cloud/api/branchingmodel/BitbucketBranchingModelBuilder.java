package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketBranchingModelBuilder {

    private String type;
    private List<BitbucketBranchingModelBranchType> branchTypes;
    private BitbucketBranchingModelDevelopment development;
    private BitbucketBranchingModelProduction production;
    private Map<String, Object> additionalProperties;

    private BitbucketBranchingModelBuilder() {}

    public static BitbucketBranchingModelBuilder builder() {
        return new BitbucketBranchingModelBuilder();
    }

    public static BitbucketBranchingModelBuilder builder(final BitbucketBranchingModel from) {
        return new BitbucketBranchingModelBuilder()
                .type(from.type())
                .branchTypes(from.branchTypes())
                .development(from.development())
                .production(from.production())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketBranchingModelBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketBranchingModelBuilder branchTypes(final List<BitbucketBranchingModelBranchType> branchTypes) {
        this.branchTypes = branchTypes;
        return this;
    }

    public BitbucketBranchingModelBuilder development(final BitbucketBranchingModelDevelopment development) {
        this.development = development;
        return this;
    }

    public BitbucketBranchingModelBuilder production(final BitbucketBranchingModelProduction production) {
        this.production = production;
        return this;
    }

    public BitbucketBranchingModelBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketBranchingModel build() {
        return new BitbucketBranchingModel(type, branchTypes, development, production, additionalProperties);
    }
}
