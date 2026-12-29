package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListCommitCommentsFilterBuilder {

    private String q;
    private String sort;

    private BitbucketListCommitCommentsFilterBuilder() {}

    public static BitbucketListCommitCommentsFilterBuilder builder() {
        return new BitbucketListCommitCommentsFilterBuilder();
    }

    public static BitbucketListCommitCommentsFilterBuilder builder(final BitbucketListCommitCommentsFilter from) {
        return new BitbucketListCommitCommentsFilterBuilder()
                .q(from.q())
                .sort(from.sort());
    }

    public BitbucketListCommitCommentsFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public BitbucketListCommitCommentsFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public BitbucketListCommitCommentsFilter build() {
        return new BitbucketListCommitCommentsFilter(q, sort);
    }
}
