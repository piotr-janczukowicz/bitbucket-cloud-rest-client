package io.github.piotr_janczukowicz.bitbucket.cloud.api.ssh;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketUpdateSshKeyPayload(
        @Nullable String type,
        @Nullable String uuid,
        @Nullable String key,
        @Nullable String comment,
        @Nullable String label,
        @Nullable Instant createdOn,
        @Nullable Instant lastUsed,
        @Nullable BitbucketSshAccountKeyLinks links,
        @Nullable BitbucketAccount owner,
        @Nullable OptionalNull<Instant> expiresOn,
        @Nullable String fingerprint,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS = Set.of(
            "type",
            "uuid",
            "key",
            "comment",
            "label",
            "created_on",
            "last_used",
            "links",
            "owner",
            "expires_on",
            "fingerprint");

    public BitbucketUpdateSshKeyPayload {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String name : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(name)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + name);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
