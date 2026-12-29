package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSearchCodePaginationBuilder {

    private String nextCursor;

    private BitbucketSearchCodePaginationBuilder() {}

    public static BitbucketSearchCodePaginationBuilder builder() {
        return new BitbucketSearchCodePaginationBuilder();
    }

    public static BitbucketSearchCodePaginationBuilder builder(final BitbucketSearchCodePagination from) {
        return new BitbucketSearchCodePaginationBuilder()
                .nextCursor(from.nextCursor());
    }

    public BitbucketSearchCodePaginationBuilder nextCursor(final String nextCursor) {
        this.nextCursor = nextCursor;
        return this;
    }

    public BitbucketSearchCodePagination build() {
        return new BitbucketSearchCodePagination(nextCursor);
    }
}
