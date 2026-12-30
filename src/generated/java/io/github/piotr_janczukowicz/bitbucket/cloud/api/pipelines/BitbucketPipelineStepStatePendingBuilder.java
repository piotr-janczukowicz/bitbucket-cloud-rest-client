package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStepStatePendingBuilder {

    private String type;
    private BitbucketPipelineStepStatePendingName name;
    private BitbucketPipelineStepStatePendingStage stage;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStepStatePendingBuilder() {}

    public static BitbucketPipelineStepStatePendingBuilder builder() {
        return new BitbucketPipelineStepStatePendingBuilder();
    }

    public static BitbucketPipelineStepStatePendingBuilder builder(final BitbucketPipelineStepStatePending from) {
        return new BitbucketPipelineStepStatePendingBuilder()
                .type(from.type())
                .name(from.name())
                .stage(from.stage())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStepStatePendingBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStepStatePendingBuilder name(final BitbucketPipelineStepStatePendingName name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStepStatePendingBuilder stage(final BitbucketPipelineStepStatePendingStage stage) {
        this.stage = stage;
        return this;
    }

    public BitbucketPipelineStepStatePendingBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStepStatePending build() {
        return new BitbucketPipelineStepStatePending(type, name, stage, additionalProperties);
    }
}
