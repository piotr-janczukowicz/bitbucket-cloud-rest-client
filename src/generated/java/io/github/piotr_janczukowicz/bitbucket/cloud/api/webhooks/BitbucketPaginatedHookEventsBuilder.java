package io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedHookEventsBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketHookEvent> values;

    private BitbucketPaginatedHookEventsBuilder() {}

    public static BitbucketPaginatedHookEventsBuilder builder() {
        return new BitbucketPaginatedHookEventsBuilder();
    }

    public static BitbucketPaginatedHookEventsBuilder builder(final BitbucketPaginatedHookEvents from) {
        return new BitbucketPaginatedHookEventsBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedHookEventsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedHookEventsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedHookEventsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedHookEventsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedHookEventsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedHookEventsBuilder values(final List<BitbucketHookEvent> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedHookEvents build() {
        return new BitbucketPaginatedHookEvents(size, page, pagelen, next, previous, values);
    }
}
