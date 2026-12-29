package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketUpdatePipelineVariableForWorkspacePayload(
        @Nullable String type,
        @Nullable String uuid,
        @Nullable String key,
        @Nullable String value,
        @Nullable Boolean secured,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS = Set.of("type", "uuid", "key", "value", "secured");

    public BitbucketUpdatePipelineVariableForWorkspacePayload {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String name : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(name)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + name);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code value} redacted
     */
    @Override
    public String toString() {
        return "BitbucketUpdatePipelineVariableForWorkspacePayload[type=" + type + ", uuid=" + uuid + ", key=" + key
                + ", value=<redacted>, secured=" + secured + ", additionalProperties=" + additionalProperties + "]";
    }
}
