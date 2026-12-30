package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStepStateInProgressBuilder {

    private String type;
    private BitbucketPipelineStepStateInProgressName name;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStepStateInProgressBuilder() {}

    public static BitbucketPipelineStepStateInProgressBuilder builder() {
        return new BitbucketPipelineStepStateInProgressBuilder();
    }

    public static BitbucketPipelineStepStateInProgressBuilder builder(final BitbucketPipelineStepStateInProgress from) {
        return new BitbucketPipelineStepStateInProgressBuilder()
                .type(from.type())
                .name(from.name())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStepStateInProgressBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStepStateInProgressBuilder name(final BitbucketPipelineStepStateInProgressName name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStepStateInProgressBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStepStateInProgress build() {
        return new BitbucketPipelineStepStateInProgress(type, name, additionalProperties);
    }
}
