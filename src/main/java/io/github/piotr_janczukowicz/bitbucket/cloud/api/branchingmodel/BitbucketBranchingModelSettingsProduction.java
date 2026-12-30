package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketBranchingModelSettingsProduction(
        @Nullable Boolean isValid,
        @Nullable OptionalNull<String> name,
        @Nullable Boolean useMainbranch,
        @Nullable Boolean enabled) {}
