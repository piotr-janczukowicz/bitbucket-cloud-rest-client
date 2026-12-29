package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketUpdateRepositoryPipelineKeyPairPayload(
        @Nullable String type,
        @Nullable String privateKey,
        @Nullable String publicKey,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS = Set.of("type", "private_key", "public_key");

    public BitbucketUpdateRepositoryPipelineKeyPairPayload {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code privateKey} redacted
     */
    @Override
    public String toString() {
        return "BitbucketUpdateRepositoryPipelineKeyPairPayload[type=" + type + ", privateKey=<redacted>, publicKey="
                + publicKey + ", additionalProperties=" + additionalProperties + "]";
    }
}
