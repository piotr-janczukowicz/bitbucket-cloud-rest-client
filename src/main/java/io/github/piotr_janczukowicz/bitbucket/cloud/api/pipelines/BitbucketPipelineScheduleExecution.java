package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(
            value = BitbucketPipelineScheduleExecutionExecuted.class,
            name = "pipeline_schedule_execution_executed"),
    @JsonSubTypes.Type(
            value = BitbucketPipelineScheduleExecutionErrored.class,
            name = "pipeline_schedule_execution_errored")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = BitbucketPipelineScheduleExecutionUnknown.class)
public sealed interface BitbucketPipelineScheduleExecution
        permits BitbucketPipelineScheduleExecutionExecuted,
                BitbucketPipelineScheduleExecutionErrored,
                BitbucketPipelineScheduleExecutionUnknown {}
