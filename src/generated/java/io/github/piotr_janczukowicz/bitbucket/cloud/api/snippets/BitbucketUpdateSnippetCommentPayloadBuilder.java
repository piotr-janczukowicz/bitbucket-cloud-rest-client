package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippet;
import java.util.Map;

@Generated
public final class BitbucketUpdateSnippetCommentPayloadBuilder {

    private String type;
    private BitbucketSnippetCommentLinks links;
    private BitbucketSnippet snippet;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdateSnippetCommentPayloadBuilder() {}

    public static BitbucketUpdateSnippetCommentPayloadBuilder builder() {
        return new BitbucketUpdateSnippetCommentPayloadBuilder();
    }

    public static BitbucketUpdateSnippetCommentPayloadBuilder builder(final BitbucketUpdateSnippetCommentPayload from) {
        return new BitbucketUpdateSnippetCommentPayloadBuilder()
                .type(from.type())
                .links(from.links())
                .snippet(from.snippet())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdateSnippetCommentPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdateSnippetCommentPayloadBuilder links(final BitbucketSnippetCommentLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketUpdateSnippetCommentPayloadBuilder snippet(final BitbucketSnippet snippet) {
        this.snippet = snippet;
        return this;
    }

    public BitbucketUpdateSnippetCommentPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateSnippetCommentPayload build() {
        return new BitbucketUpdateSnippetCommentPayload(type, links, snippet, additionalProperties);
    }
}
