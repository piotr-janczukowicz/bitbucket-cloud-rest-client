package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(value = BitbucketPipelineStatePending.class, name = "pipeline_state_pending"),
    @JsonSubTypes.Type(value = BitbucketPipelineStateInProgress.class, name = "pipeline_state_in_progress"),
    @JsonSubTypes.Type(value = BitbucketPipelineStateCompleted.class, name = "pipeline_state_completed")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = BitbucketPipelineStateUnknown.class)
public sealed interface BitbucketPipelineState
        permits BitbucketPipelineStatePending,
                BitbucketPipelineStateInProgress,
                BitbucketPipelineStateCompleted,
                BitbucketPipelineStateUnknown {}
