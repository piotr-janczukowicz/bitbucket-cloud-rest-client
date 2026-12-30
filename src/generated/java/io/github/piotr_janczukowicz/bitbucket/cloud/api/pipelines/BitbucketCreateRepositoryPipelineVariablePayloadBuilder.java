package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketCreateRepositoryPipelineVariablePayloadBuilder {

    private String type;
    private String uuid;
    private String key;
    private String value;
    private Boolean secured;
    private Map<String, Object> additionalProperties;

    private BitbucketCreateRepositoryPipelineVariablePayloadBuilder() {}

    public static BitbucketCreateRepositoryPipelineVariablePayloadBuilder builder() {
        return new BitbucketCreateRepositoryPipelineVariablePayloadBuilder();
    }

    public static BitbucketCreateRepositoryPipelineVariablePayloadBuilder builder(final BitbucketCreateRepositoryPipelineVariablePayload from) {
        return new BitbucketCreateRepositoryPipelineVariablePayloadBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .key(from.key())
                .value(from.value())
                .secured(from.secured())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCreateRepositoryPipelineVariablePayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateRepositoryPipelineVariablePayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCreateRepositoryPipelineVariablePayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketCreateRepositoryPipelineVariablePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public BitbucketCreateRepositoryPipelineVariablePayloadBuilder secured(final Boolean secured) {
        this.secured = secured;
        return this;
    }

    public BitbucketCreateRepositoryPipelineVariablePayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateRepositoryPipelineVariablePayload build() {
        return new BitbucketCreateRepositoryPipelineVariablePayload(type, uuid, key, value, secured, additionalProperties);
    }
}
