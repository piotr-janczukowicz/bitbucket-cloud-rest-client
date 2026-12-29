package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedPipelineSchedulesBuilder {

    private Integer page;
    private List<BitbucketPipelineSchedule> values;
    private Integer size;
    private Integer pagelen;
    private String next;
    private String previous;

    private BitbucketPaginatedPipelineSchedulesBuilder() {}

    public static BitbucketPaginatedPipelineSchedulesBuilder builder() {
        return new BitbucketPaginatedPipelineSchedulesBuilder();
    }

    public static BitbucketPaginatedPipelineSchedulesBuilder builder(final BitbucketPaginatedPipelineSchedules from) {
        return new BitbucketPaginatedPipelineSchedulesBuilder()
                .page(from.page())
                .values(from.values())
                .size(from.size())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous());
    }

    public BitbucketPaginatedPipelineSchedulesBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedPipelineSchedulesBuilder values(final List<BitbucketPipelineSchedule> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedPipelineSchedulesBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedPipelineSchedulesBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedPipelineSchedulesBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedPipelineSchedulesBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedPipelineSchedules build() {
        return new BitbucketPaginatedPipelineSchedules(page, values, size, pagelen, next, previous);
    }
}
