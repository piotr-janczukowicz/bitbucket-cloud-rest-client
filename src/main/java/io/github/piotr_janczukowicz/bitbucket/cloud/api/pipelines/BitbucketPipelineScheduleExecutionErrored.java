package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineError;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record BitbucketPipelineScheduleExecutionErrored(
        @Nullable String type,
        @Nullable BitbucketPipelineError error,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties)
        implements BitbucketPipelineScheduleExecution {
    public BitbucketPipelineScheduleExecutionErrored {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
