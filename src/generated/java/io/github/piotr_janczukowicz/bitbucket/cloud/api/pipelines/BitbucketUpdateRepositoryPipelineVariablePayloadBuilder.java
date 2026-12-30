package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketUpdateRepositoryPipelineVariablePayloadBuilder {

    private String type;
    private String uuid;
    private String key;
    private String value;
    private Boolean secured;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdateRepositoryPipelineVariablePayloadBuilder() {}

    public static BitbucketUpdateRepositoryPipelineVariablePayloadBuilder builder() {
        return new BitbucketUpdateRepositoryPipelineVariablePayloadBuilder();
    }

    public static BitbucketUpdateRepositoryPipelineVariablePayloadBuilder builder(final BitbucketUpdateRepositoryPipelineVariablePayload from) {
        return new BitbucketUpdateRepositoryPipelineVariablePayloadBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .key(from.key())
                .value(from.value())
                .secured(from.secured())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdateRepositoryPipelineVariablePayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineVariablePayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineVariablePayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineVariablePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineVariablePayloadBuilder secured(final Boolean secured) {
        this.secured = secured;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineVariablePayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineVariablePayload build() {
        return new BitbucketUpdateRepositoryPipelineVariablePayload(type, uuid, key, value, secured, additionalProperties);
    }
}
