package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPipelineError(
        @Nullable String type,
        @Nullable String key,
        @Nullable String message,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS = Set.of("type", "key", "message");

    public BitbucketPipelineError {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String name : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(name)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + name);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
