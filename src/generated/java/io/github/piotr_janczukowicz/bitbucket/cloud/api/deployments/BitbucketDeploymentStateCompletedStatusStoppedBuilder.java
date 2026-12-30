package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketDeploymentStateCompletedStatusStoppedBuilder {

    private String type;
    private BitbucketDeploymentStateCompletedStatusStoppedName name;
    private Map<String, Object> additionalProperties;

    private BitbucketDeploymentStateCompletedStatusStoppedBuilder() {}

    public static BitbucketDeploymentStateCompletedStatusStoppedBuilder builder() {
        return new BitbucketDeploymentStateCompletedStatusStoppedBuilder();
    }

    public static BitbucketDeploymentStateCompletedStatusStoppedBuilder builder(final BitbucketDeploymentStateCompletedStatusStopped from) {
        return new BitbucketDeploymentStateCompletedStatusStoppedBuilder()
                .type(from.type())
                .name(from.name())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketDeploymentStateCompletedStatusStoppedBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketDeploymentStateCompletedStatusStoppedBuilder name(final BitbucketDeploymentStateCompletedStatusStoppedName name) {
        this.name = name;
        return this;
    }

    public BitbucketDeploymentStateCompletedStatusStoppedBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketDeploymentStateCompletedStatusStopped build() {
        return new BitbucketDeploymentStateCompletedStatusStopped(type, name, additionalProperties);
    }
}
