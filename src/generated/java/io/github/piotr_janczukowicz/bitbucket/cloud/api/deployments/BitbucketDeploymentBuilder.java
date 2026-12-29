package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketDeploymentBuilder {

    private String type;
    private String uuid;
    private BitbucketDeploymentState state;
    private BitbucketDeploymentEnvironment environment;
    private BitbucketDeploymentRelease release;
    private Map<String, Object> additionalProperties;

    private BitbucketDeploymentBuilder() {}

    public static BitbucketDeploymentBuilder builder() {
        return new BitbucketDeploymentBuilder();
    }

    public static BitbucketDeploymentBuilder builder(final BitbucketDeployment from) {
        return new BitbucketDeploymentBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .state(from.state())
                .environment(from.environment())
                .release(from.release())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketDeploymentBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketDeploymentBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketDeploymentBuilder state(final BitbucketDeploymentState state) {
        this.state = state;
        return this;
    }

    public BitbucketDeploymentBuilder environment(final BitbucketDeploymentEnvironment environment) {
        this.environment = environment;
        return this;
    }

    public BitbucketDeploymentBuilder release(final BitbucketDeploymentRelease release) {
        this.release = release;
        return this;
    }

    public BitbucketDeploymentBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketDeployment build() {
        return new BitbucketDeployment(type, uuid, state, environment, release, additionalProperties);
    }
}
