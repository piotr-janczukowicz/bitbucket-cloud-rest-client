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
public record BitbucketPullRequestStateCheck(
        BitbucketPullRequestStateCheckType type,
        BitbucketPullRequestStateCheckStatus status,
        boolean required,
        boolean blocking,
        BitbucketPullRequestStateCheckState state,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties)
        implements BitbucketPullRequestMergeabilityCheck {
    public BitbucketPullRequestStateCheck {
        requireNonNull(type, "type");
        requireNonNull(status, "status");
        requireNonNull(state, "state");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
