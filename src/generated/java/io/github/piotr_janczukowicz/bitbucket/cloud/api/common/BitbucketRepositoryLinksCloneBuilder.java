package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketRepositoryLinksCloneBuilder {

    private String href;
    private String name;

    private BitbucketRepositoryLinksCloneBuilder() {}

    public static BitbucketRepositoryLinksCloneBuilder builder() {
        return new BitbucketRepositoryLinksCloneBuilder();
    }

    public static BitbucketRepositoryLinksCloneBuilder builder(final BitbucketRepositoryLinksClone from) {
        return new BitbucketRepositoryLinksCloneBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketRepositoryLinksCloneBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketRepositoryLinksCloneBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketRepositoryLinksClone build() {
        return new BitbucketRepositoryLinksClone(href, name);
    }
}
