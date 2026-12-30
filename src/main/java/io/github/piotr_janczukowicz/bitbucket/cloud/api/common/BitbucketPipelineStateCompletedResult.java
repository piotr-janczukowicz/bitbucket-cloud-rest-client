package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(value = BitbucketPipelineStateCompletedError.class, name = "pipeline_state_completed_error"),
    @JsonSubTypes.Type(value = BitbucketPipelineStateCompletedFailed.class, name = "pipeline_state_completed_failed"),
    @JsonSubTypes.Type(value = BitbucketPipelineStateCompletedStopped.class, name = "pipeline_state_completed_stopped"),
    @JsonSubTypes.Type(value = BitbucketPipelineStateCompletedExpired.class, name = "pipeline_state_completed_expired"),
    @JsonSubTypes.Type(
            value = BitbucketPipelineStateCompletedSuccessful.class,
            name = "pipeline_state_completed_successful")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = BitbucketPipelineStateCompletedResultUnknown.class)
public sealed interface BitbucketPipelineStateCompletedResult
        permits BitbucketPipelineStateCompletedError,
                BitbucketPipelineStateCompletedFailed,
                BitbucketPipelineStateCompletedStopped,
                BitbucketPipelineStateCompletedExpired,
                BitbucketPipelineStateCompletedSuccessful,
                BitbucketPipelineStateCompletedResultUnknown {}
