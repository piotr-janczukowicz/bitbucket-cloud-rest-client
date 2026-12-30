package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCreateRepositoryPipelineSchedulePayload(
        @Nullable String type,
        BitbucketCreateRepositoryPipelineScheduleTarget target,
        @Nullable Boolean enabled,
        String cronPattern,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS = Set.of("type", "target", "enabled", "cron_pattern");

    public BitbucketCreateRepositoryPipelineSchedulePayload {
        requireNonNull(target, "target");
        requireNonNull(cronPattern, "cronPattern");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
