package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketDeploymentStateCompletedStatusSuccessfulBuilder {

    private String type;
    private BitbucketDeploymentStateCompletedStatusSuccessfulName name;
    private Map<String, Object> additionalProperties;

    private BitbucketDeploymentStateCompletedStatusSuccessfulBuilder() {}

    public static BitbucketDeploymentStateCompletedStatusSuccessfulBuilder builder() {
        return new BitbucketDeploymentStateCompletedStatusSuccessfulBuilder();
    }

    public static BitbucketDeploymentStateCompletedStatusSuccessfulBuilder builder(final BitbucketDeploymentStateCompletedStatusSuccessful from) {
        return new BitbucketDeploymentStateCompletedStatusSuccessfulBuilder()
                .type(from.type())
                .name(from.name())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketDeploymentStateCompletedStatusSuccessfulBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketDeploymentStateCompletedStatusSuccessfulBuilder name(final BitbucketDeploymentStateCompletedStatusSuccessfulName name) {
        this.name = name;
        return this;
    }

    public BitbucketDeploymentStateCompletedStatusSuccessfulBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketDeploymentStateCompletedStatusSuccessful build() {
        return new BitbucketDeploymentStateCompletedStatusSuccessful(type, name, additionalProperties);
    }
}
