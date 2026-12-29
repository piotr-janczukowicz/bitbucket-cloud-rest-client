package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketRepositoryLinksWatchersBuilder {

    private String href;
    private String name;

    private BitbucketRepositoryLinksWatchersBuilder() {}

    public static BitbucketRepositoryLinksWatchersBuilder builder() {
        return new BitbucketRepositoryLinksWatchersBuilder();
    }

    public static BitbucketRepositoryLinksWatchersBuilder builder(final BitbucketRepositoryLinksWatchers from) {
        return new BitbucketRepositoryLinksWatchersBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketRepositoryLinksWatchersBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketRepositoryLinksWatchersBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketRepositoryLinksWatchers build() {
        return new BitbucketRepositoryLinksWatchers(href, name);
    }
}
