package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketUpdateBranchingModelConfigForRepositoryPayloadBuilder {

    private String type;
    private BitbucketBranchingModelSettingsLinks links;
    private List<BitbucketBranchingModelSettingsBranchType> branchTypes;
    private BitbucketBranchingModelSettingsDevelopment development;
    private BitbucketBranchingModelSettingsProduction production;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdateBranchingModelConfigForRepositoryPayloadBuilder() {}

    public static BitbucketUpdateBranchingModelConfigForRepositoryPayloadBuilder builder() {
        return new BitbucketUpdateBranchingModelConfigForRepositoryPayloadBuilder();
    }

    public static BitbucketUpdateBranchingModelConfigForRepositoryPayloadBuilder builder(final BitbucketUpdateBranchingModelConfigForRepositoryPayload from) {
        return new BitbucketUpdateBranchingModelConfigForRepositoryPayloadBuilder()
                .type(from.type())
                .links(from.links())
                .branchTypes(from.branchTypes())
                .development(from.development())
                .production(from.production())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdateBranchingModelConfigForRepositoryPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdateBranchingModelConfigForRepositoryPayloadBuilder links(final BitbucketBranchingModelSettingsLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketUpdateBranchingModelConfigForRepositoryPayloadBuilder branchTypes(final List<BitbucketBranchingModelSettingsBranchType> branchTypes) {
        this.branchTypes = branchTypes;
        return this;
    }

    public BitbucketUpdateBranchingModelConfigForRepositoryPayloadBuilder development(final BitbucketBranchingModelSettingsDevelopment development) {
        this.development = development;
        return this;
    }

    public BitbucketUpdateBranchingModelConfigForRepositoryPayloadBuilder production(final BitbucketBranchingModelSettingsProduction production) {
        this.production = production;
        return this;
    }

    public BitbucketUpdateBranchingModelConfigForRepositoryPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateBranchingModelConfigForRepositoryPayload build() {
        return new BitbucketUpdateBranchingModelConfigForRepositoryPayload(type, links, branchTypes, development, production, additionalProperties);
    }
}
