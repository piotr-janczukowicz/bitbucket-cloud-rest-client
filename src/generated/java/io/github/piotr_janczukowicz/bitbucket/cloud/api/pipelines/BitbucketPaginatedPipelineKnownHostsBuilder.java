package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedPipelineKnownHostsBuilder {

    private Integer page;
    private List<BitbucketPipelineKnownHost> values;
    private Integer size;
    private Integer pagelen;
    private String next;
    private String previous;

    private BitbucketPaginatedPipelineKnownHostsBuilder() {}

    public static BitbucketPaginatedPipelineKnownHostsBuilder builder() {
        return new BitbucketPaginatedPipelineKnownHostsBuilder();
    }

    public static BitbucketPaginatedPipelineKnownHostsBuilder builder(final BitbucketPaginatedPipelineKnownHosts from) {
        return new BitbucketPaginatedPipelineKnownHostsBuilder()
                .page(from.page())
                .values(from.values())
                .size(from.size())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous());
    }

    public BitbucketPaginatedPipelineKnownHostsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedPipelineKnownHostsBuilder values(final List<BitbucketPipelineKnownHost> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedPipelineKnownHostsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedPipelineKnownHostsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedPipelineKnownHostsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedPipelineKnownHostsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedPipelineKnownHosts build() {
        return new BitbucketPaginatedPipelineKnownHosts(page, values, size, pagelen, next, previous);
    }
}
