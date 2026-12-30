package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineRefTarget;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketPipelineScheduleBuilder {

    private String type;
    private String uuid;
    private Boolean enabled;
    private BitbucketPipelineRefTarget target;
    private String cronPattern;
    private Instant createdOn;
    private Instant updatedOn;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineScheduleBuilder() {}

    public static BitbucketPipelineScheduleBuilder builder() {
        return new BitbucketPipelineScheduleBuilder();
    }

    public static BitbucketPipelineScheduleBuilder builder(final BitbucketPipelineSchedule from) {
        return new BitbucketPipelineScheduleBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .enabled(from.enabled())
                .target(from.target())
                .cronPattern(from.cronPattern())
                .createdOn(from.createdOn())
                .updatedOn(from.updatedOn())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineScheduleBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineScheduleBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketPipelineScheduleBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public BitbucketPipelineScheduleBuilder target(final BitbucketPipelineRefTarget target) {
        this.target = target;
        return this;
    }

    public BitbucketPipelineScheduleBuilder cronPattern(final String cronPattern) {
        this.cronPattern = cronPattern;
        return this;
    }

    public BitbucketPipelineScheduleBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketPipelineScheduleBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketPipelineScheduleBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineSchedule build() {
        return new BitbucketPipelineSchedule(type, uuid, enabled, target, cronPattern, createdOn, updatedOn, additionalProperties);
    }
}
