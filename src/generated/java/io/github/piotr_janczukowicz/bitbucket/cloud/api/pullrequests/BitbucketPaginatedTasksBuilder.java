package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedTasksBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketPullRequestCommentTask> values;

    private BitbucketPaginatedTasksBuilder() {}

    public static BitbucketPaginatedTasksBuilder builder() {
        return new BitbucketPaginatedTasksBuilder();
    }

    public static BitbucketPaginatedTasksBuilder builder(final BitbucketPaginatedTasks from) {
        return new BitbucketPaginatedTasksBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedTasksBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedTasksBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedTasksBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedTasksBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedTasksBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedTasksBuilder values(final List<BitbucketPullRequestCommentTask> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedTasks build() {
        return new BitbucketPaginatedTasks(size, page, pagelen, next, previous, values);
    }
}
