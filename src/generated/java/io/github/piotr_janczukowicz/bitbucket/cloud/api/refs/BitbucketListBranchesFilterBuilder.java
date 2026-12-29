package io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListBranchesFilterBuilder {

    private String q;
    private String sort;

    private BitbucketListBranchesFilterBuilder() {}

    public static BitbucketListBranchesFilterBuilder builder() {
        return new BitbucketListBranchesFilterBuilder();
    }

    public static BitbucketListBranchesFilterBuilder builder(final BitbucketListBranchesFilter from) {
        return new BitbucketListBranchesFilterBuilder()
                .q(from.q())
                .sort(from.sort());
    }

    public BitbucketListBranchesFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public BitbucketListBranchesFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public BitbucketListBranchesFilter build() {
        return new BitbucketListBranchesFilter(q, sort);
    }
}
