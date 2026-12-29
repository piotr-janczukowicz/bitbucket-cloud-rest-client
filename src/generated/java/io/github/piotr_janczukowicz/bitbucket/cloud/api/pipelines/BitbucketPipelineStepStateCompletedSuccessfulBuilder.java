package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStepStateCompletedSuccessfulBuilder {

    private String type;
    private BitbucketPipelineStepStateCompletedSuccessfulName name;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStepStateCompletedSuccessfulBuilder() {}

    public static BitbucketPipelineStepStateCompletedSuccessfulBuilder builder() {
        return new BitbucketPipelineStepStateCompletedSuccessfulBuilder();
    }

    public static BitbucketPipelineStepStateCompletedSuccessfulBuilder builder(final BitbucketPipelineStepStateCompletedSuccessful from) {
        return new BitbucketPipelineStepStateCompletedSuccessfulBuilder()
                .type(from.type())
                .name(from.name())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStepStateCompletedSuccessfulBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStepStateCompletedSuccessfulBuilder name(final BitbucketPipelineStepStateCompletedSuccessfulName name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStepStateCompletedSuccessfulBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStepStateCompletedSuccessful build() {
        return new BitbucketPipelineStepStateCompletedSuccessful(type, name, additionalProperties);
    }
}
