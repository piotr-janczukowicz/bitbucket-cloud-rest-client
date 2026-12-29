package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketWorkspaceMembershipLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketWorkspaceMembershipLinksSelfBuilder() {}

    public static BitbucketWorkspaceMembershipLinksSelfBuilder builder() {
        return new BitbucketWorkspaceMembershipLinksSelfBuilder();
    }

    public static BitbucketWorkspaceMembershipLinksSelfBuilder builder(final BitbucketWorkspaceMembershipLinksSelf from) {
        return new BitbucketWorkspaceMembershipLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketWorkspaceMembershipLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketWorkspaceMembershipLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketWorkspaceMembershipLinksSelf build() {
        return new BitbucketWorkspaceMembershipLinksSelf(href, name);
    }
}
