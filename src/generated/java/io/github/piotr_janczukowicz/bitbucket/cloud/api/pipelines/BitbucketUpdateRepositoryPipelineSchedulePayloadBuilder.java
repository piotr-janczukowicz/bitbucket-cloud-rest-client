package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketUpdateRepositoryPipelineSchedulePayloadBuilder {

    private String type;
    private Boolean enabled;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdateRepositoryPipelineSchedulePayloadBuilder() {}

    public static BitbucketUpdateRepositoryPipelineSchedulePayloadBuilder builder() {
        return new BitbucketUpdateRepositoryPipelineSchedulePayloadBuilder();
    }

    public static BitbucketUpdateRepositoryPipelineSchedulePayloadBuilder builder(final BitbucketUpdateRepositoryPipelineSchedulePayload from) {
        return new BitbucketUpdateRepositoryPipelineSchedulePayloadBuilder()
                .type(from.type())
                .enabled(from.enabled())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdateRepositoryPipelineSchedulePayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineSchedulePayloadBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineSchedulePayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineSchedulePayload build() {
        return new BitbucketUpdateRepositoryPipelineSchedulePayload(type, enabled, additionalProperties);
    }
}
