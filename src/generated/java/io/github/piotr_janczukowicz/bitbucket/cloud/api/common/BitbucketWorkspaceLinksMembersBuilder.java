package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketWorkspaceLinksMembersBuilder {

    private String href;
    private String name;

    private BitbucketWorkspaceLinksMembersBuilder() {}

    public static BitbucketWorkspaceLinksMembersBuilder builder() {
        return new BitbucketWorkspaceLinksMembersBuilder();
    }

    public static BitbucketWorkspaceLinksMembersBuilder builder(final BitbucketWorkspaceLinksMembers from) {
        return new BitbucketWorkspaceLinksMembersBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketWorkspaceLinksMembersBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketWorkspaceLinksMembersBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketWorkspaceLinksMembers build() {
        return new BitbucketWorkspaceLinksMembers(href, name);
    }
}
