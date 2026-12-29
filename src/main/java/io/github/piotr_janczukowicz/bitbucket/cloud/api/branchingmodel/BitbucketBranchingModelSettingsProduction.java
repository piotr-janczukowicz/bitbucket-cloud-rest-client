package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketBranchingModelSettingsProduction(
        @Nullable Boolean isValid,
        @Nullable String name,
        @Nullable Boolean useMainbranch,
        @Nullable Boolean enabled) {}
