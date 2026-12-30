package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketCreatePipelineVariableForTeamPayloadBuilder {

    private String type;
    private String uuid;
    private String key;
    private String value;
    private Boolean secured;
    private Map<String, Object> additionalProperties;

    private BitbucketCreatePipelineVariableForTeamPayloadBuilder() {}

    public static BitbucketCreatePipelineVariableForTeamPayloadBuilder builder() {
        return new BitbucketCreatePipelineVariableForTeamPayloadBuilder();
    }

    public static BitbucketCreatePipelineVariableForTeamPayloadBuilder builder(final BitbucketCreatePipelineVariableForTeamPayload from) {
        return new BitbucketCreatePipelineVariableForTeamPayloadBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .key(from.key())
                .value(from.value())
                .secured(from.secured())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCreatePipelineVariableForTeamPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreatePipelineVariableForTeamPayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCreatePipelineVariableForTeamPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketCreatePipelineVariableForTeamPayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public BitbucketCreatePipelineVariableForTeamPayloadBuilder secured(final Boolean secured) {
        this.secured = secured;
        return this;
    }

    public BitbucketCreatePipelineVariableForTeamPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreatePipelineVariableForTeamPayload build() {
        return new BitbucketCreatePipelineVariableForTeamPayload(type, uuid, key, value, secured, additionalProperties);
    }
}
