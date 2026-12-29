package io.github.piotr_janczukowicz.bitbucket.cloud.api.ssh;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedSshUserKeysBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketSshAccountKey> values;

    private BitbucketPaginatedSshUserKeysBuilder() {}

    public static BitbucketPaginatedSshUserKeysBuilder builder() {
        return new BitbucketPaginatedSshUserKeysBuilder();
    }

    public static BitbucketPaginatedSshUserKeysBuilder builder(final BitbucketPaginatedSshUserKeys from) {
        return new BitbucketPaginatedSshUserKeysBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedSshUserKeysBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedSshUserKeysBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedSshUserKeysBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedSshUserKeysBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedSshUserKeysBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedSshUserKeysBuilder values(final List<BitbucketSshAccountKey> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedSshUserKeys build() {
        return new BitbucketPaginatedSshUserKeys(size, page, pagelen, next, previous, values);
    }
}
