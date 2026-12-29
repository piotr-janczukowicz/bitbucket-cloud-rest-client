package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketMergeQueue(
        @Nullable String type,
        String uuid,
        String name,
        String state,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketMergeQueue {
        requireNonNull(uuid, "uuid");
        requireNonNull(name, "name");
        requireNonNull(state, "state");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
