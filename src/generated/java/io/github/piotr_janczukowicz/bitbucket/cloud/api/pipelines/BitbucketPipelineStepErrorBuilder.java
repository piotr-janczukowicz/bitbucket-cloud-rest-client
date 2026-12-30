package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStepErrorBuilder {

    private String type;
    private String key;
    private String message;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStepErrorBuilder() {}

    public static BitbucketPipelineStepErrorBuilder builder() {
        return new BitbucketPipelineStepErrorBuilder();
    }

    public static BitbucketPipelineStepErrorBuilder builder(final BitbucketPipelineStepError from) {
        return new BitbucketPipelineStepErrorBuilder()
                .type(from.type())
                .key(from.key())
                .message(from.message())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStepErrorBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStepErrorBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketPipelineStepErrorBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public BitbucketPipelineStepErrorBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStepError build() {
        return new BitbucketPipelineStepError(type, key, message, additionalProperties);
    }
}
