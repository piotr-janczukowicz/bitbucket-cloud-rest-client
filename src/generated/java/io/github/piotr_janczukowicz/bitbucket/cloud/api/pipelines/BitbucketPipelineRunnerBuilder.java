package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketPipelineRunnerBuilder {

    private String type;
    private String uuid;
    private String name;
    private List<String> labels;
    private BitbucketPipelineRunnerState state;
    private Instant createdOn;
    private Instant updatedOn;
    private BitbucketPipelineRunnerOauthClient oauthClient;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineRunnerBuilder() {}

    public static BitbucketPipelineRunnerBuilder builder() {
        return new BitbucketPipelineRunnerBuilder();
    }

    public static BitbucketPipelineRunnerBuilder builder(final BitbucketPipelineRunner from) {
        return new BitbucketPipelineRunnerBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .name(from.name())
                .labels(from.labels())
                .state(from.state())
                .createdOn(from.createdOn())
                .updatedOn(from.updatedOn())
                .oauthClient(from.oauthClient())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineRunnerBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineRunnerBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketPipelineRunnerBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineRunnerBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public BitbucketPipelineRunnerBuilder state(final BitbucketPipelineRunnerState state) {
        this.state = state;
        return this;
    }

    public BitbucketPipelineRunnerBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketPipelineRunnerBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketPipelineRunnerBuilder oauthClient(final BitbucketPipelineRunnerOauthClient oauthClient) {
        this.oauthClient = oauthClient;
        return this;
    }

    public BitbucketPipelineRunnerBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineRunner build() {
        return new BitbucketPipelineRunner(type, uuid, name, labels, state, createdOn, updatedOn, oauthClient, additionalProperties);
    }
}
