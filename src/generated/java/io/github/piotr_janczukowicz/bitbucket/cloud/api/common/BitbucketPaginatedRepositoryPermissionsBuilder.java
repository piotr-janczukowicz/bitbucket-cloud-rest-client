package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedRepositoryPermissionsBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketRepositoryPermission> values;

    private BitbucketPaginatedRepositoryPermissionsBuilder() {}

    public static BitbucketPaginatedRepositoryPermissionsBuilder builder() {
        return new BitbucketPaginatedRepositoryPermissionsBuilder();
    }

    public static BitbucketPaginatedRepositoryPermissionsBuilder builder(final BitbucketPaginatedRepositoryPermissions from) {
        return new BitbucketPaginatedRepositoryPermissionsBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedRepositoryPermissionsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedRepositoryPermissionsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedRepositoryPermissionsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedRepositoryPermissionsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedRepositoryPermissionsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedRepositoryPermissionsBuilder values(final List<BitbucketRepositoryPermission> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedRepositoryPermissions build() {
        return new BitbucketPaginatedRepositoryPermissions(size, page, pagelen, next, previous, values);
    }
}
