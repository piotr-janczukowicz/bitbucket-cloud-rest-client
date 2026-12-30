package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListWorkspacesForCurrentUserFilterBuilder {

    private String q;
    private String sort;
    private Boolean administrator;

    private BitbucketListWorkspacesForCurrentUserFilterBuilder() {}

    public static BitbucketListWorkspacesForCurrentUserFilterBuilder builder() {
        return new BitbucketListWorkspacesForCurrentUserFilterBuilder();
    }

    public static BitbucketListWorkspacesForCurrentUserFilterBuilder builder(
            final BitbucketListWorkspacesForCurrentUserFilter from) {
        return new BitbucketListWorkspacesForCurrentUserFilterBuilder()
                .q(from.q())
                .sort(from.sort())
                .administrator(from.administrator());
    }

    public BitbucketListWorkspacesForCurrentUserFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public BitbucketListWorkspacesForCurrentUserFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public BitbucketListWorkspacesForCurrentUserFilterBuilder administrator(final Boolean administrator) {
        this.administrator = administrator;
        return this;
    }

    public BitbucketListWorkspacesForCurrentUserFilter build() {
        return new BitbucketListWorkspacesForCurrentUserFilter(q, sort, administrator);
    }
}
