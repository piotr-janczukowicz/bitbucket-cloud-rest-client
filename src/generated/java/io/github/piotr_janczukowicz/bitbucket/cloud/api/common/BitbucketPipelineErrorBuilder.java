package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineErrorBuilder {

    private String type;
    private String key;
    private String message;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineErrorBuilder() {}

    public static BitbucketPipelineErrorBuilder builder() {
        return new BitbucketPipelineErrorBuilder();
    }

    public static BitbucketPipelineErrorBuilder builder(final BitbucketPipelineError from) {
        return new BitbucketPipelineErrorBuilder()
                .type(from.type())
                .key(from.key())
                .message(from.message())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineErrorBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineErrorBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketPipelineErrorBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public BitbucketPipelineErrorBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineError build() {
        return new BitbucketPipelineError(type, key, message, additionalProperties);
    }
}
