package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPullRequestEndpointBranch(
        @Nullable String name,
        @Nullable List<BitbucketPullRequestEndpointBranchMergeStrategy> mergeStrategies,
        @Nullable String defaultMergeStrategy) {
    public BitbucketPullRequestEndpointBranch {
        mergeStrategies = ListUtils.copy(mergeStrategies);
    }
}
