package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class BitbucketBranchingModelSettingsDevelopmentBuilder {

    private Boolean isValid;
    private OptionalNull<String> name;
    private Boolean useMainbranch;

    private BitbucketBranchingModelSettingsDevelopmentBuilder() {}

    public static BitbucketBranchingModelSettingsDevelopmentBuilder builder() {
        return new BitbucketBranchingModelSettingsDevelopmentBuilder();
    }

    public static BitbucketBranchingModelSettingsDevelopmentBuilder builder(final BitbucketBranchingModelSettingsDevelopment from) {
        return new BitbucketBranchingModelSettingsDevelopmentBuilder()
                .isValid(from.isValid())
                .name(from.name())
                .useMainbranch(from.useMainbranch());
    }

    public BitbucketBranchingModelSettingsDevelopmentBuilder isValid(final Boolean isValid) {
        this.isValid = isValid;
        return this;
    }

    public BitbucketBranchingModelSettingsDevelopmentBuilder name(final OptionalNull<String> name) {
        this.name = name;
        return this;
    }

    public BitbucketBranchingModelSettingsDevelopmentBuilder useMainbranch(final Boolean useMainbranch) {
        this.useMainbranch = useMainbranch;
        return this;
    }

    public BitbucketBranchingModelSettingsDevelopment build() {
        return new BitbucketBranchingModelSettingsDevelopment(isValid, name, useMainbranch);
    }
}
