package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedReportsBuilder {

    private Integer page;
    private List<BitbucketReport> values;
    private Integer size;
    private Integer pagelen;
    private String next;
    private String previous;

    private BitbucketPaginatedReportsBuilder() {}

    public static BitbucketPaginatedReportsBuilder builder() {
        return new BitbucketPaginatedReportsBuilder();
    }

    public static BitbucketPaginatedReportsBuilder builder(final BitbucketPaginatedReports from) {
        return new BitbucketPaginatedReportsBuilder()
                .page(from.page())
                .values(from.values())
                .size(from.size())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous());
    }

    public BitbucketPaginatedReportsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedReportsBuilder values(final List<BitbucketReport> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedReportsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedReportsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedReportsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedReportsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedReports build() {
        return new BitbucketPaginatedReports(page, values, size, pagelen, next, previous);
    }
}
