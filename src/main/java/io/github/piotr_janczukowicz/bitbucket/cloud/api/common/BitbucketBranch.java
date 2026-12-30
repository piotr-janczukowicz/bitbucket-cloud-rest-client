package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record BitbucketBranch(
        @Nullable String type,
        @Nullable BitbucketBranchLinks links,
        @Nullable String name,
        @Nullable BitbucketCommit target,
        @Nullable List<BitbucketBranchMergeStrategy> mergeStrategies,
        @Nullable String defaultMergeStrategy,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties)
        implements BitbucketRef {
    private static final Set<String> NAMED_KEYS =
            Set.of("type", "links", "name", "target", "merge_strategies", "default_merge_strategy");

    public BitbucketBranch {
        mergeStrategies = ListUtils.copy(mergeStrategies);
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
