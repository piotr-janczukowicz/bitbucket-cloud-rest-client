package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineRefTarget;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPipelineSchedule(
        @Nullable String type,
        @Nullable String uuid,
        @Nullable Boolean enabled,
        @Nullable BitbucketPipelineRefTarget target,
        @Nullable String cronPattern,
        @Nullable Instant createdOn,
        @Nullable Instant updatedOn,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketPipelineSchedule {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
