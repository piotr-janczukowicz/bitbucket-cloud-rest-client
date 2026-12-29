package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStateInProgressRunningBuilder {

    private String type;
    private BitbucketPipelineStateInProgressRunningName name;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStateInProgressRunningBuilder() {}

    public static BitbucketPipelineStateInProgressRunningBuilder builder() {
        return new BitbucketPipelineStateInProgressRunningBuilder();
    }

    public static BitbucketPipelineStateInProgressRunningBuilder builder(final BitbucketPipelineStateInProgressRunning from) {
        return new BitbucketPipelineStateInProgressRunningBuilder()
                .type(from.type())
                .name(from.name())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStateInProgressRunningBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStateInProgressRunningBuilder name(final BitbucketPipelineStateInProgressRunningName name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStateInProgressRunningBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStateInProgressRunning build() {
        return new BitbucketPipelineStateInProgressRunning(type, name, additionalProperties);
    }
}
