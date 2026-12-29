package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketGetOidcKeysResponseKey(
        @Nullable String kty,
        @Nullable String kid,
        @Nullable String use,
        @Nullable String alg,
        @Nullable String n,
        @Nullable String e,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketGetOidcKeysResponseKey {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
