package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketProjectLinks;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketTeam;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCreateProjectPayload(
        @Nullable String type,
        @Nullable BitbucketProjectLinks links,
        @Nullable String uuid,
        @Nullable String key,
        @Nullable BitbucketTeam owner,
        @Nullable String name,
        @Nullable String description,
        @Nullable Boolean isPrivate,
        @Nullable Instant createdOn,
        @Nullable Instant updatedOn,
        @Nullable Boolean hasPubliclyVisibleRepos,
        @Nullable Boolean enforcedSignedCommits,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS = Set.of(
            "type",
            "links",
            "uuid",
            "key",
            "owner",
            "name",
            "description",
            "is_private",
            "created_on",
            "updated_on",
            "has_publicly_visible_repos",
            "enforced_signed_commits");

    public BitbucketCreateProjectPayload {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key2 : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key2)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key2);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
