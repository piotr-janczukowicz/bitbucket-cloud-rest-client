package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStateCompletedExpiredBuilder {

    private String type;
    private BitbucketPipelineStateCompletedExpiredName name;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStateCompletedExpiredBuilder() {}

    public static BitbucketPipelineStateCompletedExpiredBuilder builder() {
        return new BitbucketPipelineStateCompletedExpiredBuilder();
    }

    public static BitbucketPipelineStateCompletedExpiredBuilder builder(final BitbucketPipelineStateCompletedExpired from) {
        return new BitbucketPipelineStateCompletedExpiredBuilder()
                .type(from.type())
                .name(from.name())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStateCompletedExpiredBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStateCompletedExpiredBuilder name(final BitbucketPipelineStateCompletedExpiredName name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStateCompletedExpiredBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStateCompletedExpired build() {
        return new BitbucketPipelineStateCompletedExpired(type, name, additionalProperties);
    }
}
