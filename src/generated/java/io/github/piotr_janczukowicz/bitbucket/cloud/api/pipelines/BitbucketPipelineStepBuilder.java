package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketPipelineStepBuilder {

    private String type;
    private String uuid;
    private Instant startedOn;
    private Instant completedOn;
    private BitbucketPipelineStepState state;
    private BitbucketPipelineImage image;
    private List<BitbucketPipelineCommand> setupCommands;
    private List<BitbucketPipelineCommand> scriptCommands;
    private String name;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStepBuilder() {}

    public static BitbucketPipelineStepBuilder builder() {
        return new BitbucketPipelineStepBuilder();
    }

    public static BitbucketPipelineStepBuilder builder(final BitbucketPipelineStep from) {
        return new BitbucketPipelineStepBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .startedOn(from.startedOn())
                .completedOn(from.completedOn())
                .state(from.state())
                .image(from.image())
                .setupCommands(from.setupCommands())
                .scriptCommands(from.scriptCommands())
                .name(from.name())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStepBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStepBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketPipelineStepBuilder startedOn(final Instant startedOn) {
        this.startedOn = startedOn;
        return this;
    }

    public BitbucketPipelineStepBuilder completedOn(final Instant completedOn) {
        this.completedOn = completedOn;
        return this;
    }

    public BitbucketPipelineStepBuilder state(final BitbucketPipelineStepState state) {
        this.state = state;
        return this;
    }

    public BitbucketPipelineStepBuilder image(final BitbucketPipelineImage image) {
        this.image = image;
        return this;
    }

    public BitbucketPipelineStepBuilder setupCommands(final List<BitbucketPipelineCommand> setupCommands) {
        this.setupCommands = setupCommands;
        return this;
    }

    public BitbucketPipelineStepBuilder scriptCommands(final List<BitbucketPipelineCommand> scriptCommands) {
        this.scriptCommands = scriptCommands;
        return this;
    }

    public BitbucketPipelineStepBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStepBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStep build() {
        return new BitbucketPipelineStep(type, uuid, startedOn, completedOn, state, image, setupCommands, scriptCommands, name, additionalProperties);
    }
}
