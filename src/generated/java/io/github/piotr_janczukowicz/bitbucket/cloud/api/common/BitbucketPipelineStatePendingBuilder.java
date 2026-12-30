package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStatePendingBuilder {

    private String type;
    private BitbucketPipelineStatePendingName name;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStatePendingBuilder() {}

    public static BitbucketPipelineStatePendingBuilder builder() {
        return new BitbucketPipelineStatePendingBuilder();
    }

    public static BitbucketPipelineStatePendingBuilder builder(final BitbucketPipelineStatePending from) {
        return new BitbucketPipelineStatePendingBuilder()
                .type(from.type())
                .name(from.name())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStatePendingBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStatePendingBuilder name(final BitbucketPipelineStatePendingName name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStatePendingBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStatePending build() {
        return new BitbucketPipelineStatePending(type, name, additionalProperties);
    }
}
