package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineSelector;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCreateRepositoryPipelineScheduleTarget(
        BitbucketPipelineSelector selector,
        String refName,
        BitbucketCreateRepositoryPipelineScheduleTargetRefType refType) {
    public BitbucketCreateRepositoryPipelineScheduleTarget {
        requireNonNull(selector, "selector");
        requireNonNull(refName, "refName");
        requireNonNull(refType, "refType");
    }
}
