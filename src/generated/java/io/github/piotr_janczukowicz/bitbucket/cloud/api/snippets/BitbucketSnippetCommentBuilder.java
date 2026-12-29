package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippet;
import java.util.Map;

@Generated
public final class BitbucketSnippetCommentBuilder {

    private String type;
    private BitbucketSnippetCommentLinks links;
    private BitbucketSnippet snippet;
    private Map<String, Object> additionalProperties;

    private BitbucketSnippetCommentBuilder() {}

    public static BitbucketSnippetCommentBuilder builder() {
        return new BitbucketSnippetCommentBuilder();
    }

    public static BitbucketSnippetCommentBuilder builder(final BitbucketSnippetComment from) {
        return new BitbucketSnippetCommentBuilder()
                .type(from.type())
                .links(from.links())
                .snippet(from.snippet())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketSnippetCommentBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketSnippetCommentBuilder links(final BitbucketSnippetCommentLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketSnippetCommentBuilder snippet(final BitbucketSnippet snippet) {
        this.snippet = snippet;
        return this;
    }

    public BitbucketSnippetCommentBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketSnippetComment build() {
        return new BitbucketSnippetComment(type, links, snippet, additionalProperties);
    }
}
