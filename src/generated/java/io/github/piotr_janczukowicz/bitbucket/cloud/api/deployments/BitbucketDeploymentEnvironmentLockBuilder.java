package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketDeploymentEnvironmentLockBuilder {

    private String name;
    private Map<String, Object> additionalProperties;

    private BitbucketDeploymentEnvironmentLockBuilder() {}

    public static BitbucketDeploymentEnvironmentLockBuilder builder() {
        return new BitbucketDeploymentEnvironmentLockBuilder();
    }

    public static BitbucketDeploymentEnvironmentLockBuilder builder(final BitbucketDeploymentEnvironmentLock from) {
        return new BitbucketDeploymentEnvironmentLockBuilder()
                .name(from.name())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketDeploymentEnvironmentLockBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketDeploymentEnvironmentLockBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketDeploymentEnvironmentLock build() {
        return new BitbucketDeploymentEnvironmentLock(name, additionalProperties);
    }
}
