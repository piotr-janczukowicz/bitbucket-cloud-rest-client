package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketComment;
import java.time.Instant;

@Generated
public final class BitbucketPullRequestCommentTaskBuilder {

    private Long id;
    private Instant createdOn;
    private Instant updatedOn;
    private BitbucketPullRequestCommentTaskState state;
    private BitbucketPullRequestCommentTaskContent content;
    private BitbucketAccount creator;
    private Boolean pending;
    private Instant resolvedOn;
    private BitbucketAccount resolvedBy;
    private BitbucketPullRequestCommentTaskLinks links;
    private BitbucketComment comment;

    private BitbucketPullRequestCommentTaskBuilder() {}

    public static BitbucketPullRequestCommentTaskBuilder builder() {
        return new BitbucketPullRequestCommentTaskBuilder();
    }

    public static BitbucketPullRequestCommentTaskBuilder builder(final BitbucketPullRequestCommentTask from) {
        return new BitbucketPullRequestCommentTaskBuilder()
                .id(from.id())
                .createdOn(from.createdOn())
                .updatedOn(from.updatedOn())
                .state(from.state())
                .content(from.content())
                .creator(from.creator())
                .pending(from.pending())
                .resolvedOn(from.resolvedOn())
                .resolvedBy(from.resolvedBy())
                .links(from.links())
                .comment(from.comment());
    }

    public BitbucketPullRequestCommentTaskBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketPullRequestCommentTaskBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketPullRequestCommentTaskBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketPullRequestCommentTaskBuilder state(final BitbucketPullRequestCommentTaskState state) {
        this.state = state;
        return this;
    }

    public BitbucketPullRequestCommentTaskBuilder content(final BitbucketPullRequestCommentTaskContent content) {
        this.content = content;
        return this;
    }

    public BitbucketPullRequestCommentTaskBuilder creator(final BitbucketAccount creator) {
        this.creator = creator;
        return this;
    }

    public BitbucketPullRequestCommentTaskBuilder pending(final Boolean pending) {
        this.pending = pending;
        return this;
    }

    public BitbucketPullRequestCommentTaskBuilder resolvedOn(final Instant resolvedOn) {
        this.resolvedOn = resolvedOn;
        return this;
    }

    public BitbucketPullRequestCommentTaskBuilder resolvedBy(final BitbucketAccount resolvedBy) {
        this.resolvedBy = resolvedBy;
        return this;
    }

    public BitbucketPullRequestCommentTaskBuilder links(final BitbucketPullRequestCommentTaskLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketPullRequestCommentTaskBuilder comment(final BitbucketComment comment) {
        this.comment = comment;
        return this;
    }

    public BitbucketPullRequestCommentTask build() {
        return new BitbucketPullRequestCommentTask(id, createdOn, updatedOn, state, content, creator, pending, resolvedOn, resolvedBy, links, comment);
    }
}
