package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketPullRequestCommentBuilder {

    private String type;
    private Long id;
    private Instant createdOn;
    private Instant updatedOn;
    private BitbucketPullRequestCommentContent content;
    private BitbucketAccount user;
    private Boolean deleted;
    private BitbucketComment parent;
    private BitbucketPullRequestCommentInline inline;
    private BitbucketPullRequestCommentLinks links;
    private BitbucketPullRequest pullrequest;
    private BitbucketCommentResolution resolution;
    private Boolean pending;
    private Map<String, Object> additionalProperties;

    private BitbucketPullRequestCommentBuilder() {}

    public static BitbucketPullRequestCommentBuilder builder() {
        return new BitbucketPullRequestCommentBuilder();
    }

    public static BitbucketPullRequestCommentBuilder builder(final BitbucketPullRequestComment from) {
        return new BitbucketPullRequestCommentBuilder()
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
                .pullrequest(from.pullrequest())
                .resolution(from.resolution())
                .pending(from.pending())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPullRequestCommentBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPullRequestCommentBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketPullRequestCommentBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketPullRequestCommentBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketPullRequestCommentBuilder content(final BitbucketPullRequestCommentContent content) {
        this.content = content;
        return this;
    }

    public BitbucketPullRequestCommentBuilder user(final BitbucketAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketPullRequestCommentBuilder deleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public BitbucketPullRequestCommentBuilder parent(final BitbucketComment parent) {
        this.parent = parent;
        return this;
    }

    public BitbucketPullRequestCommentBuilder inline(final BitbucketPullRequestCommentInline inline) {
        this.inline = inline;
        return this;
    }

    public BitbucketPullRequestCommentBuilder links(final BitbucketPullRequestCommentLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketPullRequestCommentBuilder pullrequest(final BitbucketPullRequest pullrequest) {
        this.pullrequest = pullrequest;
        return this;
    }

    public BitbucketPullRequestCommentBuilder resolution(final BitbucketCommentResolution resolution) {
        this.resolution = resolution;
        return this;
    }

    public BitbucketPullRequestCommentBuilder pending(final Boolean pending) {
        this.pending = pending;
        return this;
    }

    public BitbucketPullRequestCommentBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPullRequestComment build() {
        return new BitbucketPullRequestComment(type, id, createdOn, updatedOn, content, user, deleted, parent, inline, links, pullrequest, resolution, pending, additionalProperties);
    }
}
