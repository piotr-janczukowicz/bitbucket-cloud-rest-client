package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketWorkspaceBaseLinksAvatarBuilder {

    private String href;
    private String name;

    private BitbucketWorkspaceBaseLinksAvatarBuilder() {}

    public static BitbucketWorkspaceBaseLinksAvatarBuilder builder() {
        return new BitbucketWorkspaceBaseLinksAvatarBuilder();
    }

    public static BitbucketWorkspaceBaseLinksAvatarBuilder builder(final BitbucketWorkspaceBaseLinksAvatar from) {
        return new BitbucketWorkspaceBaseLinksAvatarBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketWorkspaceBaseLinksAvatarBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketWorkspaceBaseLinksAvatarBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketWorkspaceBaseLinksAvatar build() {
        return new BitbucketWorkspaceBaseLinksAvatar(href, name);
    }
}
