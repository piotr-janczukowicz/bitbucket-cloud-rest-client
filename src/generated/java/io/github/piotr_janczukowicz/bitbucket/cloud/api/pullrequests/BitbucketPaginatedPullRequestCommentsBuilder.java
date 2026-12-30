package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestComment;
import java.util.List;

@Generated
public final class BitbucketPaginatedPullRequestCommentsBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketPullRequestComment> values;

    private BitbucketPaginatedPullRequestCommentsBuilder() {}

    public static BitbucketPaginatedPullRequestCommentsBuilder builder() {
        return new BitbucketPaginatedPullRequestCommentsBuilder();
    }

    public static BitbucketPaginatedPullRequestCommentsBuilder builder(final BitbucketPaginatedPullRequestComments from) {
        return new BitbucketPaginatedPullRequestCommentsBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedPullRequestCommentsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedPullRequestCommentsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedPullRequestCommentsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedPullRequestCommentsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedPullRequestCommentsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedPullRequestCommentsBuilder values(final List<BitbucketPullRequestComment> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedPullRequestComments build() {
        return new BitbucketPaginatedPullRequestComments(size, page, pagelen, next, previous, values);
    }
}
