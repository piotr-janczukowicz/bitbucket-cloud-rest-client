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
public final class BitbucketUpdateSnippetCommentPayloadBuilder {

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

    private BitbucketUpdateSnippetCommentPayloadBuilder() {}

    public static BitbucketUpdateSnippetCommentPayloadBuilder builder() {
        return new BitbucketUpdateSnippetCommentPayloadBuilder();
    }

    public static BitbucketUpdateSnippetCommentPayloadBuilder builder(final BitbucketUpdateSnippetCommentPayload from) {
        return new BitbucketUpdateSnippetCommentPayloadBuilder()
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

    public BitbucketUpdateSnippetCommentPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdateSnippetCommentPayloadBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketUpdateSnippetCommentPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketUpdateSnippetCommentPayloadBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketUpdateSnippetCommentPayloadBuilder content(final BitbucketSnippetCommentContent content) {
        this.content = content;
        return this;
    }

    public BitbucketUpdateSnippetCommentPayloadBuilder user(final BitbucketAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketUpdateSnippetCommentPayloadBuilder deleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public BitbucketUpdateSnippetCommentPayloadBuilder parent(final BitbucketComment parent) {
        this.parent = parent;
        return this;
    }

    public BitbucketUpdateSnippetCommentPayloadBuilder inline(final BitbucketSnippetCommentInline inline) {
        this.inline = inline;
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
        return new BitbucketUpdateSnippetCommentPayload(type, id, createdOn, updatedOn, content, user, deleted, parent, inline, links, snippet, additionalProperties);
    }
}
