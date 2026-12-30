package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketUpdateDeploymentVariablePayloadBuilder {

    private String type;
    private String uuid;
    private String key;
    private String value;
    private Boolean secured;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdateDeploymentVariablePayloadBuilder() {}

    public static BitbucketUpdateDeploymentVariablePayloadBuilder builder() {
        return new BitbucketUpdateDeploymentVariablePayloadBuilder();
    }

    public static BitbucketUpdateDeploymentVariablePayloadBuilder builder(final BitbucketUpdateDeploymentVariablePayload from) {
        return new BitbucketUpdateDeploymentVariablePayloadBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .key(from.key())
                .value(from.value())
                .secured(from.secured())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdateDeploymentVariablePayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdateDeploymentVariablePayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketUpdateDeploymentVariablePayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketUpdateDeploymentVariablePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public BitbucketUpdateDeploymentVariablePayloadBuilder secured(final Boolean secured) {
        this.secured = secured;
        return this;
    }

    public BitbucketUpdateDeploymentVariablePayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateDeploymentVariablePayload build() {
        return new BitbucketUpdateDeploymentVariablePayload(type, uuid, key, value, secured, additionalProperties);
    }
}
