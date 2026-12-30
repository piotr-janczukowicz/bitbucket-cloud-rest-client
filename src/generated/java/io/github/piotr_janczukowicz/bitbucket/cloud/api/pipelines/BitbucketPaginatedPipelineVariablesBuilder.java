package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineVariable;
import java.util.List;

@Generated
public final class BitbucketPaginatedPipelineVariablesBuilder {

    private Integer page;
    private List<BitbucketPipelineVariable> values;
    private Integer size;
    private Integer pagelen;
    private String next;
    private String previous;

    private BitbucketPaginatedPipelineVariablesBuilder() {}

    public static BitbucketPaginatedPipelineVariablesBuilder builder() {
        return new BitbucketPaginatedPipelineVariablesBuilder();
    }

    public static BitbucketPaginatedPipelineVariablesBuilder builder(final BitbucketPaginatedPipelineVariables from) {
        return new BitbucketPaginatedPipelineVariablesBuilder()
                .page(from.page())
                .values(from.values())
                .size(from.size())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous());
    }

    public BitbucketPaginatedPipelineVariablesBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedPipelineVariablesBuilder values(final List<BitbucketPipelineVariable> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedPipelineVariablesBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedPipelineVariablesBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedPipelineVariablesBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedPipelineVariablesBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedPipelineVariables build() {
        return new BitbucketPaginatedPipelineVariables(page, values, size, pagelen, next, previous);
    }
}
