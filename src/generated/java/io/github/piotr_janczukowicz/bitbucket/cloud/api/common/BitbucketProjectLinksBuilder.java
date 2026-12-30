package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketProjectLinksBuilder {

    private BitbucketProjectLinksHtml html;
    private BitbucketProjectLinksAvatar avatar;

    private BitbucketProjectLinksBuilder() {}

    public static BitbucketProjectLinksBuilder builder() {
        return new BitbucketProjectLinksBuilder();
    }

    public static BitbucketProjectLinksBuilder builder(final BitbucketProjectLinks from) {
        return new BitbucketProjectLinksBuilder()
                .html(from.html())
                .avatar(from.avatar());
    }

    public BitbucketProjectLinksBuilder html(final BitbucketProjectLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketProjectLinksBuilder avatar(final BitbucketProjectLinksAvatar avatar) {
        this.avatar = avatar;
        return this;
    }

    public BitbucketProjectLinks build() {
        return new BitbucketProjectLinks(html, avatar);
    }
}
