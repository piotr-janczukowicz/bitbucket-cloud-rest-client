package io.github.piotr_janczukowicz.bitbucket.cloud.api.gpg;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedGpgUserKeysBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketGpgAccountKey> values;

    private BitbucketPaginatedGpgUserKeysBuilder() {}

    public static BitbucketPaginatedGpgUserKeysBuilder builder() {
        return new BitbucketPaginatedGpgUserKeysBuilder();
    }

    public static BitbucketPaginatedGpgUserKeysBuilder builder(final BitbucketPaginatedGpgUserKeys from) {
        return new BitbucketPaginatedGpgUserKeysBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedGpgUserKeysBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedGpgUserKeysBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedGpgUserKeysBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedGpgUserKeysBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedGpgUserKeysBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedGpgUserKeysBuilder values(final List<BitbucketGpgAccountKey> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedGpgUserKeys build() {
        return new BitbucketPaginatedGpgUserKeys(size, page, pagelen, next, previous, values);
    }
}
