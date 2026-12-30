package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketProject;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCreateProjectDeployKeyPayload(
        @Nullable String type,
        @Nullable String key,
        @Nullable BitbucketProject project,
        @Nullable String comment,
        @Nullable String label,
        @Nullable Instant addedOn,
        @Nullable OptionalNull<Instant> lastUsed,
        @Nullable BitbucketProjectDeployKeyLinks links,
        @Nullable BitbucketAccount createdBy,
        @Nullable Long id,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS =
            Set.of("type", "key", "project", "comment", "label", "added_on", "last_used", "links", "created_by", "id");

    public BitbucketCreateProjectDeployKeyPayload {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String name : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(name)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + name);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
