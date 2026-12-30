package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStateCompletedStoppedBuilder {

    private String type;
    private BitbucketPipelineStateCompletedStoppedName name;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStateCompletedStoppedBuilder() {}

    public static BitbucketPipelineStateCompletedStoppedBuilder builder() {
        return new BitbucketPipelineStateCompletedStoppedBuilder();
    }

    public static BitbucketPipelineStateCompletedStoppedBuilder builder(final BitbucketPipelineStateCompletedStopped from) {
        return new BitbucketPipelineStateCompletedStoppedBuilder()
                .type(from.type())
                .name(from.name())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStateCompletedStoppedBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStateCompletedStoppedBuilder name(final BitbucketPipelineStateCompletedStoppedName name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStateCompletedStoppedBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStateCompletedStopped build() {
        return new BitbucketPipelineStateCompletedStopped(type, name, additionalProperties);
    }
}
