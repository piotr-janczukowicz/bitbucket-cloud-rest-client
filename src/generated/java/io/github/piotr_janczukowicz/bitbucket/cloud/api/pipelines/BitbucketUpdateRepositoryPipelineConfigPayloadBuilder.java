package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepository;
import java.util.Map;

@Generated
public final class BitbucketUpdateRepositoryPipelineConfigPayloadBuilder {

    private String type;
    private Boolean enabled;
    private BitbucketRepository repository;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdateRepositoryPipelineConfigPayloadBuilder() {}

    public static BitbucketUpdateRepositoryPipelineConfigPayloadBuilder builder() {
        return new BitbucketUpdateRepositoryPipelineConfigPayloadBuilder();
    }

    public static BitbucketUpdateRepositoryPipelineConfigPayloadBuilder builder(final BitbucketUpdateRepositoryPipelineConfigPayload from) {
        return new BitbucketUpdateRepositoryPipelineConfigPayloadBuilder()
                .type(from.type())
                .enabled(from.enabled())
                .repository(from.repository())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdateRepositoryPipelineConfigPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineConfigPayloadBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineConfigPayloadBuilder repository(final BitbucketRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineConfigPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineConfigPayload build() {
        return new BitbucketUpdateRepositoryPipelineConfigPayload(type, enabled, repository, additionalProperties);
    }
}
