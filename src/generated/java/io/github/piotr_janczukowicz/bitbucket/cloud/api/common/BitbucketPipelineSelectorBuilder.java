package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineSelectorBuilder {

    private BitbucketPipelineSelectorType type;
    private String pattern;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineSelectorBuilder() {}

    public static BitbucketPipelineSelectorBuilder builder() {
        return new BitbucketPipelineSelectorBuilder();
    }

    public static BitbucketPipelineSelectorBuilder builder(final BitbucketPipelineSelector from) {
        return new BitbucketPipelineSelectorBuilder()
                .type(from.type())
                .pattern(from.pattern())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineSelectorBuilder type(final BitbucketPipelineSelectorType type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineSelectorBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public BitbucketPipelineSelectorBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineSelector build() {
        return new BitbucketPipelineSelector(type, pattern, additionalProperties);
    }
}
