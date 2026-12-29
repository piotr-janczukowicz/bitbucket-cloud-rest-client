package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedRepositoryUserPermissionsBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketRepositoryUserPermission> values;

    private BitbucketPaginatedRepositoryUserPermissionsBuilder() {}

    public static BitbucketPaginatedRepositoryUserPermissionsBuilder builder() {
        return new BitbucketPaginatedRepositoryUserPermissionsBuilder();
    }

    public static BitbucketPaginatedRepositoryUserPermissionsBuilder builder(final BitbucketPaginatedRepositoryUserPermissions from) {
        return new BitbucketPaginatedRepositoryUserPermissionsBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedRepositoryUserPermissionsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedRepositoryUserPermissionsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedRepositoryUserPermissionsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedRepositoryUserPermissionsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedRepositoryUserPermissionsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedRepositoryUserPermissionsBuilder values(final List<BitbucketRepositoryUserPermission> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedRepositoryUserPermissions build() {
        return new BitbucketPaginatedRepositoryUserPermissions(size, page, pagelen, next, previous, values);
    }
}
