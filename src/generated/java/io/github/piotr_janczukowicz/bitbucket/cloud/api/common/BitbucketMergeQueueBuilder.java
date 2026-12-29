package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketMergeQueueBuilder {

    private String type;
    private String uuid;
    private String name;
    private String state;
    private Map<String, Object> additionalProperties;

    private BitbucketMergeQueueBuilder() {}

    public static BitbucketMergeQueueBuilder builder() {
        return new BitbucketMergeQueueBuilder();
    }

    public static BitbucketMergeQueueBuilder builder(final BitbucketMergeQueue from) {
        return new BitbucketMergeQueueBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .name(from.name())
                .state(from.state())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketMergeQueueBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketMergeQueueBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketMergeQueueBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketMergeQueueBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public BitbucketMergeQueueBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketMergeQueue build() {
        return new BitbucketMergeQueue(type, uuid, name, state, additionalProperties);
    }
}
