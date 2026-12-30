package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedBranchRestrictionsBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketBranchRestriction> values;

    private BitbucketPaginatedBranchRestrictionsBuilder() {}

    public static BitbucketPaginatedBranchRestrictionsBuilder builder() {
        return new BitbucketPaginatedBranchRestrictionsBuilder();
    }

    public static BitbucketPaginatedBranchRestrictionsBuilder builder(final BitbucketPaginatedBranchRestrictions from) {
        return new BitbucketPaginatedBranchRestrictionsBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedBranchRestrictionsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedBranchRestrictionsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedBranchRestrictionsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedBranchRestrictionsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedBranchRestrictionsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedBranchRestrictionsBuilder values(final List<BitbucketBranchRestriction> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedBranchRestrictions build() {
        return new BitbucketPaginatedBranchRestrictions(size, page, pagelen, next, previous, values);
    }
}
