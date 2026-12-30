package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCommitCommentBuilder {

    private String type;
    private Long id;
    private Instant createdOn;
    private Instant updatedOn;
    private BitbucketCommitCommentContent content;
    private BitbucketAccount user;
    private Boolean deleted;
    private BitbucketComment parent;
    private BitbucketCommitCommentInline inline;
    private BitbucketCommitCommentLinks links;
    private BitbucketCommit commit;
    private Map<String, Object> additionalProperties;

    private BitbucketCommitCommentBuilder() {}

    public static BitbucketCommitCommentBuilder builder() {
        return new BitbucketCommitCommentBuilder();
    }

    public static BitbucketCommitCommentBuilder builder(final BitbucketCommitComment from) {
        return new BitbucketCommitCommentBuilder()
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
                .commit(from.commit())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCommitCommentBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCommitCommentBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketCommitCommentBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCommitCommentBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCommitCommentBuilder content(final BitbucketCommitCommentContent content) {
        this.content = content;
        return this;
    }

    public BitbucketCommitCommentBuilder user(final BitbucketAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketCommitCommentBuilder deleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public BitbucketCommitCommentBuilder parent(final BitbucketComment parent) {
        this.parent = parent;
        return this;
    }

    public BitbucketCommitCommentBuilder inline(final BitbucketCommitCommentInline inline) {
        this.inline = inline;
        return this;
    }

    public BitbucketCommitCommentBuilder links(final BitbucketCommitCommentLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCommitCommentBuilder commit(final BitbucketCommit commit) {
        this.commit = commit;
        return this;
    }

    public BitbucketCommitCommentBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCommitComment build() {
        return new BitbucketCommitComment(type, id, createdOn, updatedOn, content, user, deleted, parent, inline, links, commit, additionalProperties);
    }
}
