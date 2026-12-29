package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketProjectBranchingModelBuilder {

    private String type;
    private List<BitbucketProjectBranchingModelBranchType> branchTypes;
    private BitbucketProjectBranchingModelDevelopment development;
    private BitbucketProjectBranchingModelProduction production;
    private Map<String, Object> additionalProperties;

    private BitbucketProjectBranchingModelBuilder() {}

    public static BitbucketProjectBranchingModelBuilder builder() {
        return new BitbucketProjectBranchingModelBuilder();
    }

    public static BitbucketProjectBranchingModelBuilder builder(final BitbucketProjectBranchingModel from) {
        return new BitbucketProjectBranchingModelBuilder()
                .type(from.type())
                .branchTypes(from.branchTypes())
                .development(from.development())
                .production(from.production())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketProjectBranchingModelBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketProjectBranchingModelBuilder branchTypes(final List<BitbucketProjectBranchingModelBranchType> branchTypes) {
        this.branchTypes = branchTypes;
        return this;
    }

    public BitbucketProjectBranchingModelBuilder development(final BitbucketProjectBranchingModelDevelopment development) {
        this.development = development;
        return this;
    }

    public BitbucketProjectBranchingModelBuilder production(final BitbucketProjectBranchingModelProduction production) {
        this.production = production;
        return this;
    }

    public BitbucketProjectBranchingModelBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketProjectBranchingModel build() {
        return new BitbucketProjectBranchingModel(type, branchTypes, development, production, additionalProperties);
    }
}
