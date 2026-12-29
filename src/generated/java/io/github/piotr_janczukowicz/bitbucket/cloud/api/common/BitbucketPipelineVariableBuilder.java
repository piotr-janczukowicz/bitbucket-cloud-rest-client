package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineVariableBuilder {

    private String type;
    private String uuid;
    private String key;
    private String value;
    private Boolean secured;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineVariableBuilder() {}

    public static BitbucketPipelineVariableBuilder builder() {
        return new BitbucketPipelineVariableBuilder();
    }

    public static BitbucketPipelineVariableBuilder builder(final BitbucketPipelineVariable from) {
        return new BitbucketPipelineVariableBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .key(from.key())
                .value(from.value())
                .secured(from.secured())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineVariableBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineVariableBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketPipelineVariableBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketPipelineVariableBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public BitbucketPipelineVariableBuilder secured(final Boolean secured) {
        this.secured = secured;
        return this;
    }

    public BitbucketPipelineVariableBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineVariable build() {
        return new BitbucketPipelineVariable(type, uuid, key, value, secured, additionalProperties);
    }
}
