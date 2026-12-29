package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketWorkspaceLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketWorkspaceLinksHtmlBuilder() {}

    public static BitbucketWorkspaceLinksHtmlBuilder builder() {
        return new BitbucketWorkspaceLinksHtmlBuilder();
    }

    public static BitbucketWorkspaceLinksHtmlBuilder builder(final BitbucketWorkspaceLinksHtml from) {
        return new BitbucketWorkspaceLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketWorkspaceLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketWorkspaceLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketWorkspaceLinksHtml build() {
        return new BitbucketWorkspaceLinksHtml(href, name);
    }
}
