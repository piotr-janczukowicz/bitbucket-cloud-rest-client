package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketPipelineRunnerStateBuilder {

    private String type;
    private BitbucketPipelineRunnerStateStatus status;
    private BitbucketPipelineRunnerVersion version;
    private Instant updatedOn;
    private Boolean cordoned;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineRunnerStateBuilder() {}

    public static BitbucketPipelineRunnerStateBuilder builder() {
        return new BitbucketPipelineRunnerStateBuilder();
    }

    public static BitbucketPipelineRunnerStateBuilder builder(final BitbucketPipelineRunnerState from) {
        return new BitbucketPipelineRunnerStateBuilder()
                .type(from.type())
                .status(from.status())
                .version(from.version())
                .updatedOn(from.updatedOn())
                .cordoned(from.cordoned())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineRunnerStateBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineRunnerStateBuilder status(final BitbucketPipelineRunnerStateStatus status) {
        this.status = status;
        return this;
    }

    public BitbucketPipelineRunnerStateBuilder version(final BitbucketPipelineRunnerVersion version) {
        this.version = version;
        return this;
    }

    public BitbucketPipelineRunnerStateBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketPipelineRunnerStateBuilder cordoned(final Boolean cordoned) {
        this.cordoned = cordoned;
        return this;
    }

    public BitbucketPipelineRunnerStateBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineRunnerState build() {
        return new BitbucketPipelineRunnerState(type, status, version, updatedOn, cordoned, additionalProperties);
    }
}
