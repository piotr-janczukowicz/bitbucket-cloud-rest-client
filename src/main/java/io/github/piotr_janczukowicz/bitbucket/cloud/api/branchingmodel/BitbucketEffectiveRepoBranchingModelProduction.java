package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketBranch;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketEffectiveRepoBranchingModelProduction(
        @Nullable BitbucketBranch branch, String name, boolean useMainbranch) {
    public BitbucketEffectiveRepoBranchingModelProduction {
        requireNonNull(name, "name");
    }
}
