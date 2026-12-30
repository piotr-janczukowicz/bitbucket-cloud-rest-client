package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStepStateCompletedBuilder {

    private String type;
    private BitbucketPipelineStepStateCompletedName name;
    private BitbucketPipelineStepStateCompletedResult result;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStepStateCompletedBuilder() {}

    public static BitbucketPipelineStepStateCompletedBuilder builder() {
        return new BitbucketPipelineStepStateCompletedBuilder();
    }

    public static BitbucketPipelineStepStateCompletedBuilder builder(final BitbucketPipelineStepStateCompleted from) {
        return new BitbucketPipelineStepStateCompletedBuilder()
                .type(from.type())
                .name(from.name())
                .result(from.result())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStepStateCompletedBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStepStateCompletedBuilder name(final BitbucketPipelineStepStateCompletedName name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStepStateCompletedBuilder result(final BitbucketPipelineStepStateCompletedResult result) {
        this.result = result;
        return this;
    }

    public BitbucketPipelineStepStateCompletedBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStepStateCompleted build() {
        return new BitbucketPipelineStepStateCompleted(type, name, result, additionalProperties);
    }
}
