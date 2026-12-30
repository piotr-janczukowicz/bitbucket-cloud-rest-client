package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListBranchRestrictionsFilterBuilder {

    private String kind;
    private String pattern;

    private BitbucketListBranchRestrictionsFilterBuilder() {}

    public static BitbucketListBranchRestrictionsFilterBuilder builder() {
        return new BitbucketListBranchRestrictionsFilterBuilder();
    }

    public static BitbucketListBranchRestrictionsFilterBuilder builder(final BitbucketListBranchRestrictionsFilter from) {
        return new BitbucketListBranchRestrictionsFilterBuilder()
                .kind(from.kind())
                .pattern(from.pattern());
    }

    public BitbucketListBranchRestrictionsFilterBuilder kind(final String kind) {
        this.kind = kind;
        return this;
    }

    public BitbucketListBranchRestrictionsFilterBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public BitbucketListBranchRestrictionsFilter build() {
        return new BitbucketListBranchRestrictionsFilter(kind, pattern);
    }
}
