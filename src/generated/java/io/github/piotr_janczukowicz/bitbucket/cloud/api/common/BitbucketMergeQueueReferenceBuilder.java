package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketMergeQueueReferenceBuilder {

    private BitbucketMergeQueueReferenceType type;
    private String uuid;

    private BitbucketMergeQueueReferenceBuilder() {}

    public static BitbucketMergeQueueReferenceBuilder builder() {
        return new BitbucketMergeQueueReferenceBuilder();
    }

    public static BitbucketMergeQueueReferenceBuilder builder(final BitbucketMergeQueueReference from) {
        return new BitbucketMergeQueueReferenceBuilder()
                .type(from.type())
                .uuid(from.uuid());
    }

    public BitbucketMergeQueueReferenceBuilder type(final BitbucketMergeQueueReferenceType type) {
        this.type = type;
        return this;
    }

    public BitbucketMergeQueueReferenceBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketMergeQueueReference build() {
        return new BitbucketMergeQueueReference(type, uuid);
    }
}
