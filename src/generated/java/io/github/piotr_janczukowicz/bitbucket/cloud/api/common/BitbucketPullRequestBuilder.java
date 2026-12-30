package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketPullRequestBuilder {

    private String type;
    private BitbucketPullRequestLinks links;
    private Long id;
    private String title;
    private BitbucketPullRequestRendered rendered;
    private BitbucketPullRequestSummary summary;
    private BitbucketPullRequestState state;
    private BitbucketAccount author;
    private BitbucketPullRequestEndpoint source;
    private BitbucketPullRequestEndpoint destination;
    private BitbucketPullRequestMergeCommit mergeCommit;
    private Integer commentCount;
    private Integer taskCount;
    private Boolean closeSourceBranch;
    private BitbucketAccount closedBy;
    private String reason;
    private Instant createdOn;
    private Instant updatedOn;
    private Instant closedOn;
    private List<BitbucketAccount> reviewers;
    private List<BitbucketParticipant> participants;
    private Boolean draft;
    private Boolean queued;
    private String description;
    private Map<String, Object> additionalProperties;

    private BitbucketPullRequestBuilder() {}

    public static BitbucketPullRequestBuilder builder() {
        return new BitbucketPullRequestBuilder();
    }

    public static BitbucketPullRequestBuilder builder(final BitbucketPullRequest from) {
        return new BitbucketPullRequestBuilder()
                .type(from.type())
                .links(from.links())
                .id(from.id())
                .title(from.title())
                .rendered(from.rendered())
                .summary(from.summary())
                .state(from.state())
                .author(from.author())
                .source(from.source())
                .destination(from.destination())
                .mergeCommit(from.mergeCommit())
                .commentCount(from.commentCount())
                .taskCount(from.taskCount())
                .closeSourceBranch(from.closeSourceBranch())
                .closedBy(from.closedBy())
                .reason(from.reason())
                .createdOn(from.createdOn())
                .updatedOn(from.updatedOn())
                .closedOn(from.closedOn())
                .reviewers(from.reviewers())
                .participants(from.participants())
                .draft(from.draft())
                .queued(from.queued())
                .description(from.description())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPullRequestBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPullRequestBuilder links(final BitbucketPullRequestLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketPullRequestBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketPullRequestBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public BitbucketPullRequestBuilder rendered(final BitbucketPullRequestRendered rendered) {
        this.rendered = rendered;
        return this;
    }

    public BitbucketPullRequestBuilder summary(final BitbucketPullRequestSummary summary) {
        this.summary = summary;
        return this;
    }

    public BitbucketPullRequestBuilder state(final BitbucketPullRequestState state) {
        this.state = state;
        return this;
    }

    public BitbucketPullRequestBuilder author(final BitbucketAccount author) {
        this.author = author;
        return this;
    }

    public BitbucketPullRequestBuilder source(final BitbucketPullRequestEndpoint source) {
        this.source = source;
        return this;
    }

    public BitbucketPullRequestBuilder destination(final BitbucketPullRequestEndpoint destination) {
        this.destination = destination;
        return this;
    }

    public BitbucketPullRequestBuilder mergeCommit(final BitbucketPullRequestMergeCommit mergeCommit) {
        this.mergeCommit = mergeCommit;
        return this;
    }

    public BitbucketPullRequestBuilder commentCount(final Integer commentCount) {
        this.commentCount = commentCount;
        return this;
    }

    public BitbucketPullRequestBuilder taskCount(final Integer taskCount) {
        this.taskCount = taskCount;
        return this;
    }

    public BitbucketPullRequestBuilder closeSourceBranch(final Boolean closeSourceBranch) {
        this.closeSourceBranch = closeSourceBranch;
        return this;
    }

    public BitbucketPullRequestBuilder closedBy(final BitbucketAccount closedBy) {
        this.closedBy = closedBy;
        return this;
    }

    public BitbucketPullRequestBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public BitbucketPullRequestBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketPullRequestBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketPullRequestBuilder closedOn(final Instant closedOn) {
        this.closedOn = closedOn;
        return this;
    }

    public BitbucketPullRequestBuilder reviewers(final List<BitbucketAccount> reviewers) {
        this.reviewers = reviewers;
        return this;
    }

    public BitbucketPullRequestBuilder participants(final List<BitbucketParticipant> participants) {
        this.participants = participants;
        return this;
    }

    public BitbucketPullRequestBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public BitbucketPullRequestBuilder queued(final Boolean queued) {
        this.queued = queued;
        return this;
    }

    public BitbucketPullRequestBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public BitbucketPullRequestBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPullRequest build() {
        return new BitbucketPullRequest(type, links, id, title, rendered, summary, state, author, source, destination, mergeCommit, commentCount, taskCount, closeSourceBranch, closedBy, reason, createdOn, updatedOn, closedOn, reviewers, participants, draft, queued, description, additionalProperties);
    }
}
