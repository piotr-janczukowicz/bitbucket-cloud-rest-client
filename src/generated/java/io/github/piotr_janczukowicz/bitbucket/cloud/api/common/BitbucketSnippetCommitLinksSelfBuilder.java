package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSnippetCommitLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketSnippetCommitLinksSelfBuilder() {}

    public static BitbucketSnippetCommitLinksSelfBuilder builder() {
        return new BitbucketSnippetCommitLinksSelfBuilder();
    }

    public static BitbucketSnippetCommitLinksSelfBuilder builder(final BitbucketSnippetCommitLinksSelf from) {
        return new BitbucketSnippetCommitLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketSnippetCommitLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketSnippetCommitLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketSnippetCommitLinksSelf build() {
        return new BitbucketSnippetCommitLinksSelf(href, name);
    }
}
