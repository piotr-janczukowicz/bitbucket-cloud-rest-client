package io.github.piotr_janczukowicz.bitbucket.cloud.api.gpg;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireUniqueItems;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCreateGpgKeyPayload(
        @Nullable String type,
        @Nullable BitbucketAccount owner,
        @Nullable String key,
        @Nullable String keyId,
        @Nullable String fingerprint,
        @Nullable String parentFingerprint,
        @Nullable String name,
        @Nullable OptionalNull<Instant> expiresOn,
        @Nullable Instant createdOn,
        @Nullable Instant addedOn,
        @Nullable Instant lastUsed,
        @Nullable List<BitbucketGpgAccountKey> subkeys,
        @Nullable BitbucketGpgAccountKeyLinks links,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS = Set.of(
            "type",
            "owner",
            "key",
            "key_id",
            "fingerprint",
            "parent_fingerprint",
            "name",
            "expires_on",
            "created_on",
            "added_on",
            "last_used",
            "subkeys",
            "links");

    public BitbucketCreateGpgKeyPayload {
        subkeys = ListUtils.copy(requireUniqueItems(subkeys, "subkeys"));
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key2 : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key2)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key2);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
