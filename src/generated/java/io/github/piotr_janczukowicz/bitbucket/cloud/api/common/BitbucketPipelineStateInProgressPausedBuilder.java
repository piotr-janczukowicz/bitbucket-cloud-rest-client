package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStateInProgressPausedBuilder {

    private String type;
    private BitbucketPipelineStateInProgressPausedName name;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStateInProgressPausedBuilder() {}

    public static BitbucketPipelineStateInProgressPausedBuilder builder() {
        return new BitbucketPipelineStateInProgressPausedBuilder();
    }

    public static BitbucketPipelineStateInProgressPausedBuilder builder(final BitbucketPipelineStateInProgressPaused from) {
        return new BitbucketPipelineStateInProgressPausedBuilder()
                .type(from.type())
                .name(from.name())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStateInProgressPausedBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStateInProgressPausedBuilder name(final BitbucketPipelineStateInProgressPausedName name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStateInProgressPausedBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStateInProgressPaused build() {
        return new BitbucketPipelineStateInProgressPaused(type, name, additionalProperties);
    }
}
