package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPipelineCache(
        @Nullable String type,
        @Nullable String uuid,
        @Nullable String pipelineUuid,
        @Nullable String stepUuid,
        @Nullable String name,
        @Nullable String keyHash,
        @Nullable String path,
        @Nullable Long fileSizeBytes,
        @Nullable Instant createdOn,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketPipelineCache {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
