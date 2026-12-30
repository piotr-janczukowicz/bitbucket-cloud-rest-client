package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipeline;
import java.util.List;

@Generated
public final class BitbucketPaginatedPipelinesBuilder {

    private Integer page;
    private List<BitbucketPipeline> values;
    private Integer size;
    private Integer pagelen;
    private String next;
    private String previous;

    private BitbucketPaginatedPipelinesBuilder() {}

    public static BitbucketPaginatedPipelinesBuilder builder() {
        return new BitbucketPaginatedPipelinesBuilder();
    }

    public static BitbucketPaginatedPipelinesBuilder builder(final BitbucketPaginatedPipelines from) {
        return new BitbucketPaginatedPipelinesBuilder()
                .page(from.page())
                .values(from.values())
                .size(from.size())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous());
    }

    public BitbucketPaginatedPipelinesBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedPipelinesBuilder values(final List<BitbucketPipeline> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedPipelinesBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedPipelinesBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedPipelinesBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedPipelinesBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedPipelines build() {
        return new BitbucketPaginatedPipelines(page, values, size, pagelen, next, previous);
    }
}
