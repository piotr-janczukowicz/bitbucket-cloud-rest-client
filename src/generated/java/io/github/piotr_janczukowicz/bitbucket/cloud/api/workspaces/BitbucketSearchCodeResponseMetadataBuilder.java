package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSearchCodeResponseMetadataBuilder {

    private Integer totalCount;

    private BitbucketSearchCodeResponseMetadataBuilder() {}

    public static BitbucketSearchCodeResponseMetadataBuilder builder() {
        return new BitbucketSearchCodeResponseMetadataBuilder();
    }

    public static BitbucketSearchCodeResponseMetadataBuilder builder(final BitbucketSearchCodeResponseMetadata from) {
        return new BitbucketSearchCodeResponseMetadataBuilder()
                .totalCount(from.totalCount());
    }

    public BitbucketSearchCodeResponseMetadataBuilder totalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public BitbucketSearchCodeResponseMetadata build() {
        return new BitbucketSearchCodeResponseMetadata(totalCount);
    }
}
