package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedChangesetBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketCommit> values;

    private BitbucketPaginatedChangesetBuilder() {}

    public static BitbucketPaginatedChangesetBuilder builder() {
        return new BitbucketPaginatedChangesetBuilder();
    }

    public static BitbucketPaginatedChangesetBuilder builder(final BitbucketPaginatedChangeset from) {
        return new BitbucketPaginatedChangesetBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedChangesetBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedChangesetBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedChangesetBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedChangesetBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedChangesetBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedChangesetBuilder values(final List<BitbucketCommit> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedChangeset build() {
        return new BitbucketPaginatedChangeset(size, page, pagelen, next, previous, values);
    }
}
