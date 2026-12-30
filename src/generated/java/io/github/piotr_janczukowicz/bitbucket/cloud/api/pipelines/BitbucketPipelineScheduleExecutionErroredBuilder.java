package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineError;
import java.util.Map;

@Generated
public final class BitbucketPipelineScheduleExecutionErroredBuilder {

    private String type;
    private BitbucketPipelineError error;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineScheduleExecutionErroredBuilder() {}

    public static BitbucketPipelineScheduleExecutionErroredBuilder builder() {
        return new BitbucketPipelineScheduleExecutionErroredBuilder();
    }

    public static BitbucketPipelineScheduleExecutionErroredBuilder builder(final BitbucketPipelineScheduleExecutionErrored from) {
        return new BitbucketPipelineScheduleExecutionErroredBuilder()
                .type(from.type())
                .error(from.error())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineScheduleExecutionErroredBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineScheduleExecutionErroredBuilder error(final BitbucketPipelineError error) {
        this.error = error;
        return this;
    }

    public BitbucketPipelineScheduleExecutionErroredBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineScheduleExecutionErrored build() {
        return new BitbucketPipelineScheduleExecutionErrored(type, error, additionalProperties);
    }
}
