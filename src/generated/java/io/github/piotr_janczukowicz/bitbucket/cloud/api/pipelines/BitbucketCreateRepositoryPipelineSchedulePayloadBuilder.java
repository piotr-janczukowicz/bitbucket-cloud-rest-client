package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketCreateRepositoryPipelineSchedulePayloadBuilder {

    private String type;
    private BitbucketCreateRepositoryPipelineScheduleTarget target;
    private Boolean enabled;
    private String cronPattern;
    private Map<String, Object> additionalProperties;

    private BitbucketCreateRepositoryPipelineSchedulePayloadBuilder() {}

    public static BitbucketCreateRepositoryPipelineSchedulePayloadBuilder builder() {
        return new BitbucketCreateRepositoryPipelineSchedulePayloadBuilder();
    }

    public static BitbucketCreateRepositoryPipelineSchedulePayloadBuilder builder(final BitbucketCreateRepositoryPipelineSchedulePayload from) {
        return new BitbucketCreateRepositoryPipelineSchedulePayloadBuilder()
                .type(from.type())
                .target(from.target())
                .enabled(from.enabled())
                .cronPattern(from.cronPattern())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCreateRepositoryPipelineSchedulePayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateRepositoryPipelineSchedulePayloadBuilder target(final BitbucketCreateRepositoryPipelineScheduleTarget target) {
        this.target = target;
        return this;
    }

    public BitbucketCreateRepositoryPipelineSchedulePayloadBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public BitbucketCreateRepositoryPipelineSchedulePayloadBuilder cronPattern(final String cronPattern) {
        this.cronPattern = cronPattern;
        return this;
    }

    public BitbucketCreateRepositoryPipelineSchedulePayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateRepositoryPipelineSchedulePayload build() {
        return new BitbucketCreateRepositoryPipelineSchedulePayload(type, target, enabled, cronPattern, additionalProperties);
    }
}
