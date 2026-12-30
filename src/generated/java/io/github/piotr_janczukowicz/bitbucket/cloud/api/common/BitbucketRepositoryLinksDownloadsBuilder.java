package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketRepositoryLinksDownloadsBuilder {

    private String href;
    private String name;

    private BitbucketRepositoryLinksDownloadsBuilder() {}

    public static BitbucketRepositoryLinksDownloadsBuilder builder() {
        return new BitbucketRepositoryLinksDownloadsBuilder();
    }

    public static BitbucketRepositoryLinksDownloadsBuilder builder(final BitbucketRepositoryLinksDownloads from) {
        return new BitbucketRepositoryLinksDownloadsBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketRepositoryLinksDownloadsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketRepositoryLinksDownloadsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketRepositoryLinksDownloads build() {
        return new BitbucketRepositoryLinksDownloads(href, name);
    }
}
