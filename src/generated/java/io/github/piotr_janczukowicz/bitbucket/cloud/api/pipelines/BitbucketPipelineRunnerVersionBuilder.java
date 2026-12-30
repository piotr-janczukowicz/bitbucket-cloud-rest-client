package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineRunnerVersionBuilder {

    private String type;
    private String version;
    private String current;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineRunnerVersionBuilder() {}

    public static BitbucketPipelineRunnerVersionBuilder builder() {
        return new BitbucketPipelineRunnerVersionBuilder();
    }

    public static BitbucketPipelineRunnerVersionBuilder builder(final BitbucketPipelineRunnerVersion from) {
        return new BitbucketPipelineRunnerVersionBuilder()
                .type(from.type())
                .version(from.version())
                .current(from.current())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineRunnerVersionBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineRunnerVersionBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public BitbucketPipelineRunnerVersionBuilder current(final String current) {
        this.current = current;
        return this;
    }

    public BitbucketPipelineRunnerVersionBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineRunnerVersion build() {
        return new BitbucketPipelineRunnerVersion(type, version, current, additionalProperties);
    }
}
