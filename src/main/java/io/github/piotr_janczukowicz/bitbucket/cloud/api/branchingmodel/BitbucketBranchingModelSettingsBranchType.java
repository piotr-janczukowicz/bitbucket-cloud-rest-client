package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketBranchingModelSettingsBranchType(
        @Nullable Boolean enabled,
        BitbucketBranchingModelSettingsBranchTypeKind kind,
        @Nullable String prefix) {
    public BitbucketBranchingModelSettingsBranchType {
        requireNonNull(kind, "kind");
    }
}
