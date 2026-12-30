package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSearchCodeResponsePaginationBuilder {

    private String nextCursor;
    private Boolean hasMore;

    private BitbucketSearchCodeResponsePaginationBuilder() {}

    public static BitbucketSearchCodeResponsePaginationBuilder builder() {
        return new BitbucketSearchCodeResponsePaginationBuilder();
    }

    public static BitbucketSearchCodeResponsePaginationBuilder builder(final BitbucketSearchCodeResponsePagination from) {
        return new BitbucketSearchCodeResponsePaginationBuilder()
                .nextCursor(from.nextCursor())
                .hasMore(from.hasMore());
    }

    public BitbucketSearchCodeResponsePaginationBuilder nextCursor(final String nextCursor) {
        this.nextCursor = nextCursor;
        return this;
    }

    public BitbucketSearchCodeResponsePaginationBuilder hasMore(final Boolean hasMore) {
        this.hasMore = hasMore;
        return this;
    }

    public BitbucketSearchCodeResponsePagination build() {
        return new BitbucketSearchCodeResponsePagination(nextCursor, hasMore);
    }
}
