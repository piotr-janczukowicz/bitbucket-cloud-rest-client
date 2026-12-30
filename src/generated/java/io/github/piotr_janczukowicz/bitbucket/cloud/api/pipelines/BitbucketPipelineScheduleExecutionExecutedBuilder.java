package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipeline;
import java.util.Map;

@Generated
public final class BitbucketPipelineScheduleExecutionExecutedBuilder {

    private String type;
    private BitbucketPipeline pipeline;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineScheduleExecutionExecutedBuilder() {}

    public static BitbucketPipelineScheduleExecutionExecutedBuilder builder() {
        return new BitbucketPipelineScheduleExecutionExecutedBuilder();
    }

    public static BitbucketPipelineScheduleExecutionExecutedBuilder builder(final BitbucketPipelineScheduleExecutionExecuted from) {
        return new BitbucketPipelineScheduleExecutionExecutedBuilder()
                .type(from.type())
                .pipeline(from.pipeline())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineScheduleExecutionExecutedBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineScheduleExecutionExecutedBuilder pipeline(final BitbucketPipeline pipeline) {
        this.pipeline = pipeline;
        return this;
    }

    public BitbucketPipelineScheduleExecutionExecutedBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineScheduleExecutionExecuted build() {
        return new BitbucketPipelineScheduleExecutionExecuted(type, pipeline, additionalProperties);
    }
}
