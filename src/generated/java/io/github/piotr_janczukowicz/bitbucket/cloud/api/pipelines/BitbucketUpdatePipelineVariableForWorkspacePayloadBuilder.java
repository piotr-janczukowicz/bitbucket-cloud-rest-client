package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketUpdatePipelineVariableForWorkspacePayloadBuilder {

    private String type;
    private String uuid;
    private String key;
    private String value;
    private Boolean secured;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdatePipelineVariableForWorkspacePayloadBuilder() {}

    public static BitbucketUpdatePipelineVariableForWorkspacePayloadBuilder builder() {
        return new BitbucketUpdatePipelineVariableForWorkspacePayloadBuilder();
    }

    public static BitbucketUpdatePipelineVariableForWorkspacePayloadBuilder builder(final BitbucketUpdatePipelineVariableForWorkspacePayload from) {
        return new BitbucketUpdatePipelineVariableForWorkspacePayloadBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .key(from.key())
                .value(from.value())
                .secured(from.secured())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdatePipelineVariableForWorkspacePayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdatePipelineVariableForWorkspacePayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketUpdatePipelineVariableForWorkspacePayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketUpdatePipelineVariableForWorkspacePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public BitbucketUpdatePipelineVariableForWorkspacePayloadBuilder secured(final Boolean secured) {
        this.secured = secured;
        return this;
    }

    public BitbucketUpdatePipelineVariableForWorkspacePayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdatePipelineVariableForWorkspacePayload build() {
        return new BitbucketUpdatePipelineVariableForWorkspacePayload(type, uuid, key, value, secured, additionalProperties);
    }
}
