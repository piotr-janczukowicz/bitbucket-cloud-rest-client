package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStateCompletedSuccessfulBuilder {

    private String type;
    private BitbucketPipelineStateCompletedSuccessfulName name;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStateCompletedSuccessfulBuilder() {}

    public static BitbucketPipelineStateCompletedSuccessfulBuilder builder() {
        return new BitbucketPipelineStateCompletedSuccessfulBuilder();
    }

    public static BitbucketPipelineStateCompletedSuccessfulBuilder builder(final BitbucketPipelineStateCompletedSuccessful from) {
        return new BitbucketPipelineStateCompletedSuccessfulBuilder()
                .type(from.type())
                .name(from.name())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStateCompletedSuccessfulBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStateCompletedSuccessfulBuilder name(final BitbucketPipelineStateCompletedSuccessfulName name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStateCompletedSuccessfulBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStateCompletedSuccessful build() {
        return new BitbucketPipelineStateCompletedSuccessful(type, name, additionalProperties);
    }
}
