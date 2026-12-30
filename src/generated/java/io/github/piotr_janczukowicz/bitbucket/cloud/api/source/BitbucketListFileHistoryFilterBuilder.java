package io.github.piotr_janczukowicz.bitbucket.cloud.api.source;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListFileHistoryFilterBuilder {

    private String renames;
    private String q;
    private String sort;

    private BitbucketListFileHistoryFilterBuilder() {}

    public static BitbucketListFileHistoryFilterBuilder builder() {
        return new BitbucketListFileHistoryFilterBuilder();
    }

    public static BitbucketListFileHistoryFilterBuilder builder(final BitbucketListFileHistoryFilter from) {
        return new BitbucketListFileHistoryFilterBuilder()
                .renames(from.renames())
                .q(from.q())
                .sort(from.sort());
    }

    public BitbucketListFileHistoryFilterBuilder renames(final String renames) {
        this.renames = renames;
        return this;
    }

    public BitbucketListFileHistoryFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public BitbucketListFileHistoryFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public BitbucketListFileHistoryFilter build() {
        return new BitbucketListFileHistoryFilter(renames, q, sort);
    }
}
