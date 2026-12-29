package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineStepStateCompletedExpiredBuilder {

    private String type;
    private BitbucketPipelineStepStateCompletedExpiredName name;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineStepStateCompletedExpiredBuilder() {}

    public static BitbucketPipelineStepStateCompletedExpiredBuilder builder() {
        return new BitbucketPipelineStepStateCompletedExpiredBuilder();
    }

    public static BitbucketPipelineStepStateCompletedExpiredBuilder builder(final BitbucketPipelineStepStateCompletedExpired from) {
        return new BitbucketPipelineStepStateCompletedExpiredBuilder()
                .type(from.type())
                .name(from.name())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineStepStateCompletedExpiredBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineStepStateCompletedExpiredBuilder name(final BitbucketPipelineStepStateCompletedExpiredName name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineStepStateCompletedExpiredBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineStepStateCompletedExpired build() {
        return new BitbucketPipelineStepStateCompletedExpired(type, name, additionalProperties);
    }
}
