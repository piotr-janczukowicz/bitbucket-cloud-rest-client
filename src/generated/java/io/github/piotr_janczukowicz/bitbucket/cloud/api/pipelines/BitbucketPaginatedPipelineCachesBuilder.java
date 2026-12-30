package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedPipelineCachesBuilder {

    private Integer page;
    private List<BitbucketPipelineCache> values;
    private Integer size;
    private Integer pagelen;
    private String next;
    private String previous;

    private BitbucketPaginatedPipelineCachesBuilder() {}

    public static BitbucketPaginatedPipelineCachesBuilder builder() {
        return new BitbucketPaginatedPipelineCachesBuilder();
    }

    public static BitbucketPaginatedPipelineCachesBuilder builder(final BitbucketPaginatedPipelineCaches from) {
        return new BitbucketPaginatedPipelineCachesBuilder()
                .page(from.page())
                .values(from.values())
                .size(from.size())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous());
    }

    public BitbucketPaginatedPipelineCachesBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedPipelineCachesBuilder values(final List<BitbucketPipelineCache> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedPipelineCachesBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedPipelineCachesBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedPipelineCachesBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedPipelineCachesBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedPipelineCaches build() {
        return new BitbucketPaginatedPipelineCaches(page, values, size, pagelen, next, previous);
    }
}
