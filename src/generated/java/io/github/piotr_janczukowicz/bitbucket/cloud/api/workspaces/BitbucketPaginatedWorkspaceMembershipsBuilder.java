package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedWorkspaceMembershipsBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketWorkspaceMembership> values;

    private BitbucketPaginatedWorkspaceMembershipsBuilder() {}

    public static BitbucketPaginatedWorkspaceMembershipsBuilder builder() {
        return new BitbucketPaginatedWorkspaceMembershipsBuilder();
    }

    public static BitbucketPaginatedWorkspaceMembershipsBuilder builder(final BitbucketPaginatedWorkspaceMemberships from) {
        return new BitbucketPaginatedWorkspaceMembershipsBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedWorkspaceMembershipsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedWorkspaceMembershipsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedWorkspaceMembershipsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedWorkspaceMembershipsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedWorkspaceMembershipsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedWorkspaceMembershipsBuilder values(final List<BitbucketWorkspaceMembership> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedWorkspaceMemberships build() {
        return new BitbucketPaginatedWorkspaceMemberships(size, page, pagelen, next, previous, values);
    }
}
