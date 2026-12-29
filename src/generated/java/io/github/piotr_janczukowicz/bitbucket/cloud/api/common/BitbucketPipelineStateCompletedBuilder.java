package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStateCompletedBuilder {

    private String type;
    private BitbucketPipelineStateCompletedName name;
    private BitbucketPipelineStateCompletedResult result;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStateCompletedBuilder() {}

    public static BitbucketPipelineStateCompletedBuilder builder() {
        return new BitbucketPipelineStateCompletedBuilder();
    }

    public static BitbucketPipelineStateCompletedBuilder builder(final BitbucketPipelineStateCompleted from) {
        return new BitbucketPipelineStateCompletedBuilder()
                .type(from.type())
                .name(from.name())
                .result(from.result())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStateCompletedBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStateCompletedBuilder name(final BitbucketPipelineStateCompletedName name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStateCompletedBuilder result(final BitbucketPipelineStateCompletedResult result) {
        this.result = result;
        return this;
    }

    public BitbucketPipelineStateCompletedBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStateCompleted build() {
        return new BitbucketPipelineStateCompleted(type, name, result, additionalProperties);
    }
}
