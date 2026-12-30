package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedWorkspaceAccessBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketWorkspaceAccess> values;

    private BitbucketPaginatedWorkspaceAccessBuilder() {}

    public static BitbucketPaginatedWorkspaceAccessBuilder builder() {
        return new BitbucketPaginatedWorkspaceAccessBuilder();
    }

    public static BitbucketPaginatedWorkspaceAccessBuilder builder(final BitbucketPaginatedWorkspaceAccess from) {
        return new BitbucketPaginatedWorkspaceAccessBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedWorkspaceAccessBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedWorkspaceAccessBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedWorkspaceAccessBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedWorkspaceAccessBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedWorkspaceAccessBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedWorkspaceAccessBuilder values(final List<BitbucketWorkspaceAccess> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedWorkspaceAccess build() {
        return new BitbucketPaginatedWorkspaceAccess(size, page, pagelen, next, previous, values);
    }
}
