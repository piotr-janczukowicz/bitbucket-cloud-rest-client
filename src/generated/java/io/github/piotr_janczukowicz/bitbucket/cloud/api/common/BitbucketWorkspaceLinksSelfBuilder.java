package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketWorkspaceLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketWorkspaceLinksSelfBuilder() {}

    public static BitbucketWorkspaceLinksSelfBuilder builder() {
        return new BitbucketWorkspaceLinksSelfBuilder();
    }

    public static BitbucketWorkspaceLinksSelfBuilder builder(final BitbucketWorkspaceLinksSelf from) {
        return new BitbucketWorkspaceLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketWorkspaceLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketWorkspaceLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketWorkspaceLinksSelf build() {
        return new BitbucketWorkspaceLinksSelf(href, name);
    }
}
