package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketCreatePipelineVariableForWorkspacePayloadBuilder {

    private String type;
    private String uuid;
    private String key;
    private String value;
    private Boolean secured;
    private Map<String, Object> additionalProperties;

    private BitbucketCreatePipelineVariableForWorkspacePayloadBuilder() {}

    public static BitbucketCreatePipelineVariableForWorkspacePayloadBuilder builder() {
        return new BitbucketCreatePipelineVariableForWorkspacePayloadBuilder();
    }

    public static BitbucketCreatePipelineVariableForWorkspacePayloadBuilder builder(final BitbucketCreatePipelineVariableForWorkspacePayload from) {
        return new BitbucketCreatePipelineVariableForWorkspacePayloadBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .key(from.key())
                .value(from.value())
                .secured(from.secured())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCreatePipelineVariableForWorkspacePayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreatePipelineVariableForWorkspacePayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCreatePipelineVariableForWorkspacePayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketCreatePipelineVariableForWorkspacePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public BitbucketCreatePipelineVariableForWorkspacePayloadBuilder secured(final Boolean secured) {
        this.secured = secured;
        return this;
    }

    public BitbucketCreatePipelineVariableForWorkspacePayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreatePipelineVariableForWorkspacePayload build() {
        return new BitbucketCreatePipelineVariableForWorkspacePayload(type, uuid, key, value, secured, additionalProperties);
    }
}
