package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketDeploymentStateUndeployedBuilder {

    private String type;
    private BitbucketDeploymentStateUndeployedName name;
    private String triggerUrl;
    private Map<String, Object> additionalProperties;

    private BitbucketDeploymentStateUndeployedBuilder() {}

    public static BitbucketDeploymentStateUndeployedBuilder builder() {
        return new BitbucketDeploymentStateUndeployedBuilder();
    }

    public static BitbucketDeploymentStateUndeployedBuilder builder(final BitbucketDeploymentStateUndeployed from) {
        return new BitbucketDeploymentStateUndeployedBuilder()
                .type(from.type())
                .name(from.name())
                .triggerUrl(from.triggerUrl())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketDeploymentStateUndeployedBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketDeploymentStateUndeployedBuilder name(final BitbucketDeploymentStateUndeployedName name) {
        this.name = name;
        return this;
    }

    public BitbucketDeploymentStateUndeployedBuilder triggerUrl(final String triggerUrl) {
        this.triggerUrl = triggerUrl;
        return this;
    }

    public BitbucketDeploymentStateUndeployedBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketDeploymentStateUndeployed build() {
        return new BitbucketDeploymentStateUndeployed(type, name, triggerUrl, additionalProperties);
    }
}
