package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record BitbucketGitMergeabilityCheck(
        BitbucketGitMergeabilityCheckType type,
        BitbucketGitMergeabilityCheckStatus status,
        boolean required,
        boolean blocking,
        @Nullable BitbucketGitMergeabilityCheckReason reason,
        @Nullable Map<String, Object> links,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties)
        implements BitbucketPullRequestMergeabilityCheck {
    public BitbucketGitMergeabilityCheck {
        requireNonNull(type, "type");
        requireNonNull(status, "status");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
