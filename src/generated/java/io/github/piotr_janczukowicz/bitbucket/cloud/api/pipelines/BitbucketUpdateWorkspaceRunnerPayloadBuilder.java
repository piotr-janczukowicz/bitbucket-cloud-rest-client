package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketUpdateWorkspaceRunnerPayloadBuilder {

    private String type;
    private String uuid;
    private String name;
    private List<String> labels;
    private BitbucketPipelineRunnerState state;
    private Instant createdOn;
    private Instant updatedOn;
    private BitbucketPipelineRunnerOauthClient oauthClient;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdateWorkspaceRunnerPayloadBuilder() {}

    public static BitbucketUpdateWorkspaceRunnerPayloadBuilder builder() {
        return new BitbucketUpdateWorkspaceRunnerPayloadBuilder();
    }

    public static BitbucketUpdateWorkspaceRunnerPayloadBuilder builder(final BitbucketUpdateWorkspaceRunnerPayload from) {
        return new BitbucketUpdateWorkspaceRunnerPayloadBuilder()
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

    public BitbucketUpdateWorkspaceRunnerPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdateWorkspaceRunnerPayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketUpdateWorkspaceRunnerPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketUpdateWorkspaceRunnerPayloadBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public BitbucketUpdateWorkspaceRunnerPayloadBuilder state(final BitbucketPipelineRunnerState state) {
        this.state = state;
        return this;
    }

    public BitbucketUpdateWorkspaceRunnerPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketUpdateWorkspaceRunnerPayloadBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketUpdateWorkspaceRunnerPayloadBuilder oauthClient(final BitbucketPipelineRunnerOauthClient oauthClient) {
        this.oauthClient = oauthClient;
        return this;
    }

    public BitbucketUpdateWorkspaceRunnerPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateWorkspaceRunnerPayload build() {
        return new BitbucketUpdateWorkspaceRunnerPayload(type, uuid, name, labels, state, createdOn, updatedOn, oauthClient, additionalProperties);
    }
}
