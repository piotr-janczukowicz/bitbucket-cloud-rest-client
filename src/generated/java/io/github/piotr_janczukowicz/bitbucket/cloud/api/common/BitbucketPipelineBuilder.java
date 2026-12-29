package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketPipelineBuilder {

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

    private BitbucketPipelineBuilder() {}

    public static BitbucketPipelineBuilder builder() {
        return new BitbucketPipelineBuilder();
    }

    public static BitbucketPipelineBuilder builder(final BitbucketPipeline from) {
        return new BitbucketPipelineBuilder()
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

    public BitbucketPipelineBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketPipelineBuilder buildNumber(final Integer buildNumber) {
        this.buildNumber = buildNumber;
        return this;
    }

    public BitbucketPipelineBuilder creator(final BitbucketAccount creator) {
        this.creator = creator;
        return this;
    }

    public BitbucketPipelineBuilder repository(final BitbucketRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketPipelineBuilder target(final BitbucketPipelineTarget target) {
        this.target = target;
        return this;
    }

    public BitbucketPipelineBuilder trigger(final BitbucketPipelineTrigger trigger) {
        this.trigger = trigger;
        return this;
    }

    public BitbucketPipelineBuilder state(final BitbucketPipelineState state) {
        this.state = state;
        return this;
    }

    public BitbucketPipelineBuilder variables(final List<BitbucketPipelineVariable> variables) {
        this.variables = variables;
        return this;
    }

    public BitbucketPipelineBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketPipelineBuilder completedOn(final Instant completedOn) {
        this.completedOn = completedOn;
        return this;
    }

    public BitbucketPipelineBuilder buildSecondsUsed(final Integer buildSecondsUsed) {
        this.buildSecondsUsed = buildSecondsUsed;
        return this;
    }

    public BitbucketPipelineBuilder configurationSources(final List<BitbucketPipelineConfigurationSource> configurationSources) {
        this.configurationSources = configurationSources;
        return this;
    }

    public BitbucketPipelineBuilder links(final BitbucketPipelinesPipelineLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketPipelineBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipeline build() {
        return new BitbucketPipeline(type, uuid, buildNumber, creator, repository, target, trigger, state, variables, createdOn, completedOn, buildSecondsUsed, configurationSources, links, additionalProperties);
    }
}
