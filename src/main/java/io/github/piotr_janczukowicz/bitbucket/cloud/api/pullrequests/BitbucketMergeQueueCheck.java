package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketMergeQueue;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record BitbucketMergeQueueCheck(
        BitbucketMergeQueueCheckType type,
        BitbucketMergeQueueCheckStatus status,
        boolean required,
        boolean blocking,
        boolean queued,
        BitbucketMergeQueue mergeQueue,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties)
        implements BitbucketPullRequestMergeabilityCheck {
    public BitbucketMergeQueueCheck {
        requireNonNull(type, "type");
        requireNonNull(status, "status");
        requireNonNull(mergeQueue, "mergeQueue");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
