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
public record BitbucketDeploymentStateInProgress(
        @Nullable String type,
        @Nullable BitbucketDeploymentStateInProgressName name,
        @Nullable String url,
        @Nullable BitbucketAccount deployer,
        @Nullable Instant startDate,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties)
        implements BitbucketDeploymentState {
    public BitbucketDeploymentStateInProgress {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
