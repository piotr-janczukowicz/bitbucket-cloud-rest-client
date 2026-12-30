package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineTriggerManualBuilder {

    private String type;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineTriggerManualBuilder() {}

    public static BitbucketPipelineTriggerManualBuilder builder() {
        return new BitbucketPipelineTriggerManualBuilder();
    }

    public static BitbucketPipelineTriggerManualBuilder builder(final BitbucketPipelineTriggerManual from) {
        return new BitbucketPipelineTriggerManualBuilder()
                .type(from.type())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineTriggerManualBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineTriggerManualBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineTriggerManual build() {
        return new BitbucketPipelineTriggerManual(type, additionalProperties);
    }
}
