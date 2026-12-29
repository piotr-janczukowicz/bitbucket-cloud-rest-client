package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketBranchingModelBranchType(BitbucketBranchingModelBranchTypeKind kind, String prefix) {
    public BitbucketBranchingModelBranchType {
        requireNonNull(kind, "kind");
        requireNonNull(prefix, "prefix");
    }
}
