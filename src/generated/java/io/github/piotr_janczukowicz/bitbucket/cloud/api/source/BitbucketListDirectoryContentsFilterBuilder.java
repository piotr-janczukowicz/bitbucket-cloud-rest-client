package io.github.piotr_janczukowicz.bitbucket.cloud.api.source;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListDirectoryContentsFilterBuilder {

    private String q;
    private String sort;
    private Integer maxDepth;

    private BitbucketListDirectoryContentsFilterBuilder() {}

    public static BitbucketListDirectoryContentsFilterBuilder builder() {
        return new BitbucketListDirectoryContentsFilterBuilder();
    }

    public static BitbucketListDirectoryContentsFilterBuilder builder(final BitbucketListDirectoryContentsFilter from) {
        return new BitbucketListDirectoryContentsFilterBuilder()
                .q(from.q())
                .sort(from.sort())
                .maxDepth(from.maxDepth());
    }

    public BitbucketListDirectoryContentsFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public BitbucketListDirectoryContentsFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public BitbucketListDirectoryContentsFilterBuilder maxDepth(final Integer maxDepth) {
        this.maxDepth = maxDepth;
        return this;
    }

    public BitbucketListDirectoryContentsFilter build() {
        return new BitbucketListDirectoryContentsFilter(q, sort, maxDepth);
    }
}
