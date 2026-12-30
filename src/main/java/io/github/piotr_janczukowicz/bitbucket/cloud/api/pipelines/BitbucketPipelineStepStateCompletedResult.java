package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(
            value = BitbucketPipelineStepStateCompletedError.class,
            name = "pipeline_step_state_completed_error"),
    @JsonSubTypes.Type(
            value = BitbucketPipelineStepStateCompletedFailed.class,
            name = "pipeline_step_state_completed_failed"),
    @JsonSubTypes.Type(
            value = BitbucketPipelineStepStateCompletedStopped.class,
            name = "pipeline_step_state_completed_stopped"),
    @JsonSubTypes.Type(
            value = BitbucketPipelineStepStateCompletedNotRun.class,
            name = "pipeline_step_state_completed_not_run"),
    @JsonSubTypes.Type(
            value = BitbucketPipelineStepStateCompletedExpired.class,
            name = "pipeline_step_state_completed_expired"),
    @JsonSubTypes.Type(
            value = BitbucketPipelineStepStateCompletedSuccessful.class,
            name = "pipeline_step_state_completed_successful")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = BitbucketPipelineStepStateCompletedResultUnknown.class)
public sealed interface BitbucketPipelineStepStateCompletedResult
        permits BitbucketPipelineStepStateCompletedError,
                BitbucketPipelineStepStateCompletedFailed,
                BitbucketPipelineStepStateCompletedStopped,
                BitbucketPipelineStepStateCompletedNotRun,
                BitbucketPipelineStepStateCompletedExpired,
                BitbucketPipelineStepStateCompletedSuccessful,
                BitbucketPipelineStepStateCompletedResultUnknown {}
