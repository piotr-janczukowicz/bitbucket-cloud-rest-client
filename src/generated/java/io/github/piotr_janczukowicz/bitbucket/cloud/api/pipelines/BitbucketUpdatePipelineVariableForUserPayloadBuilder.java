package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketUpdatePipelineVariableForUserPayloadBuilder {

    private String type;
    private String uuid;
    private String key;
    private String value;
    private Boolean secured;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdatePipelineVariableForUserPayloadBuilder() {}

    public static BitbucketUpdatePipelineVariableForUserPayloadBuilder builder() {
        return new BitbucketUpdatePipelineVariableForUserPayloadBuilder();
    }

    public static BitbucketUpdatePipelineVariableForUserPayloadBuilder builder(final BitbucketUpdatePipelineVariableForUserPayload from) {
        return new BitbucketUpdatePipelineVariableForUserPayloadBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .key(from.key())
                .value(from.value())
                .secured(from.secured())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdatePipelineVariableForUserPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdatePipelineVariableForUserPayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketUpdatePipelineVariableForUserPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketUpdatePipelineVariableForUserPayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public BitbucketUpdatePipelineVariableForUserPayloadBuilder secured(final Boolean secured) {
        this.secured = secured;
        return this;
    }

    public BitbucketUpdatePipelineVariableForUserPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdatePipelineVariableForUserPayload build() {
        return new BitbucketUpdatePipelineVariableForUserPayload(type, uuid, key, value, secured, additionalProperties);
    }
}
