package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketRepositoryLinksAvatarBuilder {

    private String href;
    private String name;

    private BitbucketRepositoryLinksAvatarBuilder() {}

    public static BitbucketRepositoryLinksAvatarBuilder builder() {
        return new BitbucketRepositoryLinksAvatarBuilder();
    }

    public static BitbucketRepositoryLinksAvatarBuilder builder(final BitbucketRepositoryLinksAvatar from) {
        return new BitbucketRepositoryLinksAvatarBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketRepositoryLinksAvatarBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketRepositoryLinksAvatarBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketRepositoryLinksAvatar build() {
        return new BitbucketRepositoryLinksAvatar(href, name);
    }
}
