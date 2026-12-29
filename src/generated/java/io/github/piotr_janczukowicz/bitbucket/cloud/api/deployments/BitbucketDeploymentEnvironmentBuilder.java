package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketDeploymentEnvironmentBuilder {

    private String type;
    private String uuid;
    private String name;
    private BitbucketDeploymentEnvironmentType environmentType;
    private String slug;
    private Integer rank;
    private BitbucketDeploymentEnvironmentCategory category;
    private BitbucketDeploymentEnvironmentLock lock;
    private BitbucketDeploymentEnvironmentRestrictions restrictions;
    private Boolean hidden;
    private Boolean environmentLockEnabled;
    private Boolean deploymentGateEnabled;
    private Map<String, Object> additionalProperties;

    private BitbucketDeploymentEnvironmentBuilder() {}

    public static BitbucketDeploymentEnvironmentBuilder builder() {
        return new BitbucketDeploymentEnvironmentBuilder();
    }

    public static BitbucketDeploymentEnvironmentBuilder builder(final BitbucketDeploymentEnvironment from) {
        return new BitbucketDeploymentEnvironmentBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .name(from.name())
                .environmentType(from.environmentType())
                .slug(from.slug())
                .rank(from.rank())
                .category(from.category())
                .lock(from.lock())
                .restrictions(from.restrictions())
                .hidden(from.hidden())
                .environmentLockEnabled(from.environmentLockEnabled())
                .deploymentGateEnabled(from.deploymentGateEnabled())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketDeploymentEnvironmentBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketDeploymentEnvironmentBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketDeploymentEnvironmentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketDeploymentEnvironmentBuilder environmentType(final BitbucketDeploymentEnvironmentType environmentType) {
        this.environmentType = environmentType;
        return this;
    }

    public BitbucketDeploymentEnvironmentBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public BitbucketDeploymentEnvironmentBuilder rank(final Integer rank) {
        this.rank = rank;
        return this;
    }

    public BitbucketDeploymentEnvironmentBuilder category(final BitbucketDeploymentEnvironmentCategory category) {
        this.category = category;
        return this;
    }

    public BitbucketDeploymentEnvironmentBuilder lock(final BitbucketDeploymentEnvironmentLock lock) {
        this.lock = lock;
        return this;
    }

    public BitbucketDeploymentEnvironmentBuilder restrictions(final BitbucketDeploymentEnvironmentRestrictions restrictions) {
        this.restrictions = restrictions;
        return this;
    }

    public BitbucketDeploymentEnvironmentBuilder hidden(final Boolean hidden) {
        this.hidden = hidden;
        return this;
    }

    public BitbucketDeploymentEnvironmentBuilder environmentLockEnabled(final Boolean environmentLockEnabled) {
        this.environmentLockEnabled = environmentLockEnabled;
        return this;
    }

    public BitbucketDeploymentEnvironmentBuilder deploymentGateEnabled(final Boolean deploymentGateEnabled) {
        this.deploymentGateEnabled = deploymentGateEnabled;
        return this;
    }

    public BitbucketDeploymentEnvironmentBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketDeploymentEnvironment build() {
        return new BitbucketDeploymentEnvironment(type, uuid, name, environmentType, slug, rank, category, lock, restrictions, hidden, environmentLockEnabled, deploymentGateEnabled, additionalProperties);
    }
}
