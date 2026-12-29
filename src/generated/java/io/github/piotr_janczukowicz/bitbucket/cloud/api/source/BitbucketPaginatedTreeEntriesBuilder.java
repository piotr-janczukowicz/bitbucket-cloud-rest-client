package io.github.piotr_janczukowicz.bitbucket.cloud.api.source;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedTreeEntriesBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketTreeEntry> values;

    private BitbucketPaginatedTreeEntriesBuilder() {}

    public static BitbucketPaginatedTreeEntriesBuilder builder() {
        return new BitbucketPaginatedTreeEntriesBuilder();
    }

    public static BitbucketPaginatedTreeEntriesBuilder builder(final BitbucketPaginatedTreeEntries from) {
        return new BitbucketPaginatedTreeEntriesBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedTreeEntriesBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedTreeEntriesBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedTreeEntriesBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedTreeEntriesBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedTreeEntriesBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedTreeEntriesBuilder values(final List<BitbucketTreeEntry> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedTreeEntries build() {
        return new BitbucketPaginatedTreeEntries(size, page, pagelen, next, previous, values);
    }
}
