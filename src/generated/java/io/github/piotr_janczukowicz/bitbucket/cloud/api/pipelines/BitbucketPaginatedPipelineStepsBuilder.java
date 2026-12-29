package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedPipelineStepsBuilder {

    private Integer page;
    private List<BitbucketPipelineStep> values;
    private Integer size;
    private Integer pagelen;
    private String next;
    private String previous;

    private BitbucketPaginatedPipelineStepsBuilder() {}

    public static BitbucketPaginatedPipelineStepsBuilder builder() {
        return new BitbucketPaginatedPipelineStepsBuilder();
    }

    public static BitbucketPaginatedPipelineStepsBuilder builder(final BitbucketPaginatedPipelineSteps from) {
        return new BitbucketPaginatedPipelineStepsBuilder()
                .page(from.page())
                .values(from.values())
                .size(from.size())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous());
    }

    public BitbucketPaginatedPipelineStepsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedPipelineStepsBuilder values(final List<BitbucketPipelineStep> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedPipelineStepsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedPipelineStepsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedPipelineStepsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedPipelineStepsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedPipelineSteps build() {
        return new BitbucketPaginatedPipelineSteps(page, values, size, pagelen, next, previous);
    }
}
