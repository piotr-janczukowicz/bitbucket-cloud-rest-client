package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStepStatePendingStageBuilder {

    private BitbucketPipelineStepStatePendingStageName name;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStepStatePendingStageBuilder() {}

    public static BitbucketPipelineStepStatePendingStageBuilder builder() {
        return new BitbucketPipelineStepStatePendingStageBuilder();
    }

    public static BitbucketPipelineStepStatePendingStageBuilder builder(final BitbucketPipelineStepStatePendingStage from) {
        return new BitbucketPipelineStepStatePendingStageBuilder()
                .name(from.name())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStepStatePendingStageBuilder name(final BitbucketPipelineStepStatePendingStageName name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStepStatePendingStageBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStepStatePendingStage build() {
        return new BitbucketPipelineStepStatePendingStage(name, additionalProperties);
    }
}
