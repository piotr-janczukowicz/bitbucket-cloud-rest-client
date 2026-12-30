package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketWorkspaceLinksProjectsBuilder {

    private String href;
    private String name;

    private BitbucketWorkspaceLinksProjectsBuilder() {}

    public static BitbucketWorkspaceLinksProjectsBuilder builder() {
        return new BitbucketWorkspaceLinksProjectsBuilder();
    }

    public static BitbucketWorkspaceLinksProjectsBuilder builder(final BitbucketWorkspaceLinksProjects from) {
        return new BitbucketWorkspaceLinksProjectsBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketWorkspaceLinksProjectsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketWorkspaceLinksProjectsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketWorkspaceLinksProjects build() {
        return new BitbucketWorkspaceLinksProjects(href, name);
    }
}
