package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCreateRepositoryRunnerPayload(
        @Nullable String type,
        @Nullable String uuid,
        @Nullable String name,
        @Nullable List<String> labels,
        @Nullable BitbucketPipelineRunnerState state,
        @Nullable Instant createdOn,
        @Nullable Instant updatedOn,
        @Nullable BitbucketPipelineRunnerOauthClient oauthClient,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS =
            Set.of("type", "uuid", "name", "labels", "state", "created_on", "updated_on", "oauth_client");

    public BitbucketCreateRepositoryRunnerPayload {
        labels = ListUtils.copy(labels);
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
