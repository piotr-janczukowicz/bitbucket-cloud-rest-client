package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedPullRequestsBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketPullRequest> values;

    private BitbucketPaginatedPullRequestsBuilder() {}

    public static BitbucketPaginatedPullRequestsBuilder builder() {
        return new BitbucketPaginatedPullRequestsBuilder();
    }

    public static BitbucketPaginatedPullRequestsBuilder builder(final BitbucketPaginatedPullRequests from) {
        return new BitbucketPaginatedPullRequestsBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedPullRequestsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedPullRequestsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedPullRequestsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedPullRequestsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedPullRequestsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedPullRequestsBuilder values(final List<BitbucketPullRequest> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedPullRequests build() {
        return new BitbucketPaginatedPullRequests(size, page, pagelen, next, previous, values);
    }
}
