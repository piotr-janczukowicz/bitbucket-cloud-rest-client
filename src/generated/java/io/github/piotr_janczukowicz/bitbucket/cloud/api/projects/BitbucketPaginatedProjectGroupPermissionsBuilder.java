package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedProjectGroupPermissionsBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketProjectGroupPermission> values;

    private BitbucketPaginatedProjectGroupPermissionsBuilder() {}

    public static BitbucketPaginatedProjectGroupPermissionsBuilder builder() {
        return new BitbucketPaginatedProjectGroupPermissionsBuilder();
    }

    public static BitbucketPaginatedProjectGroupPermissionsBuilder builder(final BitbucketPaginatedProjectGroupPermissions from) {
        return new BitbucketPaginatedProjectGroupPermissionsBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedProjectGroupPermissionsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedProjectGroupPermissionsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedProjectGroupPermissionsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedProjectGroupPermissionsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedProjectGroupPermissionsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedProjectGroupPermissionsBuilder values(final List<BitbucketProjectGroupPermission> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedProjectGroupPermissions build() {
        return new BitbucketPaginatedProjectGroupPermissions(size, page, pagelen, next, previous, values);
    }
}
