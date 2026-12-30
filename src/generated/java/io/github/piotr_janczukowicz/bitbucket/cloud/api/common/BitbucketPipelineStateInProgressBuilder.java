package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStateInProgressBuilder {

    private String type;
    private BitbucketPipelineStateInProgressName name;
    private BitbucketPipelineStateInProgressStage stage;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStateInProgressBuilder() {}

    public static BitbucketPipelineStateInProgressBuilder builder() {
        return new BitbucketPipelineStateInProgressBuilder();
    }

    public static BitbucketPipelineStateInProgressBuilder builder(final BitbucketPipelineStateInProgress from) {
        return new BitbucketPipelineStateInProgressBuilder()
                .type(from.type())
                .name(from.name())
                .stage(from.stage())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStateInProgressBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStateInProgressBuilder name(final BitbucketPipelineStateInProgressName name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStateInProgressBuilder stage(final BitbucketPipelineStateInProgressStage stage) {
        this.stage = stage;
        return this;
    }

    public BitbucketPipelineStateInProgressBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStateInProgress build() {
        return new BitbucketPipelineStateInProgress(type, name, stage, additionalProperties);
    }
}
