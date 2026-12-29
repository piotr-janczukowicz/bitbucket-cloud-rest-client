package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketDeploymentEnvironmentRestrictionsBuilder {

    private Boolean adminOnly;
    private Map<String, Object> additionalProperties;

    private BitbucketDeploymentEnvironmentRestrictionsBuilder() {}

    public static BitbucketDeploymentEnvironmentRestrictionsBuilder builder() {
        return new BitbucketDeploymentEnvironmentRestrictionsBuilder();
    }

    public static BitbucketDeploymentEnvironmentRestrictionsBuilder builder(final BitbucketDeploymentEnvironmentRestrictions from) {
        return new BitbucketDeploymentEnvironmentRestrictionsBuilder()
                .adminOnly(from.adminOnly())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketDeploymentEnvironmentRestrictionsBuilder adminOnly(final Boolean adminOnly) {
        this.adminOnly = adminOnly;
        return this;
    }

    public BitbucketDeploymentEnvironmentRestrictionsBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketDeploymentEnvironmentRestrictions build() {
        return new BitbucketDeploymentEnvironmentRestrictions(adminOnly, additionalProperties);
    }
}
