package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketDeployment(
        @Nullable String type,
        @Nullable String uuid,
        @Nullable BitbucketDeploymentState state,
        @Nullable BitbucketDeploymentEnvironment environment,
        @Nullable BitbucketDeploymentRelease release,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketDeployment {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
