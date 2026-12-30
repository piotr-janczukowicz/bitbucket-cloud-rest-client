package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketRepositoryLinksForksBuilder {

    private String href;
    private String name;

    private BitbucketRepositoryLinksForksBuilder() {}

    public static BitbucketRepositoryLinksForksBuilder builder() {
        return new BitbucketRepositoryLinksForksBuilder();
    }

    public static BitbucketRepositoryLinksForksBuilder builder(final BitbucketRepositoryLinksForks from) {
        return new BitbucketRepositoryLinksForksBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketRepositoryLinksForksBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketRepositoryLinksForksBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketRepositoryLinksForks build() {
        return new BitbucketRepositoryLinksForks(href, name);
    }
}
