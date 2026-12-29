package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketDeploymentStateCompletedStatusFailedBuilder {

    private String type;
    private BitbucketDeploymentStateCompletedStatusFailedName name;
    private Map<String, Object> additionalProperties;

    private BitbucketDeploymentStateCompletedStatusFailedBuilder() {}

    public static BitbucketDeploymentStateCompletedStatusFailedBuilder builder() {
        return new BitbucketDeploymentStateCompletedStatusFailedBuilder();
    }

    public static BitbucketDeploymentStateCompletedStatusFailedBuilder builder(final BitbucketDeploymentStateCompletedStatusFailed from) {
        return new BitbucketDeploymentStateCompletedStatusFailedBuilder()
                .type(from.type())
                .name(from.name())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketDeploymentStateCompletedStatusFailedBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketDeploymentStateCompletedStatusFailedBuilder name(final BitbucketDeploymentStateCompletedStatusFailedName name) {
        this.name = name;
        return this;
    }

    public BitbucketDeploymentStateCompletedStatusFailedBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketDeploymentStateCompletedStatusFailed build() {
        return new BitbucketDeploymentStateCompletedStatusFailed(type, name, additionalProperties);
    }
}
