package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedProjectUserPermissionsBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketProjectUserPermission> values;

    private BitbucketPaginatedProjectUserPermissionsBuilder() {}

    public static BitbucketPaginatedProjectUserPermissionsBuilder builder() {
        return new BitbucketPaginatedProjectUserPermissionsBuilder();
    }

    public static BitbucketPaginatedProjectUserPermissionsBuilder builder(final BitbucketPaginatedProjectUserPermissions from) {
        return new BitbucketPaginatedProjectUserPermissionsBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedProjectUserPermissionsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedProjectUserPermissionsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedProjectUserPermissionsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedProjectUserPermissionsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedProjectUserPermissionsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedProjectUserPermissionsBuilder values(final List<BitbucketProjectUserPermission> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedProjectUserPermissions build() {
        return new BitbucketPaginatedProjectUserPermissions(size, page, pagelen, next, previous, values);
    }
}
