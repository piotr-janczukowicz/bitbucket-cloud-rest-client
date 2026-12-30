package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketSnippetCommentBuilder {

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

    private BitbucketSnippetCommentBuilder() {}

    public static BitbucketSnippetCommentBuilder builder() {
        return new BitbucketSnippetCommentBuilder();
    }

    public static BitbucketSnippetCommentBuilder builder(final BitbucketSnippetComment from) {
        return new BitbucketSnippetCommentBuilder()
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

    public BitbucketSnippetCommentBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketSnippetCommentBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketSnippetCommentBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketSnippetCommentBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketSnippetCommentBuilder content(final BitbucketSnippetCommentContent content) {
        this.content = content;
        return this;
    }

    public BitbucketSnippetCommentBuilder user(final BitbucketAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketSnippetCommentBuilder deleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public BitbucketSnippetCommentBuilder parent(final BitbucketComment parent) {
        this.parent = parent;
        return this;
    }

    public BitbucketSnippetCommentBuilder inline(final BitbucketSnippetCommentInline inline) {
        this.inline = inline;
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
        return new BitbucketSnippetComment(type, id, createdOn, updatedOn, content, user, deleted, parent, inline, links, snippet, additionalProperties);
    }
}
