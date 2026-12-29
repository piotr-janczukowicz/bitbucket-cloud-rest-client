package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedFileConflictsBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketFileConflict> values;

    private BitbucketPaginatedFileConflictsBuilder() {}

    public static BitbucketPaginatedFileConflictsBuilder builder() {
        return new BitbucketPaginatedFileConflictsBuilder();
    }

    public static BitbucketPaginatedFileConflictsBuilder builder(final BitbucketPaginatedFileConflicts from) {
        return new BitbucketPaginatedFileConflictsBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedFileConflictsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedFileConflictsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedFileConflictsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedFileConflictsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedFileConflictsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedFileConflictsBuilder values(final List<BitbucketFileConflict> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedFileConflicts build() {
        return new BitbucketPaginatedFileConflicts(size, page, pagelen, next, previous, values);
    }
}
