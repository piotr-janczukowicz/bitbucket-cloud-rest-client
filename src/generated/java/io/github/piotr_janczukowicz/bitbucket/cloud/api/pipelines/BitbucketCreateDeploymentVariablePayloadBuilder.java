package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketCreateDeploymentVariablePayloadBuilder {

    private String type;
    private String uuid;
    private String key;
    private String value;
    private Boolean secured;
    private Map<String, Object> additionalProperties;

    private BitbucketCreateDeploymentVariablePayloadBuilder() {}

    public static BitbucketCreateDeploymentVariablePayloadBuilder builder() {
        return new BitbucketCreateDeploymentVariablePayloadBuilder();
    }

    public static BitbucketCreateDeploymentVariablePayloadBuilder builder(final BitbucketCreateDeploymentVariablePayload from) {
        return new BitbucketCreateDeploymentVariablePayloadBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .key(from.key())
                .value(from.value())
                .secured(from.secured())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCreateDeploymentVariablePayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateDeploymentVariablePayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCreateDeploymentVariablePayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketCreateDeploymentVariablePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public BitbucketCreateDeploymentVariablePayloadBuilder secured(final Boolean secured) {
        this.secured = secured;
        return this;
    }

    public BitbucketCreateDeploymentVariablePayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateDeploymentVariablePayload build() {
        return new BitbucketCreateDeploymentVariablePayload(type, uuid, key, value, secured, additionalProperties);
    }
}
