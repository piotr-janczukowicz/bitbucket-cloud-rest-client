package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketCreatePipelineVariableForUserPayloadBuilder {

    private String type;
    private String uuid;
    private String key;
    private String value;
    private Boolean secured;
    private Map<String, Object> additionalProperties;

    private BitbucketCreatePipelineVariableForUserPayloadBuilder() {}

    public static BitbucketCreatePipelineVariableForUserPayloadBuilder builder() {
        return new BitbucketCreatePipelineVariableForUserPayloadBuilder();
    }

    public static BitbucketCreatePipelineVariableForUserPayloadBuilder builder(final BitbucketCreatePipelineVariableForUserPayload from) {
        return new BitbucketCreatePipelineVariableForUserPayloadBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .key(from.key())
                .value(from.value())
                .secured(from.secured())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCreatePipelineVariableForUserPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreatePipelineVariableForUserPayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCreatePipelineVariableForUserPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketCreatePipelineVariableForUserPayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public BitbucketCreatePipelineVariableForUserPayloadBuilder secured(final Boolean secured) {
        this.secured = secured;
        return this;
    }

    public BitbucketCreatePipelineVariableForUserPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreatePipelineVariableForUserPayload build() {
        return new BitbucketCreatePipelineVariableForUserPayload(type, uuid, key, value, secured, additionalProperties);
    }
}
