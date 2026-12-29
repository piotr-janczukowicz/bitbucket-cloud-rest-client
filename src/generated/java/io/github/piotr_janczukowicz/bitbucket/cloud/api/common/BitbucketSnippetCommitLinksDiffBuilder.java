package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSnippetCommitLinksDiffBuilder {

    private String href;
    private String name;

    private BitbucketSnippetCommitLinksDiffBuilder() {}

    public static BitbucketSnippetCommitLinksDiffBuilder builder() {
        return new BitbucketSnippetCommitLinksDiffBuilder();
    }

    public static BitbucketSnippetCommitLinksDiffBuilder builder(final BitbucketSnippetCommitLinksDiff from) {
        return new BitbucketSnippetCommitLinksDiffBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketSnippetCommitLinksDiffBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketSnippetCommitLinksDiffBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketSnippetCommitLinksDiff build() {
        return new BitbucketSnippetCommitLinksDiff(href, name);
    }
}
