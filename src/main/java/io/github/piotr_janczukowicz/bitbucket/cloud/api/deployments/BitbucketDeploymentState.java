package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(value = BitbucketDeploymentStateUndeployed.class, name = "deployment_state_undeployed"),
    @JsonSubTypes.Type(value = BitbucketDeploymentStateInProgress.class, name = "deployment_state_in_progress"),
    @JsonSubTypes.Type(value = BitbucketDeploymentStateCompleted.class, name = "deployment_state_completed")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = BitbucketDeploymentStateUnknown.class)
public sealed interface BitbucketDeploymentState
        permits BitbucketDeploymentStateUndeployed,
                BitbucketDeploymentStateInProgress,
                BitbucketDeploymentStateCompleted,
                BitbucketDeploymentStateUnknown {}
