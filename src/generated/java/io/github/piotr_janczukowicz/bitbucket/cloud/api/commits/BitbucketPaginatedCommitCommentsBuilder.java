package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitComment;
import java.util.List;

@Generated
public final class BitbucketPaginatedCommitCommentsBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketCommitComment> values;

    private BitbucketPaginatedCommitCommentsBuilder() {}

    public static BitbucketPaginatedCommitCommentsBuilder builder() {
        return new BitbucketPaginatedCommitCommentsBuilder();
    }

    public static BitbucketPaginatedCommitCommentsBuilder builder(final BitbucketPaginatedCommitComments from) {
        return new BitbucketPaginatedCommitCommentsBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedCommitCommentsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedCommitCommentsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedCommitCommentsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedCommitCommentsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedCommitCommentsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedCommitCommentsBuilder values(final List<BitbucketCommitComment> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedCommitComments build() {
        return new BitbucketPaginatedCommitComments(size, page, pagelen, next, previous, values);
    }
}
