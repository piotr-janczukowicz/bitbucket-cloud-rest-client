package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketCreateWorkspaceRunnerPayloadBuilder {

    private String type;
    private String uuid;
    private String name;
    private List<String> labels;
    private BitbucketPipelineRunnerState state;
    private Instant createdOn;
    private Instant updatedOn;
    private BitbucketPipelineRunnerOauthClient oauthClient;
    private Map<String, Object> additionalProperties;

    private BitbucketCreateWorkspaceRunnerPayloadBuilder() {}

    public static BitbucketCreateWorkspaceRunnerPayloadBuilder builder() {
        return new BitbucketCreateWorkspaceRunnerPayloadBuilder();
    }

    public static BitbucketCreateWorkspaceRunnerPayloadBuilder builder(final BitbucketCreateWorkspaceRunnerPayload from) {
        return new BitbucketCreateWorkspaceRunnerPayloadBuilder()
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

    public BitbucketCreateWorkspaceRunnerPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateWorkspaceRunnerPayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCreateWorkspaceRunnerPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCreateWorkspaceRunnerPayloadBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public BitbucketCreateWorkspaceRunnerPayloadBuilder state(final BitbucketPipelineRunnerState state) {
        this.state = state;
        return this;
    }

    public BitbucketCreateWorkspaceRunnerPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCreateWorkspaceRunnerPayloadBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCreateWorkspaceRunnerPayloadBuilder oauthClient(final BitbucketPipelineRunnerOauthClient oauthClient) {
        this.oauthClient = oauthClient;
        return this;
    }

    public BitbucketCreateWorkspaceRunnerPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateWorkspaceRunnerPayload build() {
        return new BitbucketCreateWorkspaceRunnerPayload(type, uuid, name, labels, state, createdOn, updatedOn, oauthClient, additionalProperties);
    }
}
