package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketComment;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippet;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetCommentContent;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetCommentInline;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetCommentLinks;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCreateSnippetCommentPayloadBuilder {

    private String type;
    private Long id;
    private Instant createdOn;
    private Instant updatedOn;
    private BitbucketSnippetCommentContent content;
    private BitbucketAccount user;
    private Boolean deleted;
    private BitbucketComment parent;
    private BitbucketSnippetCommentInline inline;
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
                .id(from.id())
                .createdOn(from.createdOn())
                .updatedOn(from.updatedOn())
                .content(from.content())
                .user(from.user())
                .deleted(from.deleted())
                .parent(from.parent())
                .inline(from.inline())
                .links(from.links())
                .snippet(from.snippet())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCreateSnippetCommentPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateSnippetCommentPayloadBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketCreateSnippetCommentPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCreateSnippetCommentPayloadBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCreateSnippetCommentPayloadBuilder content(final BitbucketSnippetCommentContent content) {
        this.content = content;
        return this;
    }

    public BitbucketCreateSnippetCommentPayloadBuilder user(final BitbucketAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketCreateSnippetCommentPayloadBuilder deleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public BitbucketCreateSnippetCommentPayloadBuilder parent(final BitbucketComment parent) {
        this.parent = parent;
        return this;
    }

    public BitbucketCreateSnippetCommentPayloadBuilder inline(final BitbucketSnippetCommentInline inline) {
        this.inline = inline;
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
        return new BitbucketCreateSnippetCommentPayload(type, id, createdOn, updatedOn, content, user, deleted, parent, inline, links, snippet, additionalProperties);
    }
}
