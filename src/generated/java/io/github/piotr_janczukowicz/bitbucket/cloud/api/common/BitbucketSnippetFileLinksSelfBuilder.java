package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSnippetFileLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketSnippetFileLinksSelfBuilder() {}

    public static BitbucketSnippetFileLinksSelfBuilder builder() {
        return new BitbucketSnippetFileLinksSelfBuilder();
    }

    public static BitbucketSnippetFileLinksSelfBuilder builder(final BitbucketSnippetFileLinksSelf from) {
        return new BitbucketSnippetFileLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketSnippetFileLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketSnippetFileLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketSnippetFileLinksSelf build() {
        return new BitbucketSnippetFileLinksSelf(href, name);
    }
}
