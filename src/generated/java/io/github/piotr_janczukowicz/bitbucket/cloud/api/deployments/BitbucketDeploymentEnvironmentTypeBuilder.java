package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketDeploymentEnvironmentTypeBuilder {

    private String name;
    private Integer rank;
    private Map<String, Object> additionalProperties;

    private BitbucketDeploymentEnvironmentTypeBuilder() {}

    public static BitbucketDeploymentEnvironmentTypeBuilder builder() {
        return new BitbucketDeploymentEnvironmentTypeBuilder();
    }

    public static BitbucketDeploymentEnvironmentTypeBuilder builder(final BitbucketDeploymentEnvironmentType from) {
        return new BitbucketDeploymentEnvironmentTypeBuilder()
                .name(from.name())
                .rank(from.rank())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketDeploymentEnvironmentTypeBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketDeploymentEnvironmentTypeBuilder rank(final Integer rank) {
        this.rank = rank;
        return this;
    }

    public BitbucketDeploymentEnvironmentTypeBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketDeploymentEnvironmentType build() {
        return new BitbucketDeploymentEnvironmentType(name, rank, additionalProperties);
    }
}
