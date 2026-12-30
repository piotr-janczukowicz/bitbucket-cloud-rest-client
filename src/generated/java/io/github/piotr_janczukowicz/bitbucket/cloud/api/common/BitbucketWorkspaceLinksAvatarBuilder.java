package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketWorkspaceLinksAvatarBuilder {

    private String href;
    private String name;

    private BitbucketWorkspaceLinksAvatarBuilder() {}

    public static BitbucketWorkspaceLinksAvatarBuilder builder() {
        return new BitbucketWorkspaceLinksAvatarBuilder();
    }

    public static BitbucketWorkspaceLinksAvatarBuilder builder(final BitbucketWorkspaceLinksAvatar from) {
        return new BitbucketWorkspaceLinksAvatarBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketWorkspaceLinksAvatarBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketWorkspaceLinksAvatarBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketWorkspaceLinksAvatar build() {
        return new BitbucketWorkspaceLinksAvatar(href, name);
    }
}
