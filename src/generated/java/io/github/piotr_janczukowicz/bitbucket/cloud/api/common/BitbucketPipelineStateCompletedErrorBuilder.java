package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStateCompletedErrorBuilder {

    private String type;
    private BitbucketPipelineStateCompletedErrorName name;
    private BitbucketPipelineError error;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStateCompletedErrorBuilder() {}

    public static BitbucketPipelineStateCompletedErrorBuilder builder() {
        return new BitbucketPipelineStateCompletedErrorBuilder();
    }

    public static BitbucketPipelineStateCompletedErrorBuilder builder(final BitbucketPipelineStateCompletedError from) {
        return new BitbucketPipelineStateCompletedErrorBuilder()
                .type(from.type())
                .name(from.name())
                .error(from.error())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStateCompletedErrorBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStateCompletedErrorBuilder name(final BitbucketPipelineStateCompletedErrorName name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStateCompletedErrorBuilder error(final BitbucketPipelineError error) {
        this.error = error;
        return this;
    }

    public BitbucketPipelineStateCompletedErrorBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStateCompletedError build() {
        return new BitbucketPipelineStateCompletedError(type, name, error, additionalProperties);
    }
}
