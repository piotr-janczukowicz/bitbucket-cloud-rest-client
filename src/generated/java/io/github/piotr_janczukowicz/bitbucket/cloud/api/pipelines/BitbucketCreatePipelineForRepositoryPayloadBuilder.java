package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineConfigurationSource;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineState;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineTarget;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineTrigger;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineVariable;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelinesPipelineLinks;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepository;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketCreatePipelineForRepositoryPayloadBuilder {

    private String type;
    private String uuid;
    private Integer buildNumber;
    private BitbucketAccount creator;
    private BitbucketRepository repository;
    private BitbucketPipelineTarget target;
    private BitbucketPipelineTrigger trigger;
    private BitbucketPipelineState state;
    private List<BitbucketPipelineVariable> variables;
    private Instant createdOn;
    private Instant completedOn;
    private Integer buildSecondsUsed;
    private List<BitbucketPipelineConfigurationSource> configurationSources;
    private BitbucketPipelinesPipelineLinks links;
    private Map<String, Object> additionalProperties;

    private BitbucketCreatePipelineForRepositoryPayloadBuilder() {}

    public static BitbucketCreatePipelineForRepositoryPayloadBuilder builder() {
        return new BitbucketCreatePipelineForRepositoryPayloadBuilder();
    }

    public static BitbucketCreatePipelineForRepositoryPayloadBuilder builder(final BitbucketCreatePipelineForRepositoryPayload from) {
        return new BitbucketCreatePipelineForRepositoryPayloadBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .buildNumber(from.buildNumber())
                .creator(from.creator())
                .repository(from.repository())
                .target(from.target())
                .trigger(from.trigger())
                .state(from.state())
                .variables(from.variables())
                .createdOn(from.createdOn())
                .completedOn(from.completedOn())
                .buildSecondsUsed(from.buildSecondsUsed())
                .configurationSources(from.configurationSources())
                .links(from.links())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCreatePipelineForRepositoryPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreatePipelineForRepositoryPayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCreatePipelineForRepositoryPayloadBuilder buildNumber(final Integer buildNumber) {
        this.buildNumber = buildNumber;
        return this;
    }

    public BitbucketCreatePipelineForRepositoryPayloadBuilder creator(final BitbucketAccount creator) {
        this.creator = creator;
        return this;
    }

    public BitbucketCreatePipelineForRepositoryPayloadBuilder repository(final BitbucketRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCreatePipelineForRepositoryPayloadBuilder target(final BitbucketPipelineTarget target) {
        this.target = target;
        return this;
    }

    public BitbucketCreatePipelineForRepositoryPayloadBuilder trigger(final BitbucketPipelineTrigger trigger) {
        this.trigger = trigger;
        return this;
    }

    public BitbucketCreatePipelineForRepositoryPayloadBuilder state(final BitbucketPipelineState state) {
        this.state = state;
        return this;
    }

    public BitbucketCreatePipelineForRepositoryPayloadBuilder variables(final List<BitbucketPipelineVariable> variables) {
        this.variables = variables;
        return this;
    }

    public BitbucketCreatePipelineForRepositoryPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCreatePipelineForRepositoryPayloadBuilder completedOn(final Instant completedOn) {
        this.completedOn = completedOn;
        return this;
    }

    public BitbucketCreatePipelineForRepositoryPayloadBuilder buildSecondsUsed(final Integer buildSecondsUsed) {
        this.buildSecondsUsed = buildSecondsUsed;
        return this;
    }

    public BitbucketCreatePipelineForRepositoryPayloadBuilder configurationSources(final List<BitbucketPipelineConfigurationSource> configurationSources) {
        this.configurationSources = configurationSources;
        return this;
    }

    public BitbucketCreatePipelineForRepositoryPayloadBuilder links(final BitbucketPipelinesPipelineLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCreatePipelineForRepositoryPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreatePipelineForRepositoryPayload build() {
        return new BitbucketCreatePipelineForRepositoryPayload(type, uuid, buildNumber, creator, repository, target, trigger, state, variables, createdOn, completedOn, buildSecondsUsed, configurationSources, links, additionalProperties);
    }
}
