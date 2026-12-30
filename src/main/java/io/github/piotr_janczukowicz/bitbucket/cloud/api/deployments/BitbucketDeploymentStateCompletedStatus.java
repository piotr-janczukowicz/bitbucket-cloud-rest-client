package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(
            value = BitbucketDeploymentStateCompletedStatusSuccessful.class,
            name = "deployment_state_completed_status_successful"),
    @JsonSubTypes.Type(
            value = BitbucketDeploymentStateCompletedStatusFailed.class,
            name = "deployment_state_completed_status_failed"),
    @JsonSubTypes.Type(
            value = BitbucketDeploymentStateCompletedStatusStopped.class,
            name = "deployment_state_completed_status_stopped")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = BitbucketDeploymentStateCompletedStatusUnknown.class)
public sealed interface BitbucketDeploymentStateCompletedStatus
        permits BitbucketDeploymentStateCompletedStatusSuccessful,
                BitbucketDeploymentStateCompletedStatusFailed,
                BitbucketDeploymentStateCompletedStatusStopped,
                BitbucketDeploymentStateCompletedStatusUnknown {}
