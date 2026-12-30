package io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketBranch;
import java.util.List;

@Generated
public final class BitbucketPaginatedBranchesBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketBranch> values;

    private BitbucketPaginatedBranchesBuilder() {}

    public static BitbucketPaginatedBranchesBuilder builder() {
        return new BitbucketPaginatedBranchesBuilder();
    }

    public static BitbucketPaginatedBranchesBuilder builder(final BitbucketPaginatedBranches from) {
        return new BitbucketPaginatedBranchesBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedBranchesBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedBranchesBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedBranchesBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedBranchesBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedBranchesBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedBranchesBuilder values(final List<BitbucketBranch> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedBranches build() {
        return new BitbucketPaginatedBranches(size, page, pagelen, next, previous, values);
    }
}
