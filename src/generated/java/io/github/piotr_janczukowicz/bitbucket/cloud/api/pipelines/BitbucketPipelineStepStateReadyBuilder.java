package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStepStateReadyBuilder {

    private String type;
    private BitbucketPipelineStepStateReadyName name;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStepStateReadyBuilder() {}

    public static BitbucketPipelineStepStateReadyBuilder builder() {
        return new BitbucketPipelineStepStateReadyBuilder();
    }

    public static BitbucketPipelineStepStateReadyBuilder builder(final BitbucketPipelineStepStateReady from) {
        return new BitbucketPipelineStepStateReadyBuilder()
                .type(from.type())
                .name(from.name())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStepStateReadyBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStepStateReadyBuilder name(final BitbucketPipelineStepStateReadyName name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStepStateReadyBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStepStateReady build() {
        return new BitbucketPipelineStepStateReady(type, name, additionalProperties);
    }
}
