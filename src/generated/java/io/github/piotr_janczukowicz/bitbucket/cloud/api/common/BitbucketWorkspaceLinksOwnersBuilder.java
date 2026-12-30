package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketWorkspaceLinksOwnersBuilder {

    private String href;
    private String name;

    private BitbucketWorkspaceLinksOwnersBuilder() {}

    public static BitbucketWorkspaceLinksOwnersBuilder builder() {
        return new BitbucketWorkspaceLinksOwnersBuilder();
    }

    public static BitbucketWorkspaceLinksOwnersBuilder builder(final BitbucketWorkspaceLinksOwners from) {
        return new BitbucketWorkspaceLinksOwnersBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketWorkspaceLinksOwnersBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketWorkspaceLinksOwnersBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketWorkspaceLinksOwners build() {
        return new BitbucketWorkspaceLinksOwners(href, name);
    }
}
