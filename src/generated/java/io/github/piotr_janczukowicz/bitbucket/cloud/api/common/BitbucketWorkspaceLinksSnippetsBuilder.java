package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketWorkspaceLinksSnippetsBuilder {

    private String href;
    private String name;

    private BitbucketWorkspaceLinksSnippetsBuilder() {}

    public static BitbucketWorkspaceLinksSnippetsBuilder builder() {
        return new BitbucketWorkspaceLinksSnippetsBuilder();
    }

    public static BitbucketWorkspaceLinksSnippetsBuilder builder(final BitbucketWorkspaceLinksSnippets from) {
        return new BitbucketWorkspaceLinksSnippetsBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketWorkspaceLinksSnippetsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketWorkspaceLinksSnippetsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketWorkspaceLinksSnippets build() {
        return new BitbucketWorkspaceLinksSnippets(href, name);
    }
}
