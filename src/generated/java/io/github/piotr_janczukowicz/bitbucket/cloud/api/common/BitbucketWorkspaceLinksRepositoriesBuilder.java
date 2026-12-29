package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketWorkspaceLinksRepositoriesBuilder {

    private String href;
    private String name;

    private BitbucketWorkspaceLinksRepositoriesBuilder() {}

    public static BitbucketWorkspaceLinksRepositoriesBuilder builder() {
        return new BitbucketWorkspaceLinksRepositoriesBuilder();
    }

    public static BitbucketWorkspaceLinksRepositoriesBuilder builder(final BitbucketWorkspaceLinksRepositories from) {
        return new BitbucketWorkspaceLinksRepositoriesBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketWorkspaceLinksRepositoriesBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketWorkspaceLinksRepositoriesBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketWorkspaceLinksRepositories build() {
        return new BitbucketWorkspaceLinksRepositories(href, name);
    }
}
