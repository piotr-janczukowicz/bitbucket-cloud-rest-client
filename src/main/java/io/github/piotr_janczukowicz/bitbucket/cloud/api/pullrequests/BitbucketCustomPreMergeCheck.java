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
public record BitbucketCustomPreMergeCheck(
        BitbucketCustomPreMergeCheckType type,
        BitbucketCustomPreMergeCheckStatus status,
        boolean required,
        boolean blocking,
        Map<String, Object> check,
        @Nullable String uuid,
        @Nullable String message,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties)
        implements BitbucketPullRequestMergeabilityCheck {
    public BitbucketCustomPreMergeCheck {
        requireNonNull(type, "type");
        requireNonNull(status, "status");
        requireNonNull(check, "check");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
