package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record BitbucketStandardMergeCheck(
        BitbucketStandardMergeCheckType type,
        BitbucketStandardMergeCheckStatus status,
        boolean required,
        boolean blocking,
        Map<String, Object> check,
        Map<String, Object> requirement,
        Map<String, Object> observed,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties)
        implements BitbucketPullRequestMergeabilityCheck {
    public BitbucketStandardMergeCheck {
        requireNonNull(type, "type");
        requireNonNull(status, "status");
        requireNonNull(check, "check");
        requireNonNull(requirement, "requirement");
        requireNonNull(observed, "observed");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
