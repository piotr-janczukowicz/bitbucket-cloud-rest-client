package io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListTagsFilterBuilder {

    private String q;
    private String sort;

    private BitbucketListTagsFilterBuilder() {}

    public static BitbucketListTagsFilterBuilder builder() {
        return new BitbucketListTagsFilterBuilder();
    }

    public static BitbucketListTagsFilterBuilder builder(final BitbucketListTagsFilter from) {
        return new BitbucketListTagsFilterBuilder()
                .q(from.q())
                .sort(from.sort());
    }

    public BitbucketListTagsFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public BitbucketListTagsFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public BitbucketListTagsFilter build() {
        return new BitbucketListTagsFilter(q, sort);
    }
}
