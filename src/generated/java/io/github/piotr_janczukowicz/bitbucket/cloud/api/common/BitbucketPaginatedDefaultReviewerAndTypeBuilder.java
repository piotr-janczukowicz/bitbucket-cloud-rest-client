package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedDefaultReviewerAndTypeBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketDefaultReviewerAndType> values;

    private BitbucketPaginatedDefaultReviewerAndTypeBuilder() {}

    public static BitbucketPaginatedDefaultReviewerAndTypeBuilder builder() {
        return new BitbucketPaginatedDefaultReviewerAndTypeBuilder();
    }

    public static BitbucketPaginatedDefaultReviewerAndTypeBuilder builder(final BitbucketPaginatedDefaultReviewerAndType from) {
        return new BitbucketPaginatedDefaultReviewerAndTypeBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedDefaultReviewerAndTypeBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedDefaultReviewerAndTypeBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedDefaultReviewerAndTypeBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedDefaultReviewerAndTypeBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedDefaultReviewerAndTypeBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedDefaultReviewerAndTypeBuilder values(final List<BitbucketDefaultReviewerAndType> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedDefaultReviewerAndType build() {
        return new BitbucketPaginatedDefaultReviewerAndType(size, page, pagelen, next, previous, values);
    }
}
