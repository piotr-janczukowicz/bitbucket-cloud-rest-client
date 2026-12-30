package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class BitbucketBranchingModelSettingsProductionBuilder {

    private Boolean isValid;
    private OptionalNull<String> name;
    private Boolean useMainbranch;
    private Boolean enabled;

    private BitbucketBranchingModelSettingsProductionBuilder() {}

    public static BitbucketBranchingModelSettingsProductionBuilder builder() {
        return new BitbucketBranchingModelSettingsProductionBuilder();
    }

    public static BitbucketBranchingModelSettingsProductionBuilder builder(final BitbucketBranchingModelSettingsProduction from) {
        return new BitbucketBranchingModelSettingsProductionBuilder()
                .isValid(from.isValid())
                .name(from.name())
                .useMainbranch(from.useMainbranch())
                .enabled(from.enabled());
    }

    public BitbucketBranchingModelSettingsProductionBuilder isValid(final Boolean isValid) {
        this.isValid = isValid;
        return this;
    }

    public BitbucketBranchingModelSettingsProductionBuilder name(final OptionalNull<String> name) {
        this.name = name;
        return this;
    }

    public BitbucketBranchingModelSettingsProductionBuilder useMainbranch(final Boolean useMainbranch) {
        this.useMainbranch = useMainbranch;
        return this;
    }

    public BitbucketBranchingModelSettingsProductionBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public BitbucketBranchingModelSettingsProduction build() {
        return new BitbucketBranchingModelSettingsProduction(isValid, name, useMainbranch, enabled);
    }
}
