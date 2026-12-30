package io.github.piotr_janczukowicz.bitbucket.cloud.api.commitstatuses;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitStatusLinks;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitStatusState;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketUpdateBuildStatusForCommitPayload(
        @Nullable String type,
        @Nullable BitbucketCommitStatusLinks links,
        String key,
        @Nullable String refname,
        @Nullable String url,
        BitbucketCommitStatusState state,
        @Nullable String name,
        @Nullable String description,
        @Nullable Instant createdOn,
        @Nullable Instant updatedOn,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS = Set.of(
            "type", "links", "key", "refname", "url", "state", "name", "description", "created_on", "updated_on");

    public BitbucketUpdateBuildStatusForCommitPayload {
        requireNonNull(key, "key");
        requireNonNull(state, "state");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key2 : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key2)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key2);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
