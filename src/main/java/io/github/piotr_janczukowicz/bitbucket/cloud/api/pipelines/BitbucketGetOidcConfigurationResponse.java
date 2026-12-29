package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketGetOidcConfigurationResponse(
        @Nullable String issuer,
        @Nullable String jwksUri,
        @Nullable List<String> responseTypesSupported,
        @Nullable List<String> subjectTypesSupported,
        @Nullable List<String> idTokenSigningAlgValuesSupported,
        @Nullable List<String> claimsSupported,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketGetOidcConfigurationResponse {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
