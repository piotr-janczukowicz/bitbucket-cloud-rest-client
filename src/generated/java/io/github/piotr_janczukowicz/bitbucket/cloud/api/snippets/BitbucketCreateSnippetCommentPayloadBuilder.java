package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippet;
import java.util.Map;

@Generated
public final class BitbucketCreateSnippetCommentPayloadBuilder {

    private String type;
    private BitbucketSnippetCommentLinks links;
    private BitbucketSnippet snippet;
    private Map<String, Object> additionalProperties;

    private BitbucketCreateSnippetCommentPayloadBuilder() {}

    public static BitbucketCreateSnippetCommentPayloadBuilder builder() {
        return new BitbucketCreateSnippetCommentPayloadBuilder();
    }

    public static BitbucketCreateSnippetCommentPayloadBuilder builder(final BitbucketCreateSnippetCommentPayload from) {
        return new BitbucketCreateSnippetCommentPayloadBuilder()
                .type(from.type())
                .links(from.links())
                .snippet(from.snippet())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCreateSnippetCommentPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateSnippetCommentPayloadBuilder links(final BitbucketSnippetCommentLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCreateSnippetCommentPayloadBuilder snippet(final BitbucketSnippet snippet) {
        this.snippet = snippet;
        return this;
    }

    public BitbucketCreateSnippetCommentPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateSnippetCommentPayload build() {
        return new BitbucketCreateSnippetCommentPayload(type, links, snippet, additionalProperties);
    }
}
