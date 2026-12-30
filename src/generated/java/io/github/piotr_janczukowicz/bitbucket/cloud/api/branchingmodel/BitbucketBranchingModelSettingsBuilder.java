package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketBranchingModelSettingsBuilder {

    private String type;
    private BitbucketBranchingModelSettingsLinks links;
    private List<BitbucketBranchingModelSettingsBranchType> branchTypes;
    private BitbucketBranchingModelSettingsDevelopment development;
    private BitbucketBranchingModelSettingsProduction production;
    private Map<String, Object> additionalProperties;

    private BitbucketBranchingModelSettingsBuilder() {}

    public static BitbucketBranchingModelSettingsBuilder builder() {
        return new BitbucketBranchingModelSettingsBuilder();
    }

    public static BitbucketBranchingModelSettingsBuilder builder(final BitbucketBranchingModelSettings from) {
        return new BitbucketBranchingModelSettingsBuilder()
                .type(from.type())
                .links(from.links())
                .branchTypes(from.branchTypes())
                .development(from.development())
                .production(from.production())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketBranchingModelSettingsBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketBranchingModelSettingsBuilder links(final BitbucketBranchingModelSettingsLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketBranchingModelSettingsBuilder branchTypes(final List<BitbucketBranchingModelSettingsBranchType> branchTypes) {
        this.branchTypes = branchTypes;
        return this;
    }

    public BitbucketBranchingModelSettingsBuilder development(final BitbucketBranchingModelSettingsDevelopment development) {
        this.development = development;
        return this;
    }

    public BitbucketBranchingModelSettingsBuilder production(final BitbucketBranchingModelSettingsProduction production) {
        this.production = production;
        return this;
    }

    public BitbucketBranchingModelSettingsBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketBranchingModelSettings build() {
        return new BitbucketBranchingModelSettings(type, links, branchTypes, development, production, additionalProperties);
    }
}
