package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketDeploymentStateInProgressBuilder {

    private String type;
    private BitbucketDeploymentStateInProgressName name;
    private String url;
    private BitbucketAccount deployer;
    private Instant startDate;
    private Map<String, Object> additionalProperties;

    private BitbucketDeploymentStateInProgressBuilder() {}

    public static BitbucketDeploymentStateInProgressBuilder builder() {
        return new BitbucketDeploymentStateInProgressBuilder();
    }

    public static BitbucketDeploymentStateInProgressBuilder builder(final BitbucketDeploymentStateInProgress from) {
        return new BitbucketDeploymentStateInProgressBuilder()
                .type(from.type())
                .name(from.name())
                .url(from.url())
                .deployer(from.deployer())
                .startDate(from.startDate())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketDeploymentStateInProgressBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketDeploymentStateInProgressBuilder name(final BitbucketDeploymentStateInProgressName name) {
        this.name = name;
        return this;
    }

    public BitbucketDeploymentStateInProgressBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public BitbucketDeploymentStateInProgressBuilder deployer(final BitbucketAccount deployer) {
        this.deployer = deployer;
        return this;
    }

    public BitbucketDeploymentStateInProgressBuilder startDate(final Instant startDate) {
        this.startDate = startDate;
        return this;
    }

    public BitbucketDeploymentStateInProgressBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketDeploymentStateInProgress build() {
        return new BitbucketDeploymentStateInProgress(type, name, url, deployer, startDate, additionalProperties);
    }
}
