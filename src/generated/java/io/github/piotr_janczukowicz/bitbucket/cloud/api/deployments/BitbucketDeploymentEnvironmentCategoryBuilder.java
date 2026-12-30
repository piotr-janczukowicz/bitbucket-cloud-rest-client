package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketDeploymentEnvironmentCategoryBuilder {

    private String name;
    private Map<String, Object> additionalProperties;

    private BitbucketDeploymentEnvironmentCategoryBuilder() {}

    public static BitbucketDeploymentEnvironmentCategoryBuilder builder() {
        return new BitbucketDeploymentEnvironmentCategoryBuilder();
    }

    public static BitbucketDeploymentEnvironmentCategoryBuilder builder(final BitbucketDeploymentEnvironmentCategory from) {
        return new BitbucketDeploymentEnvironmentCategoryBuilder()
                .name(from.name())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketDeploymentEnvironmentCategoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketDeploymentEnvironmentCategoryBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketDeploymentEnvironmentCategory build() {
        return new BitbucketDeploymentEnvironmentCategory(name, additionalProperties);
    }
}
