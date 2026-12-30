package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketSnippetFileBuilder {

    private BitbucketSnippetFileLinks links;
    private Map<String, Object> additionalProperties;

    private BitbucketSnippetFileBuilder() {}

    public static BitbucketSnippetFileBuilder builder() {
        return new BitbucketSnippetFileBuilder();
    }

    public static BitbucketSnippetFileBuilder builder(final BitbucketSnippetFile from) {
        return new BitbucketSnippetFileBuilder()
                .links(from.links())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketSnippetFileBuilder links(final BitbucketSnippetFileLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketSnippetFileBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketSnippetFile build() {
        return new BitbucketSnippetFile(links, additionalProperties);
    }
}
