package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPipelineRunnerOauthClient(
        @Nullable String type,
        @Nullable String id,
        @Nullable String secret,
        @Nullable String tokenEndpoint,
        @Nullable String audience,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS = Set.of("type", "id", "secret", "token_endpoint", "audience");

    public BitbucketPipelineRunnerOauthClient {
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
     * @return text with {@code secret}, {@code tokenEndpoint} redacted
     */
    @Override
    public String toString() {
        return "BitbucketPipelineRunnerOauthClient[type=" + type + ", id=" + id
                + ", secret=<redacted>, tokenEndpoint=<redacted>, audience=" + audience + ", additionalProperties="
                + additionalProperties + "]";
    }
}
