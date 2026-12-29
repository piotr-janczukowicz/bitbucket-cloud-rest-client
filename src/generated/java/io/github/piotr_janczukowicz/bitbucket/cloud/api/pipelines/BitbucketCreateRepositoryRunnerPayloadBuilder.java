package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketCreateRepositoryRunnerPayloadBuilder {

    private String type;
    private String uuid;
    private String name;
    private List<String> labels;
    private BitbucketPipelineRunnerState state;
    private Instant createdOn;
    private Instant updatedOn;
    private BitbucketPipelineRunnerOauthClient oauthClient;
    private Map<String, Object> additionalProperties;

    private BitbucketCreateRepositoryRunnerPayloadBuilder() {}

    public static BitbucketCreateRepositoryRunnerPayloadBuilder builder() {
        return new BitbucketCreateRepositoryRunnerPayloadBuilder();
    }

    public static BitbucketCreateRepositoryRunnerPayloadBuilder builder(final BitbucketCreateRepositoryRunnerPayload from) {
        return new BitbucketCreateRepositoryRunnerPayloadBuilder()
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

    public BitbucketCreateRepositoryRunnerPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateRepositoryRunnerPayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCreateRepositoryRunnerPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCreateRepositoryRunnerPayloadBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public BitbucketCreateRepositoryRunnerPayloadBuilder state(final BitbucketPipelineRunnerState state) {
        this.state = state;
        return this;
    }

    public BitbucketCreateRepositoryRunnerPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCreateRepositoryRunnerPayloadBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCreateRepositoryRunnerPayloadBuilder oauthClient(final BitbucketPipelineRunnerOauthClient oauthClient) {
        this.oauthClient = oauthClient;
        return this;
    }

    public BitbucketCreateRepositoryRunnerPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateRepositoryRunnerPayload build() {
        return new BitbucketCreateRepositoryRunnerPayload(type, uuid, name, labels, state, createdOn, updatedOn, oauthClient, additionalProperties);
    }
}
