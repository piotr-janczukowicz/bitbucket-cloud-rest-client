package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStepStateCompletedErrorBuilder {

    private String type;
    private BitbucketPipelineStepStateCompletedErrorName name;
    private BitbucketPipelineStepError error;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStepStateCompletedErrorBuilder() {}

    public static BitbucketPipelineStepStateCompletedErrorBuilder builder() {
        return new BitbucketPipelineStepStateCompletedErrorBuilder();
    }

    public static BitbucketPipelineStepStateCompletedErrorBuilder builder(final BitbucketPipelineStepStateCompletedError from) {
        return new BitbucketPipelineStepStateCompletedErrorBuilder()
                .type(from.type())
                .name(from.name())
                .error(from.error())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStepStateCompletedErrorBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStepStateCompletedErrorBuilder name(final BitbucketPipelineStepStateCompletedErrorName name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStepStateCompletedErrorBuilder error(final BitbucketPipelineStepError error) {
        this.error = error;
        return this;
    }

    public BitbucketPipelineStepStateCompletedErrorBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStepStateCompletedError build() {
        return new BitbucketPipelineStepStateCompletedError(type, name, error, additionalProperties);
    }
}
