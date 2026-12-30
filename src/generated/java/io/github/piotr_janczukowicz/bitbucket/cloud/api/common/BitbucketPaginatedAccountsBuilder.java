package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedAccountsBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketAccount> values;

    private BitbucketPaginatedAccountsBuilder() {}

    public static BitbucketPaginatedAccountsBuilder builder() {
        return new BitbucketPaginatedAccountsBuilder();
    }

    public static BitbucketPaginatedAccountsBuilder builder(final BitbucketPaginatedAccounts from) {
        return new BitbucketPaginatedAccountsBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedAccountsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedAccountsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedAccountsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedAccountsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedAccountsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedAccountsBuilder values(final List<BitbucketAccount> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedAccounts build() {
        return new BitbucketPaginatedAccounts(size, page, pagelen, next, previous, values);
    }
}
