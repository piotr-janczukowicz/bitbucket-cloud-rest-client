package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketUpdateRepositoryRunnerPayloadBuilder {

    private String type;
    private String uuid;
    private String name;
    private List<String> labels;
    private BitbucketPipelineRunnerState state;
    private Instant createdOn;
    private Instant updatedOn;
    private BitbucketPipelineRunnerOauthClient oauthClient;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdateRepositoryRunnerPayloadBuilder() {}

    public static BitbucketUpdateRepositoryRunnerPayloadBuilder builder() {
        return new BitbucketUpdateRepositoryRunnerPayloadBuilder();
    }

    public static BitbucketUpdateRepositoryRunnerPayloadBuilder builder(final BitbucketUpdateRepositoryRunnerPayload from) {
        return new BitbucketUpdateRepositoryRunnerPayloadBuilder()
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

    public BitbucketUpdateRepositoryRunnerPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdateRepositoryRunnerPayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketUpdateRepositoryRunnerPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketUpdateRepositoryRunnerPayloadBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public BitbucketUpdateRepositoryRunnerPayloadBuilder state(final BitbucketPipelineRunnerState state) {
        this.state = state;
        return this;
    }

    public BitbucketUpdateRepositoryRunnerPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketUpdateRepositoryRunnerPayloadBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketUpdateRepositoryRunnerPayloadBuilder oauthClient(final BitbucketPipelineRunnerOauthClient oauthClient) {
        this.oauthClient = oauthClient;
        return this;
    }

    public BitbucketUpdateRepositoryRunnerPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateRepositoryRunnerPayload build() {
        return new BitbucketUpdateRepositoryRunnerPayload(type, uuid, name, labels, state, createdOn, updatedOn, oauthClient, additionalProperties);
    }
}
