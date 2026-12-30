package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketUpdateBranchingModelConfigForProjectPayloadBuilder {

    private String type;
    private BitbucketBranchingModelSettingsLinks links;
    private List<BitbucketBranchingModelSettingsBranchType> branchTypes;
    private BitbucketBranchingModelSettingsDevelopment development;
    private BitbucketBranchingModelSettingsProduction production;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdateBranchingModelConfigForProjectPayloadBuilder() {}

    public static BitbucketUpdateBranchingModelConfigForProjectPayloadBuilder builder() {
        return new BitbucketUpdateBranchingModelConfigForProjectPayloadBuilder();
    }

    public static BitbucketUpdateBranchingModelConfigForProjectPayloadBuilder builder(final BitbucketUpdateBranchingModelConfigForProjectPayload from) {
        return new BitbucketUpdateBranchingModelConfigForProjectPayloadBuilder()
                .type(from.type())
                .links(from.links())
                .branchTypes(from.branchTypes())
                .development(from.development())
                .production(from.production())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdateBranchingModelConfigForProjectPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdateBranchingModelConfigForProjectPayloadBuilder links(final BitbucketBranchingModelSettingsLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketUpdateBranchingModelConfigForProjectPayloadBuilder branchTypes(final List<BitbucketBranchingModelSettingsBranchType> branchTypes) {
        this.branchTypes = branchTypes;
        return this;
    }

    public BitbucketUpdateBranchingModelConfigForProjectPayloadBuilder development(final BitbucketBranchingModelSettingsDevelopment development) {
        this.development = development;
        return this;
    }

    public BitbucketUpdateBranchingModelConfigForProjectPayloadBuilder production(final BitbucketBranchingModelSettingsProduction production) {
        this.production = production;
        return this;
    }

    public BitbucketUpdateBranchingModelConfigForProjectPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateBranchingModelConfigForProjectPayload build() {
        return new BitbucketUpdateBranchingModelConfigForProjectPayload(type, links, branchTypes, development, production, additionalProperties);
    }
}
