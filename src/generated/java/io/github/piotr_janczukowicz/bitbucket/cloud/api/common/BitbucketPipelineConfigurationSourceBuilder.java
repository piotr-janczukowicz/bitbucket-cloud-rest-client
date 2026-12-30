package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPipelineConfigurationSourceBuilder {

    private String source;
    private String uri;

    private BitbucketPipelineConfigurationSourceBuilder() {}

    public static BitbucketPipelineConfigurationSourceBuilder builder() {
        return new BitbucketPipelineConfigurationSourceBuilder();
    }

    public static BitbucketPipelineConfigurationSourceBuilder builder(final BitbucketPipelineConfigurationSource from) {
        return new BitbucketPipelineConfigurationSourceBuilder()
                .source(from.source())
                .uri(from.uri());
    }

    public BitbucketPipelineConfigurationSourceBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public BitbucketPipelineConfigurationSourceBuilder uri(final String uri) {
        this.uri = uri;
        return this;
    }

    public BitbucketPipelineConfigurationSource build() {
        return new BitbucketPipelineConfigurationSource(source, uri);
    }
}
