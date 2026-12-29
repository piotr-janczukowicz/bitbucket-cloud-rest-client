package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedCommitStatusesBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketCommitStatus> values;

    private BitbucketPaginatedCommitStatusesBuilder() {}

    public static BitbucketPaginatedCommitStatusesBuilder builder() {
        return new BitbucketPaginatedCommitStatusesBuilder();
    }

    public static BitbucketPaginatedCommitStatusesBuilder builder(final BitbucketPaginatedCommitStatuses from) {
        return new BitbucketPaginatedCommitStatusesBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedCommitStatusesBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedCommitStatusesBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedCommitStatusesBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedCommitStatusesBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedCommitStatusesBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedCommitStatusesBuilder values(final List<BitbucketCommitStatus> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedCommitStatuses build() {
        return new BitbucketPaginatedCommitStatuses(size, page, pagelen, next, previous, values);
    }
}
