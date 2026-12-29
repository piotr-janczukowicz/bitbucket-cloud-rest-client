package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedAnnotationsBuilder {

    private Integer page;
    private List<BitbucketReportAnnotation> values;
    private Integer size;
    private Integer pagelen;
    private String next;
    private String previous;

    private BitbucketPaginatedAnnotationsBuilder() {}

    public static BitbucketPaginatedAnnotationsBuilder builder() {
        return new BitbucketPaginatedAnnotationsBuilder();
    }

    public static BitbucketPaginatedAnnotationsBuilder builder(final BitbucketPaginatedAnnotations from) {
        return new BitbucketPaginatedAnnotationsBuilder()
                .page(from.page())
                .values(from.values())
                .size(from.size())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous());
    }

    public BitbucketPaginatedAnnotationsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedAnnotationsBuilder values(final List<BitbucketReportAnnotation> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedAnnotationsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedAnnotationsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedAnnotationsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedAnnotationsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedAnnotations build() {
        return new BitbucketPaginatedAnnotations(page, values, size, pagelen, next, previous);
    }
}
