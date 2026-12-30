package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStepStateCompletedFailedBuilder {

    private String type;
    private BitbucketPipelineStepStateCompletedFailedName name;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStepStateCompletedFailedBuilder() {}

    public static BitbucketPipelineStepStateCompletedFailedBuilder builder() {
        return new BitbucketPipelineStepStateCompletedFailedBuilder();
    }

    public static BitbucketPipelineStepStateCompletedFailedBuilder builder(final BitbucketPipelineStepStateCompletedFailed from) {
        return new BitbucketPipelineStepStateCompletedFailedBuilder()
                .type(from.type())
                .name(from.name())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStepStateCompletedFailedBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStepStateCompletedFailedBuilder name(final BitbucketPipelineStepStateCompletedFailedName name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStepStateCompletedFailedBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStepStateCompletedFailed build() {
        return new BitbucketPipelineStepStateCompletedFailed(type, name, additionalProperties);
    }
}
