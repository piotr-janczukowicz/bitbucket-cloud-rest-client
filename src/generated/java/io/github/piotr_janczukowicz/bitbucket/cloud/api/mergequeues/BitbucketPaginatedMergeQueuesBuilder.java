package io.github.piotr_janczukowicz.bitbucket.cloud.api.mergequeues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketMergeQueue;
import java.util.List;

@Generated
public final class BitbucketPaginatedMergeQueuesBuilder {

    private Integer page;
    private Integer size;
    private Integer pagelen;
    private List<BitbucketMergeQueue> values;
    private String next;

    private BitbucketPaginatedMergeQueuesBuilder() {}

    public static BitbucketPaginatedMergeQueuesBuilder builder() {
        return new BitbucketPaginatedMergeQueuesBuilder();
    }

    public static BitbucketPaginatedMergeQueuesBuilder builder(final BitbucketPaginatedMergeQueues from) {
        return new BitbucketPaginatedMergeQueuesBuilder()
                .page(from.page())
                .size(from.size())
                .pagelen(from.pagelen())
                .values(from.values())
                .next(from.next());
    }

    public BitbucketPaginatedMergeQueuesBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedMergeQueuesBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedMergeQueuesBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedMergeQueuesBuilder values(final List<BitbucketMergeQueue> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedMergeQueuesBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedMergeQueues build() {
        return new BitbucketPaginatedMergeQueues(page, size, pagelen, values, next);
    }
}
