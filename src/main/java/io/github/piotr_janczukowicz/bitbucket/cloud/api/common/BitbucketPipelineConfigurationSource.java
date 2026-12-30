package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPipelineConfigurationSource(String source, String uri) {
    public BitbucketPipelineConfigurationSource {
        requireNonNull(source, "source");
        requireNonNull(uri, "uri");
    }
}
