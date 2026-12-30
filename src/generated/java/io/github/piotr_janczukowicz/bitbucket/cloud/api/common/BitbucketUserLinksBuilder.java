package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketUserLinksBuilder {

    private BitbucketLink avatar;
    private BitbucketLink self;
    private BitbucketLink html;
    private BitbucketLink repositories;
    private Map<String, Object> additionalProperties;

    private BitbucketUserLinksBuilder() {}

    public static BitbucketUserLinksBuilder builder() {
        return new BitbucketUserLinksBuilder();
    }

    public static BitbucketUserLinksBuilder builder(final BitbucketUserLinks from) {
        return new BitbucketUserLinksBuilder()
                .avatar(from.avatar())
                .self(from.self())
                .html(from.html())
                .repositories(from.repositories())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUserLinksBuilder avatar(final BitbucketLink avatar) {
        this.avatar = avatar;
        return this;
    }

    public BitbucketUserLinksBuilder self(final BitbucketLink self) {
        this.self = self;
        return this;
    }

    public BitbucketUserLinksBuilder html(final BitbucketLink html) {
        this.html = html;
        return this;
    }

    public BitbucketUserLinksBuilder repositories(final BitbucketLink repositories) {
        this.repositories = repositories;
        return this;
    }

    public BitbucketUserLinksBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUserLinks build() {
        return new BitbucketUserLinks(avatar, self, html, repositories, additionalProperties);
    }
}
