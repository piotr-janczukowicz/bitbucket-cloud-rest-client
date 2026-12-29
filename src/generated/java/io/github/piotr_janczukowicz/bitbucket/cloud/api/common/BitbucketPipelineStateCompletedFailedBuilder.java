package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStateCompletedFailedBuilder {

    private String type;
    private BitbucketPipelineStateCompletedFailedName name;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStateCompletedFailedBuilder() {}

    public static BitbucketPipelineStateCompletedFailedBuilder builder() {
        return new BitbucketPipelineStateCompletedFailedBuilder();
    }

    public static BitbucketPipelineStateCompletedFailedBuilder builder(final BitbucketPipelineStateCompletedFailed from) {
        return new BitbucketPipelineStateCompletedFailedBuilder()
                .type(from.type())
                .name(from.name())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStateCompletedFailedBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStateCompletedFailedBuilder name(final BitbucketPipelineStateCompletedFailedName name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStateCompletedFailedBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStateCompletedFailed build() {
        return new BitbucketPipelineStateCompletedFailed(type, name, additionalProperties);
    }
}
