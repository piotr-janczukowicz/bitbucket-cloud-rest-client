package io.github.piotr_janczukowicz.bitbucket.cloud.api.commitstatuses;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListCommitStatusesForCommitFilterBuilder {

    private String refname;
    private String q;
    private String sort;

    private BitbucketListCommitStatusesForCommitFilterBuilder() {}

    public static BitbucketListCommitStatusesForCommitFilterBuilder builder() {
        return new BitbucketListCommitStatusesForCommitFilterBuilder();
    }

    public static BitbucketListCommitStatusesForCommitFilterBuilder builder(final BitbucketListCommitStatusesForCommitFilter from) {
        return new BitbucketListCommitStatusesForCommitFilterBuilder()
                .refname(from.refname())
                .q(from.q())
                .sort(from.sort());
    }

    public BitbucketListCommitStatusesForCommitFilterBuilder refname(final String refname) {
        this.refname = refname;
        return this;
    }

    public BitbucketListCommitStatusesForCommitFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public BitbucketListCommitStatusesForCommitFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public BitbucketListCommitStatusesForCommitFilter build() {
        return new BitbucketListCommitStatusesForCommitFilter(refname, q, sort);
    }
}
