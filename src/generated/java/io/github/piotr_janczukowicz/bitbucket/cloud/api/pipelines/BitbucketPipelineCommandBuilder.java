package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPipelineCommandBuilder {

    private String name;
    private String command;

    private BitbucketPipelineCommandBuilder() {}

    public static BitbucketPipelineCommandBuilder builder() {
        return new BitbucketPipelineCommandBuilder();
    }

    public static BitbucketPipelineCommandBuilder builder(final BitbucketPipelineCommand from) {
        return new BitbucketPipelineCommandBuilder()
                .name(from.name())
                .command(from.command());
    }

    public BitbucketPipelineCommandBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineCommandBuilder command(final String command) {
        this.command = command;
        return this;
    }

    public BitbucketPipelineCommand build() {
        return new BitbucketPipelineCommand(name, command);
    }
}
