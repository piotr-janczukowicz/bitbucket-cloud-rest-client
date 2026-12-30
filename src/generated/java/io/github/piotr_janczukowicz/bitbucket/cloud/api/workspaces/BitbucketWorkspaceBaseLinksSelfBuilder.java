package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketWorkspaceBaseLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketWorkspaceBaseLinksSelfBuilder() {}

    public static BitbucketWorkspaceBaseLinksSelfBuilder builder() {
        return new BitbucketWorkspaceBaseLinksSelfBuilder();
    }

    public static BitbucketWorkspaceBaseLinksSelfBuilder builder(final BitbucketWorkspaceBaseLinksSelf from) {
        return new BitbucketWorkspaceBaseLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketWorkspaceBaseLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketWorkspaceBaseLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketWorkspaceBaseLinksSelf build() {
        return new BitbucketWorkspaceBaseLinksSelf(href, name);
    }
}
