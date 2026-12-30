package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketMergeQueue;
import java.util.Map;

@Generated
public final class BitbucketMergeQueueCheckBuilder {

    private BitbucketMergeQueueCheckType type;
    private BitbucketMergeQueueCheckStatus status;
    private boolean required;
    private boolean blocking;
    private boolean queued;
    private BitbucketMergeQueue mergeQueue;
    private Map<String, Object> additionalProperties;

    private BitbucketMergeQueueCheckBuilder() {}

    public static BitbucketMergeQueueCheckBuilder builder() {
        return new BitbucketMergeQueueCheckBuilder();
    }

    public static BitbucketMergeQueueCheckBuilder builder(final BitbucketMergeQueueCheck from) {
        return new BitbucketMergeQueueCheckBuilder()
                .type(from.type())
                .status(from.status())
                .required(from.required())
                .blocking(from.blocking())
                .queued(from.queued())
                .mergeQueue(from.mergeQueue())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketMergeQueueCheckBuilder type(final BitbucketMergeQueueCheckType type) {
        this.type = type;
        return this;
    }

    public BitbucketMergeQueueCheckBuilder status(final BitbucketMergeQueueCheckStatus status) {
        this.status = status;
        return this;
    }

    public BitbucketMergeQueueCheckBuilder required(final boolean required) {
        this.required = required;
        return this;
    }

    public BitbucketMergeQueueCheckBuilder blocking(final boolean blocking) {
        this.blocking = blocking;
        return this;
    }

    public BitbucketMergeQueueCheckBuilder queued(final boolean queued) {
        this.queued = queued;
        return this;
    }

    public BitbucketMergeQueueCheckBuilder mergeQueue(final BitbucketMergeQueue mergeQueue) {
        this.mergeQueue = mergeQueue;
        return this;
    }

    public BitbucketMergeQueueCheckBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketMergeQueueCheck build() {
        return new BitbucketMergeQueueCheck(type, status, required, blocking, queued, mergeQueue, additionalProperties);
    }
}
