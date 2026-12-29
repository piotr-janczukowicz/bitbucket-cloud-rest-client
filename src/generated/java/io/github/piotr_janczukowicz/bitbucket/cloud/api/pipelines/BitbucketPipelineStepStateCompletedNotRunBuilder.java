package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStepStateCompletedNotRunBuilder {

    private String type;
    private BitbucketPipelineStepStateCompletedNotRunName name;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStepStateCompletedNotRunBuilder() {}

    public static BitbucketPipelineStepStateCompletedNotRunBuilder builder() {
        return new BitbucketPipelineStepStateCompletedNotRunBuilder();
    }

    public static BitbucketPipelineStepStateCompletedNotRunBuilder builder(final BitbucketPipelineStepStateCompletedNotRun from) {
        return new BitbucketPipelineStepStateCompletedNotRunBuilder()
                .type(from.type())
                .name(from.name())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStepStateCompletedNotRunBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStepStateCompletedNotRunBuilder name(final BitbucketPipelineStepStateCompletedNotRunName name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStepStateCompletedNotRunBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStepStateCompletedNotRun build() {
        return new BitbucketPipelineStepStateCompletedNotRun(type, name, additionalProperties);
    }
}
