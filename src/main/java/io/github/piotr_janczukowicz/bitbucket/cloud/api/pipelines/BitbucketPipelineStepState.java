package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(value = BitbucketPipelineStepStatePending.class, name = "pipeline_step_state_pending"),
    @JsonSubTypes.Type(value = BitbucketPipelineStepStateReady.class, name = "pipeline_step_state_ready"),
    @JsonSubTypes.Type(value = BitbucketPipelineStepStateInProgress.class, name = "pipeline_step_state_in_progress"),
    @JsonSubTypes.Type(value = BitbucketPipelineStepStateCompleted.class, name = "pipeline_step_state_completed")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = BitbucketPipelineStepStateUnknown.class)
public sealed interface BitbucketPipelineStepState
        permits BitbucketPipelineStepStatePending,
                BitbucketPipelineStepStateReady,
                BitbucketPipelineStepStateInProgress,
                BitbucketPipelineStepStateCompleted,
                BitbucketPipelineStepStateUnknown {}
