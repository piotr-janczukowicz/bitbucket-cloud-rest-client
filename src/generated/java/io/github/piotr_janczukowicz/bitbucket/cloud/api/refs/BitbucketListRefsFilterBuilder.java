package io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListRefsFilterBuilder {

    private String q;
    private String sort;

    private BitbucketListRefsFilterBuilder() {}

    public static BitbucketListRefsFilterBuilder builder() {
        return new BitbucketListRefsFilterBuilder();
    }

    public static BitbucketListRefsFilterBuilder builder(final BitbucketListRefsFilter from) {
        return new BitbucketListRefsFilterBuilder()
                .q(from.q())
                .sort(from.sort());
    }

    public BitbucketListRefsFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public BitbucketListRefsFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public BitbucketListRefsFilter build() {
        return new BitbucketListRefsFilter(q, sort);
    }
}
