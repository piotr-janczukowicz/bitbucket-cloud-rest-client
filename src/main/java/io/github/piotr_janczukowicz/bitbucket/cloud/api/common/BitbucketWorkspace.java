package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record BitbucketWorkspace(
        @Nullable String type,
        @Nullable BitbucketWorkspaceLinks links,
        @Nullable String uuid,
        @Nullable String name,
        @Nullable String slug,
        @Nullable Boolean isPrivate,
        @Nullable Boolean isPersonal,
        @Nullable Boolean enforcedSignedCommits,
        @Nullable Boolean isPrivacyEnforced,
        @Nullable BitbucketWorkspaceForkingMode forkingMode,
        @Nullable Instant createdOn,
        @Nullable Instant updatedOn,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties)
        implements BitbucketWebhookSubscriptionSubject {
    private static final Set<String> NAMED_KEYS = Set.of(
            "type",
            "links",
            "uuid",
            "name",
            "slug",
            "is_private",
            "is_personal",
            "enforced_signed_commits",
            "is_privacy_enforced",
            "forking_mode",
            "created_on",
            "updated_on");

    public BitbucketWorkspace {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
