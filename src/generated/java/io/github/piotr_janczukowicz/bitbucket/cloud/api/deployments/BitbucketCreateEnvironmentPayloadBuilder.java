package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketCreateEnvironmentPayloadBuilder {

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

    private BitbucketCreateEnvironmentPayloadBuilder() {}

    public static BitbucketCreateEnvironmentPayloadBuilder builder() {
        return new BitbucketCreateEnvironmentPayloadBuilder();
    }

    public static BitbucketCreateEnvironmentPayloadBuilder builder(final BitbucketCreateEnvironmentPayload from) {
        return new BitbucketCreateEnvironmentPayloadBuilder()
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

    public BitbucketCreateEnvironmentPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateEnvironmentPayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCreateEnvironmentPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCreateEnvironmentPayloadBuilder environmentType(final BitbucketDeploymentEnvironmentType environmentType) {
        this.environmentType = environmentType;
        return this;
    }

    public BitbucketCreateEnvironmentPayloadBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public BitbucketCreateEnvironmentPayloadBuilder rank(final Integer rank) {
        this.rank = rank;
        return this;
    }

    public BitbucketCreateEnvironmentPayloadBuilder category(final BitbucketDeploymentEnvironmentCategory category) {
        this.category = category;
        return this;
    }

    public BitbucketCreateEnvironmentPayloadBuilder lock(final BitbucketDeploymentEnvironmentLock lock) {
        this.lock = lock;
        return this;
    }

    public BitbucketCreateEnvironmentPayloadBuilder restrictions(final BitbucketDeploymentEnvironmentRestrictions restrictions) {
        this.restrictions = restrictions;
        return this;
    }

    public BitbucketCreateEnvironmentPayloadBuilder hidden(final Boolean hidden) {
        this.hidden = hidden;
        return this;
    }

    public BitbucketCreateEnvironmentPayloadBuilder environmentLockEnabled(final Boolean environmentLockEnabled) {
        this.environmentLockEnabled = environmentLockEnabled;
        return this;
    }

    public BitbucketCreateEnvironmentPayloadBuilder deploymentGateEnabled(final Boolean deploymentGateEnabled) {
        this.deploymentGateEnabled = deploymentGateEnabled;
        return this;
    }

    public BitbucketCreateEnvironmentPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateEnvironmentPayload build() {
        return new BitbucketCreateEnvironmentPayload(type, uuid, name, environmentType, slug, rank, category, lock, restrictions, hidden, environmentLockEnabled, deploymentGateEnabled, additionalProperties);
    }
}
