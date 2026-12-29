package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketAccount(
        @Nullable String type,
        @Nullable BitbucketTeamLinks links,
        @Nullable Instant createdOn,
        @Nullable String displayName,
        @Nullable String uuid,
        @Nullable String accountId,
        @Nullable String accountStatus,
        @Nullable String kind,
        @JsonProperty("has_2fa_enabled") @Nullable Boolean has2faEnabled,
        @Nullable String nickname,
        @Nullable Boolean isStaff,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketAccount {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
