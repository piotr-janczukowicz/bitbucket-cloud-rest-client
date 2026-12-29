package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketDeploymentStateCompletedBuilder {

    private String type;
    private BitbucketDeploymentStateCompletedName name;
    private String url;
    private BitbucketAccount deployer;
    private BitbucketDeploymentStateCompletedStatus status;
    private Instant startDate;
    private Instant completionDate;
    private Map<String, Object> additionalProperties;

    private BitbucketDeploymentStateCompletedBuilder() {}

    public static BitbucketDeploymentStateCompletedBuilder builder() {
        return new BitbucketDeploymentStateCompletedBuilder();
    }

    public static BitbucketDeploymentStateCompletedBuilder builder(final BitbucketDeploymentStateCompleted from) {
        return new BitbucketDeploymentStateCompletedBuilder()
                .type(from.type())
                .name(from.name())
                .url(from.url())
                .deployer(from.deployer())
                .status(from.status())
                .startDate(from.startDate())
                .completionDate(from.completionDate())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketDeploymentStateCompletedBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketDeploymentStateCompletedBuilder name(final BitbucketDeploymentStateCompletedName name) {
        this.name = name;
        return this;
    }

    public BitbucketDeploymentStateCompletedBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public BitbucketDeploymentStateCompletedBuilder deployer(final BitbucketAccount deployer) {
        this.deployer = deployer;
        return this;
    }

    public BitbucketDeploymentStateCompletedBuilder status(final BitbucketDeploymentStateCompletedStatus status) {
        this.status = status;
        return this;
    }

    public BitbucketDeploymentStateCompletedBuilder startDate(final Instant startDate) {
        this.startDate = startDate;
        return this;
    }

    public BitbucketDeploymentStateCompletedBuilder completionDate(final Instant completionDate) {
        this.completionDate = completionDate;
        return this;
    }

    public BitbucketDeploymentStateCompletedBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketDeploymentStateCompleted build() {
        return new BitbucketDeploymentStateCompleted(type, name, url, deployer, status, startDate, completionDate, additionalProperties);
    }
}
