package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketProjectLinksAvatarBuilder {

    private String href;
    private String name;

    private BitbucketProjectLinksAvatarBuilder() {}

    public static BitbucketProjectLinksAvatarBuilder builder() {
        return new BitbucketProjectLinksAvatarBuilder();
    }

    public static BitbucketProjectLinksAvatarBuilder builder(final BitbucketProjectLinksAvatar from) {
        return new BitbucketProjectLinksAvatarBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketProjectLinksAvatarBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketProjectLinksAvatarBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketProjectLinksAvatar build() {
        return new BitbucketProjectLinksAvatar(href, name);
    }
}
