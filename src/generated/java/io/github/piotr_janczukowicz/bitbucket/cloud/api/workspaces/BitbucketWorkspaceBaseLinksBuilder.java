package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketWorkspaceBaseLinksBuilder {

    private BitbucketWorkspaceBaseLinksAvatar avatar;
    private BitbucketWorkspaceBaseLinksSelf self;

    private BitbucketWorkspaceBaseLinksBuilder() {}

    public static BitbucketWorkspaceBaseLinksBuilder builder() {
        return new BitbucketWorkspaceBaseLinksBuilder();
    }

    public static BitbucketWorkspaceBaseLinksBuilder builder(final BitbucketWorkspaceBaseLinks from) {
        return new BitbucketWorkspaceBaseLinksBuilder()
                .avatar(from.avatar())
                .self(from.self());
    }

    public BitbucketWorkspaceBaseLinksBuilder avatar(final BitbucketWorkspaceBaseLinksAvatar avatar) {
        this.avatar = avatar;
        return this;
    }

    public BitbucketWorkspaceBaseLinksBuilder self(final BitbucketWorkspaceBaseLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketWorkspaceBaseLinks build() {
        return new BitbucketWorkspaceBaseLinks(avatar, self);
    }
}
