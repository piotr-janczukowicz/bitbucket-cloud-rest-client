package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketUpdatePipelineVariableForTeamPayloadBuilder {

    private String type;
    private String uuid;
    private String key;
    private String value;
    private Boolean secured;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdatePipelineVariableForTeamPayloadBuilder() {}

    public static BitbucketUpdatePipelineVariableForTeamPayloadBuilder builder() {
        return new BitbucketUpdatePipelineVariableForTeamPayloadBuilder();
    }

    public static BitbucketUpdatePipelineVariableForTeamPayloadBuilder builder(final BitbucketUpdatePipelineVariableForTeamPayload from) {
        return new BitbucketUpdatePipelineVariableForTeamPayloadBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .key(from.key())
                .value(from.value())
                .secured(from.secured())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdatePipelineVariableForTeamPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdatePipelineVariableForTeamPayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketUpdatePipelineVariableForTeamPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketUpdatePipelineVariableForTeamPayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public BitbucketUpdatePipelineVariableForTeamPayloadBuilder secured(final Boolean secured) {
        this.secured = secured;
        return this;
    }

    public BitbucketUpdatePipelineVariableForTeamPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdatePipelineVariableForTeamPayload build() {
        return new BitbucketUpdatePipelineVariableForTeamPayload(type, uuid, key, value, secured, additionalProperties);
    }
}
