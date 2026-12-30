package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedPipelineScheduleExecutionsBuilder {

    private Integer page;
    private List<BitbucketPipelineScheduleExecution> values;
    private Integer size;
    private Integer pagelen;
    private String next;
    private String previous;

    private BitbucketPaginatedPipelineScheduleExecutionsBuilder() {}

    public static BitbucketPaginatedPipelineScheduleExecutionsBuilder builder() {
        return new BitbucketPaginatedPipelineScheduleExecutionsBuilder();
    }

    public static BitbucketPaginatedPipelineScheduleExecutionsBuilder builder(final BitbucketPaginatedPipelineScheduleExecutions from) {
        return new BitbucketPaginatedPipelineScheduleExecutionsBuilder()
                .page(from.page())
                .values(from.values())
                .size(from.size())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous());
    }

    public BitbucketPaginatedPipelineScheduleExecutionsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedPipelineScheduleExecutionsBuilder values(final List<BitbucketPipelineScheduleExecution> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedPipelineScheduleExecutionsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedPipelineScheduleExecutionsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedPipelineScheduleExecutionsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedPipelineScheduleExecutionsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedPipelineScheduleExecutions build() {
        return new BitbucketPaginatedPipelineScheduleExecutions(page, values, size, pagelen, next, previous);
    }
}
