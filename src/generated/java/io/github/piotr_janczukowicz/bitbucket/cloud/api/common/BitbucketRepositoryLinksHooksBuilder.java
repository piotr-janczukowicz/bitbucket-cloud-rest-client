package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketRepositoryLinksHooksBuilder {

    private String href;
    private String name;

    private BitbucketRepositoryLinksHooksBuilder() {}

    public static BitbucketRepositoryLinksHooksBuilder builder() {
        return new BitbucketRepositoryLinksHooksBuilder();
    }

    public static BitbucketRepositoryLinksHooksBuilder builder(final BitbucketRepositoryLinksHooks from) {
        return new BitbucketRepositoryLinksHooksBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketRepositoryLinksHooksBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketRepositoryLinksHooksBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketRepositoryLinksHooks build() {
        return new BitbucketRepositoryLinksHooks(href, name);
    }
}
