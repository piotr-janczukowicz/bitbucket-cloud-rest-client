package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedPipelineRunnersBuilder {

    private Integer page;
    private List<BitbucketPipelineRunner> values;
    private Integer size;
    private Integer pagelen;
    private String next;
    private String previous;

    private BitbucketPaginatedPipelineRunnersBuilder() {}

    public static BitbucketPaginatedPipelineRunnersBuilder builder() {
        return new BitbucketPaginatedPipelineRunnersBuilder();
    }

    public static BitbucketPaginatedPipelineRunnersBuilder builder(final BitbucketPaginatedPipelineRunners from) {
        return new BitbucketPaginatedPipelineRunnersBuilder()
                .page(from.page())
                .values(from.values())
                .size(from.size())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous());
    }

    public BitbucketPaginatedPipelineRunnersBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedPipelineRunnersBuilder values(final List<BitbucketPipelineRunner> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedPipelineRunnersBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedPipelineRunnersBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedPipelineRunnersBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedPipelineRunnersBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedPipelineRunners build() {
        return new BitbucketPaginatedPipelineRunners(page, values, size, pagelen, next, previous);
    }
}
