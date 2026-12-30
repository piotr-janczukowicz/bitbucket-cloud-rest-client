package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record BitbucketPipelineRefTarget(
        @Nullable String type,
        @Nullable BitbucketPipelineRefTargetRefType refType,
        @Nullable String refName,
        @Nullable BitbucketCommit commit,
        @Nullable BitbucketPipelineSelector selector,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties)
        implements BitbucketPipelineTarget {
    private static final Set<String> NAMED_KEYS = Set.of("type", "ref_type", "ref_name", "commit", "selector");

    public BitbucketPipelineRefTarget {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
