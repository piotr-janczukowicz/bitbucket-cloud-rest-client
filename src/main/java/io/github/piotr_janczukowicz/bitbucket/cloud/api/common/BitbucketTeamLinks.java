package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketTeamLinks(
        @Nullable BitbucketLink avatar,
        @Nullable BitbucketLink self,
        @Nullable BitbucketLink html,
        @Nullable BitbucketLink members,
        @Nullable BitbucketLink projects,
        @Nullable BitbucketLink repositories,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS =
            Set.of("avatar", "self", "html", "members", "projects", "repositories");

    public BitbucketTeamLinks {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
