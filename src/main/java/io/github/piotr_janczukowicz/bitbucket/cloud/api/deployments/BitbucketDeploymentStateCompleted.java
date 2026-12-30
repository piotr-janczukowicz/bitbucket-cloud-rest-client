package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record BitbucketDeploymentStateCompleted(
        @Nullable String type,
        @Nullable BitbucketDeploymentStateCompletedName name,
        @Nullable String url,
        @Nullable BitbucketAccount deployer,
        @Nullable BitbucketDeploymentStateCompletedStatus status,
        @Nullable Instant startDate,
        @Nullable Instant completionDate,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties)
        implements BitbucketDeploymentState {
    public BitbucketDeploymentStateCompleted {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
