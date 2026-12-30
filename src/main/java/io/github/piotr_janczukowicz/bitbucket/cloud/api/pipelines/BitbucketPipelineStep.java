package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPipelineStep(
        @Nullable String type,
        @Nullable String uuid,
        @Nullable Instant startedOn,
        @Nullable Instant completedOn,
        @Nullable BitbucketPipelineStepState state,
        @Nullable BitbucketPipelineImage image,
        @Nullable List<BitbucketPipelineCommand> setupCommands,
        @Nullable List<BitbucketPipelineCommand> scriptCommands,
        @Nullable String name,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketPipelineStep {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
