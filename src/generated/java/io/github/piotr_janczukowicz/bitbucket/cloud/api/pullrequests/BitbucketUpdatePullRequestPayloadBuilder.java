package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketParticipant;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestEndpoint;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestLinks;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestMergeCommit;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestRendered;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestState;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestSummary;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketUpdatePullRequestPayloadBuilder {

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

    private BitbucketUpdatePullRequestPayloadBuilder() {}

    public static BitbucketUpdatePullRequestPayloadBuilder builder() {
        return new BitbucketUpdatePullRequestPayloadBuilder();
    }

    public static BitbucketUpdatePullRequestPayloadBuilder builder(final BitbucketUpdatePullRequestPayload from) {
        return new BitbucketUpdatePullRequestPayloadBuilder()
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

    public BitbucketUpdatePullRequestPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder links(final BitbucketPullRequestLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder rendered(final BitbucketPullRequestRendered rendered) {
        this.rendered = rendered;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder summary(final BitbucketPullRequestSummary summary) {
        this.summary = summary;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder state(final BitbucketPullRequestState state) {
        this.state = state;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder author(final BitbucketAccount author) {
        this.author = author;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder source(final BitbucketPullRequestEndpoint source) {
        this.source = source;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder destination(final BitbucketPullRequestEndpoint destination) {
        this.destination = destination;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder mergeCommit(final BitbucketPullRequestMergeCommit mergeCommit) {
        this.mergeCommit = mergeCommit;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder commentCount(final Integer commentCount) {
        this.commentCount = commentCount;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder taskCount(final Integer taskCount) {
        this.taskCount = taskCount;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder closeSourceBranch(final Boolean closeSourceBranch) {
        this.closeSourceBranch = closeSourceBranch;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder closedBy(final BitbucketAccount closedBy) {
        this.closedBy = closedBy;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder closedOn(final Instant closedOn) {
        this.closedOn = closedOn;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder reviewers(final List<BitbucketAccount> reviewers) {
        this.reviewers = reviewers;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder participants(final List<BitbucketParticipant> participants) {
        this.participants = participants;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder queued(final Boolean queued) {
        this.queued = queued;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public BitbucketUpdatePullRequestPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdatePullRequestPayload build() {
        return new BitbucketUpdatePullRequestPayload(type, links, id, title, rendered, summary, state, author, source, destination, mergeCommit, commentCount, taskCount, closeSourceBranch, closedBy, reason, createdOn, updatedOn, closedOn, reviewers, participants, draft, queued, description, additionalProperties);
    }
}
