package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPipelineSshPublicKey(
        @Nullable String type,
        @Nullable String keyType,
        @Nullable String key,
        @Nullable String md5Fingerprint,
        @Nullable String sha256Fingerprint,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS =
            Set.of("type", "key_type", "key", "md5_fingerprint", "sha256_fingerprint");

    public BitbucketPipelineSshPublicKey {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String name : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(name)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + name);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
