package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedDiffStatsBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketDiffStat> values;

    private BitbucketPaginatedDiffStatsBuilder() {}

    public static BitbucketPaginatedDiffStatsBuilder builder() {
        return new BitbucketPaginatedDiffStatsBuilder();
    }

    public static BitbucketPaginatedDiffStatsBuilder builder(final BitbucketPaginatedDiffStats from) {
        return new BitbucketPaginatedDiffStatsBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedDiffStatsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedDiffStatsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedDiffStatsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedDiffStatsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedDiffStatsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedDiffStatsBuilder values(final List<BitbucketDiffStat> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedDiffStats build() {
        return new BitbucketPaginatedDiffStats(size, page, pagelen, next, previous, values);
    }
}
