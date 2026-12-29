package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedRepositoryGroupPermissionsBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketRepositoryGroupPermission> values;

    private BitbucketPaginatedRepositoryGroupPermissionsBuilder() {}

    public static BitbucketPaginatedRepositoryGroupPermissionsBuilder builder() {
        return new BitbucketPaginatedRepositoryGroupPermissionsBuilder();
    }

    public static BitbucketPaginatedRepositoryGroupPermissionsBuilder builder(final BitbucketPaginatedRepositoryGroupPermissions from) {
        return new BitbucketPaginatedRepositoryGroupPermissionsBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedRepositoryGroupPermissionsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedRepositoryGroupPermissionsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedRepositoryGroupPermissionsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedRepositoryGroupPermissionsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedRepositoryGroupPermissionsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedRepositoryGroupPermissionsBuilder values(final List<BitbucketRepositoryGroupPermission> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedRepositoryGroupPermissions build() {
        return new BitbucketPaginatedRepositoryGroupPermissions(size, page, pagelen, next, previous, values);
    }
}
