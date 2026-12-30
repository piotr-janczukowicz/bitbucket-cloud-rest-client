package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStepStateCompletedStoppedBuilder {

    private String type;
    private BitbucketPipelineStepStateCompletedStoppedName name;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStepStateCompletedStoppedBuilder() {}

    public static BitbucketPipelineStepStateCompletedStoppedBuilder builder() {
        return new BitbucketPipelineStepStateCompletedStoppedBuilder();
    }

    public static BitbucketPipelineStepStateCompletedStoppedBuilder builder(final BitbucketPipelineStepStateCompletedStopped from) {
        return new BitbucketPipelineStepStateCompletedStoppedBuilder()
                .type(from.type())
                .name(from.name())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStepStateCompletedStoppedBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStepStateCompletedStoppedBuilder name(final BitbucketPipelineStepStateCompletedStoppedName name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStepStateCompletedStoppedBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStepStateCompletedStopped build() {
        return new BitbucketPipelineStepStateCompletedStopped(type, name, additionalProperties);
    }
}
