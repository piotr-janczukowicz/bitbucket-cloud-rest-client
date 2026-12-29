package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCreateEnvironmentPayload(
        @Nullable String type,
        @Nullable String uuid,
        @Nullable String name,
        @Nullable BitbucketDeploymentEnvironmentType environmentType,
        @Nullable String slug,
        @Nullable Integer rank,
        @Nullable BitbucketDeploymentEnvironmentCategory category,
        @Nullable BitbucketDeploymentEnvironmentLock lock,
        @Nullable BitbucketDeploymentEnvironmentRestrictions restrictions,
        @Nullable Boolean hidden,
        @Nullable Boolean environmentLockEnabled,
        @Nullable Boolean deploymentGateEnabled,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS = Set.of(
            "type",
            "uuid",
            "name",
            "environment_type",
            "slug",
            "rank",
            "category",
            "lock",
            "restrictions",
            "hidden",
            "environment_lock_enabled",
            "deployment_gate_enabled");

    public BitbucketCreateEnvironmentPayload {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
