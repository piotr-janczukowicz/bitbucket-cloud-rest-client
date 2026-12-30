package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(
            value = BitbucketPipelineStateInProgressRunning.class,
            name = "pipeline_state_in_progress_running"),
    @JsonSubTypes.Type(value = BitbucketPipelineStateInProgressPaused.class, name = "pipeline_state_in_progress_paused")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = BitbucketPipelineStateInProgressStageUnknown.class)
public sealed interface BitbucketPipelineStateInProgressStage
        permits BitbucketPipelineStateInProgressRunning,
                BitbucketPipelineStateInProgressPaused,
                BitbucketPipelineStateInProgressStageUnknown {}
