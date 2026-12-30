package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepository;
import java.util.Map;

@Generated
public final class BitbucketPipelinesConfigBuilder {

    private String type;
    private Boolean enabled;
    private BitbucketRepository repository;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelinesConfigBuilder() {}

    public static BitbucketPipelinesConfigBuilder builder() {
        return new BitbucketPipelinesConfigBuilder();
    }

    public static BitbucketPipelinesConfigBuilder builder(final BitbucketPipelinesConfig from) {
        return new BitbucketPipelinesConfigBuilder()
                .type(from.type())
                .enabled(from.enabled())
                .repository(from.repository())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelinesConfigBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelinesConfigBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public BitbucketPipelinesConfigBuilder repository(final BitbucketRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketPipelinesConfigBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelinesConfig build() {
        return new BitbucketPipelinesConfig(type, enabled, repository, additionalProperties);
    }
}
