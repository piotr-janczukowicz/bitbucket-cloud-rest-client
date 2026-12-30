package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketUser(
        @Nullable String type,
        @Nullable BitbucketUserLinks links,
        @Nullable Instant createdOn,
        @Nullable String displayName,
        @Nullable String uuid,
        @Nullable String accountId,
        @Nullable String accountStatus,
        @JsonProperty("has_2fa_enabled") @Nullable Boolean has2faEnabled,
        @Nullable String nickname,
        @Nullable Boolean isStaff,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS = Set.of(
            "type",
            "links",
            "created_on",
            "display_name",
            "uuid",
            "account_id",
            "account_status",
            "has_2fa_enabled",
            "nickname",
            "is_staff");

    public BitbucketUser {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
