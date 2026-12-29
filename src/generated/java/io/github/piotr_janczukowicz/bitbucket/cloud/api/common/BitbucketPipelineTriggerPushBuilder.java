package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineTriggerPushBuilder {

    private String type;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineTriggerPushBuilder() {}

    public static BitbucketPipelineTriggerPushBuilder builder() {
        return new BitbucketPipelineTriggerPushBuilder();
    }

    public static BitbucketPipelineTriggerPushBuilder builder(final BitbucketPipelineTriggerPush from) {
        return new BitbucketPipelineTriggerPushBuilder()
                .type(from.type())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineTriggerPushBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineTriggerPushBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineTriggerPush build() {
        return new BitbucketPipelineTriggerPush(type, additionalProperties);
    }
}
