package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketDeploymentVariableBuilder {

    private String type;
    private String uuid;
    private String key;
    private String value;
    private Boolean secured;
    private Map<String, Object> additionalProperties;

    private BitbucketDeploymentVariableBuilder() {}

    public static BitbucketDeploymentVariableBuilder builder() {
        return new BitbucketDeploymentVariableBuilder();
    }

    public static BitbucketDeploymentVariableBuilder builder(final BitbucketDeploymentVariable from) {
        return new BitbucketDeploymentVariableBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .key(from.key())
                .value(from.value())
                .secured(from.secured())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketDeploymentVariableBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketDeploymentVariableBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketDeploymentVariableBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketDeploymentVariableBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public BitbucketDeploymentVariableBuilder secured(final Boolean secured) {
        this.secured = secured;
        return this;
    }

    public BitbucketDeploymentVariableBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketDeploymentVariable build() {
        return new BitbucketDeploymentVariable(type, uuid, key, value, secured, additionalProperties);
    }
}
