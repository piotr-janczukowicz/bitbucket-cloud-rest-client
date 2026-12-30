package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class CommonCatalogFixtures {

    private CommonCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketAccount account() {
        return BitbucketAccountBuilder.builder()
                .type("type")
                .links(teamLinks())
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .displayName("display_name")
                .uuid("uuid")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketAuthor author() {
        return BitbucketAuthorBuilder.builder()
                .type("type")
                .raw("raw")
                .user(account())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketBranch branch() {
        return BitbucketBranchBuilder.builder()
                .type("branch")
                .links(branchLinks())
                .name("name")
                .mergeStrategies(List.of(BitbucketBranchMergeStrategy.MERGE_COMMIT))
                .defaultMergeStrategy("default_merge_strategy")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketBranchLinks branchLinks() {
        return BitbucketBranchLinksBuilder.builder()
                .self(branchLinksSelf())
                .commits(branchLinksCommits())
                .html(branchLinksHtml())
                .build();
    }

    public static BitbucketBranchLinksCommits branchLinksCommits() {
        return BitbucketBranchLinksCommitsBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketBranchLinksHtml branchLinksHtml() {
        return BitbucketBranchLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketBranchLinksSelf branchLinksSelf() {
        return BitbucketBranchLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCommentResolution commentResolution() {
        return BitbucketCommentResolutionBuilder.builder()
                .type("type")
                .user(account())
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCommit commit() {
        return BitbucketCommitBuilder.builder()
                .type("commit")
                .hash("0123456789abcdef0123456789abcdef01234567")
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .author(author())
                .committer(committer())
                .message("message")
                .summary(commitSummary())
                .parents(List.of())
                .participants(List.of(participant()))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCommitComment commitComment() {
        return BitbucketCommitCommentBuilder.builder()
                .type("commit_comment")
                .id(3_000_000_000L)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .content(commitCommentContent())
                .user(account())
                .deleted(true)
                .parent(snippetComment())
                .inline(commitCommentInline())
                .links(commitCommentLinks())
                .commit(commit())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCommitCommentContent commitCommentContent() {
        return BitbucketCommitCommentContentBuilder.builder()
                .raw("raw")
                .markup(BitbucketCommitCommentContentMarkup.MARKDOWN)
                .html("html")
                .build();
    }

    public static BitbucketCommitCommentInline commitCommentInline() {
        return BitbucketCommitCommentInlineBuilder.builder()
                .from(1)
                .to(1)
                .startFrom(1)
                .startTo(1)
                .path("path")
                .build();
    }

    public static BitbucketCommitCommentLinks commitCommentLinks() {
        return BitbucketCommitCommentLinksBuilder.builder()
                .self(commitCommentLinksSelf())
                .html(commitCommentLinksHtml())
                .code(commitCommentLinksCode())
                .build();
    }

    public static BitbucketCommitCommentLinksCode commitCommentLinksCode() {
        return BitbucketCommitCommentLinksCodeBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCommitCommentLinksHtml commitCommentLinksHtml() {
        return BitbucketCommitCommentLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCommitCommentLinksSelf commitCommentLinksSelf() {
        return BitbucketCommitCommentLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCommitFile commitFile() {
        return BitbucketCommitFileBuilder.builder()
                .type("type")
                .path("path")
                .commit(commit())
                .attributes(List.of(BitbucketCommitFileAttribute.LINK))
                .escapedPath("escaped_path")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCommitStatus commitStatus() {
        return BitbucketCommitStatusBuilder.builder()
                .type("type")
                .links(commitStatusLinks())
                .key("key")
                .refname("refname")
                .url("url")
                .state(BitbucketCommitStatusState.FAILED)
                .name("name")
                .description("description")
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCommitStatusLinks commitStatusLinks() {
        return BitbucketCommitStatusLinksBuilder.builder()
                .self(commitStatusLinksSelf())
                .commit(commitStatusLinksCommit())
                .build();
    }

    public static BitbucketCommitStatusLinksCommit commitStatusLinksCommit() {
        return BitbucketCommitStatusLinksCommitBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCommitStatusLinksSelf commitStatusLinksSelf() {
        return BitbucketCommitStatusLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCommitSummary commitSummary() {
        return BitbucketCommitSummaryBuilder.builder()
                .raw("raw")
                .markup(BitbucketCommitSummaryMarkup.MARKDOWN)
                .html("html")
                .build();
    }

    public static BitbucketCommitter committer() {
        return BitbucketCommitterBuilder.builder()
                .type("type")
                .raw("raw")
                .user(account())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketDefaultReviewerAndType defaultReviewerAndType() {
        return BitbucketDefaultReviewerAndTypeBuilder.builder()
                .type("type")
                .reviewerType("reviewer_type")
                .user(user())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketDiffStat diffStat() {
        return BitbucketDiffStatBuilder.builder()
                .type("type")
                .status(BitbucketDiffStatStatus.ADDED)
                .linesAdded(1)
                .linesRemoved(1)
                .old(commitFile())
                .newValue(commitFile())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketFileConflict fileConflict() {
        return BitbucketFileConflictBuilder.builder()
                .type("type")
                .path("path")
                .scenario(BitbucketFileConflictScenario.DELETE_MODIFY)
                .message("message")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketGroup group() {
        return BitbucketGroupBuilder.builder()
                .type("type")
                .links(groupLinks())
                .owner(account())
                .workspace(workspace())
                .name("name")
                .slug("slug")
                .fullSlug("full_slug")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketGroupLinks groupLinks() {
        return BitbucketGroupLinksBuilder.builder()
                .self(groupLinksSelf())
                .html(groupLinksHtml())
                .build();
    }

    public static BitbucketGroupLinksHtml groupLinksHtml() {
        return BitbucketGroupLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketGroupLinksSelf groupLinksSelf() {
        return BitbucketGroupLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketLink link() {
        return BitbucketLinkBuilder.builder().href("href").name("name").build();
    }

    public static BitbucketMergeQueue mergeQueue() {
        return BitbucketMergeQueueBuilder.builder()
                .type("type")
                .uuid("uuid")
                .name("name")
                .state("state")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketMergeQueuePullRequest mergeQueuePullRequest() {
        return BitbucketMergeQueuePullRequestBuilder.builder()
                .type(BitbucketMergeQueuePullRequestType.QUEUED_PULLREQUEST)
                .status(BitbucketMergeQueuePullRequestStatus.QUEUED)
                .rank(1)
                .queuedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .lastActivityOn(Instant.parse("2026-01-01T00:00:00Z"))
                .mergeQueue(mergeQueueReference())
                .pipeline(pipeline())
                .pullrequest(pullRequest())
                .build();
    }

    public static BitbucketMergeQueueReference mergeQueueReference() {
        return BitbucketMergeQueueReferenceBuilder.builder()
                .type(BitbucketMergeQueueReferenceType.MERGE_QUEUE)
                .uuid("uuid")
                .build();
    }

    public static BitbucketPaginatedAccounts paginatedAccounts() {
        return BitbucketPaginatedAccountsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(account()))
                .build();
    }

    public static BitbucketPaginatedChangeset paginatedChangeset() {
        return BitbucketPaginatedChangesetBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(commit()))
                .build();
    }

    public static BitbucketPaginatedCommitStatuses paginatedCommitStatuses() {
        return BitbucketPaginatedCommitStatusesBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(commitStatus()))
                .build();
    }

    public static BitbucketPaginatedDefaultReviewerAndType paginatedDefaultReviewerAndType() {
        return BitbucketPaginatedDefaultReviewerAndTypeBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(defaultReviewerAndType()))
                .build();
    }

    public static BitbucketPaginatedDiffStats paginatedDiffStats() {
        return BitbucketPaginatedDiffStatsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(diffStat()))
                .build();
    }

    public static BitbucketPaginatedFileConflicts paginatedFileConflicts() {
        return BitbucketPaginatedFileConflictsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(fileConflict()))
                .build();
    }

    public static BitbucketPaginatedPullRequests paginatedPullRequests() {
        return BitbucketPaginatedPullRequestsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(pullRequest()))
                .build();
    }

    public static BitbucketPaginatedRepositoryPermissions paginatedRepositoryPermissions() {
        return BitbucketPaginatedRepositoryPermissionsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(repositoryPermission()))
                .build();
    }

    public static BitbucketPaginatedWebhookSubscriptions paginatedWebhookSubscriptions() {
        return BitbucketPaginatedWebhookSubscriptionsBuilder.builder()
                .values(List.of(webhookSubscription()))
                .pagelen(1)
                .next("next")
                .build();
    }

    public static BitbucketParticipant participant() {
        return BitbucketParticipantBuilder.builder()
                .type("type")
                .user(account())
                .role(BitbucketParticipantRole.PARTICIPANT)
                .approved(true)
                .state(BitbucketParticipantState.APPROVED)
                .participatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipeline pipeline() {
        return BitbucketPipelineBuilder.builder()
                .type("type")
                .uuid("uuid")
                .buildNumber(1)
                .creator(account())
                .repository(repository())
                .target(pipelineRefTarget())
                .trigger(pipelineTriggerPush())
                .state(pipelineStatePending())
                .variables(List.of(pipelineVariable()))
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .completedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .buildSecondsUsed(1)
                .configurationSources(List.of(pipelineConfigurationSource()))
                .links(pipelinesPipelineLinks())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineCommitTarget pipelineCommitTarget() {
        return BitbucketPipelineCommitTargetBuilder.builder()
                .type("pipeline_commit_target")
                .commit(commit())
                .selector(pipelineSelector())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineConfigurationSource pipelineConfigurationSource() {
        return BitbucketPipelineConfigurationSourceBuilder.builder()
                .source("source")
                .uri("uri")
                .build();
    }

    public static BitbucketPipelineError pipelineError() {
        return BitbucketPipelineErrorBuilder.builder()
                .type("type")
                .key("key")
                .message("message")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelinePullRequestTarget pipelinePullRequestTarget() {
        return BitbucketPipelinePullRequestTargetBuilder.builder()
                .type("pipeline_pullrequest_target")
                .source("source")
                .destination("destination")
                .destinationCommit(commit())
                .commit(commit())
                .pullrequest(pullRequest())
                .selector(pipelineSelector())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineRefTarget pipelineRefTarget() {
        return BitbucketPipelineRefTargetBuilder.builder()
                .type("pipeline_ref_target")
                .refType(BitbucketPipelineRefTargetRefType.BRANCH)
                .refName("ref_name")
                .commit(commit())
                .selector(pipelineSelector())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineSelector pipelineSelector() {
        return BitbucketPipelineSelectorBuilder.builder()
                .type(BitbucketPipelineSelectorType.BRANCHES)
                .pattern("pattern")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStateCompleted pipelineStateCompleted() {
        return BitbucketPipelineStateCompletedBuilder.builder()
                .type("pipeline_state_completed")
                .name(BitbucketPipelineStateCompletedName.COMPLETED)
                .result(pipelineStateCompletedError())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStateCompletedError pipelineStateCompletedError() {
        return BitbucketPipelineStateCompletedErrorBuilder.builder()
                .type("pipeline_state_completed_error")
                .name(BitbucketPipelineStateCompletedErrorName.ERROR)
                .error(pipelineError())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStateCompletedExpired pipelineStateCompletedExpired() {
        return BitbucketPipelineStateCompletedExpiredBuilder.builder()
                .type("pipeline_state_completed_expired")
                .name(BitbucketPipelineStateCompletedExpiredName.EXPIRED)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStateCompletedFailed pipelineStateCompletedFailed() {
        return BitbucketPipelineStateCompletedFailedBuilder.builder()
                .type("pipeline_state_completed_failed")
                .name(BitbucketPipelineStateCompletedFailedName.FAILED)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStateCompletedStopped pipelineStateCompletedStopped() {
        return BitbucketPipelineStateCompletedStoppedBuilder.builder()
                .type("pipeline_state_completed_stopped")
                .name(BitbucketPipelineStateCompletedStoppedName.STOPPED)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStateCompletedSuccessful pipelineStateCompletedSuccessful() {
        return BitbucketPipelineStateCompletedSuccessfulBuilder.builder()
                .type("pipeline_state_completed_successful")
                .name(BitbucketPipelineStateCompletedSuccessfulName.SUCCESSFUL)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStateInProgress pipelineStateInProgress() {
        return BitbucketPipelineStateInProgressBuilder.builder()
                .type("pipeline_state_in_progress")
                .name(BitbucketPipelineStateInProgressName.IN_PROGRESS)
                .stage(pipelineStateInProgressRunning())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStateInProgressPaused pipelineStateInProgressPaused() {
        return BitbucketPipelineStateInProgressPausedBuilder.builder()
                .type("pipeline_state_in_progress_paused")
                .name(BitbucketPipelineStateInProgressPausedName.PAUSED)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStateInProgressRunning pipelineStateInProgressRunning() {
        return BitbucketPipelineStateInProgressRunningBuilder.builder()
                .type("pipeline_state_in_progress_running")
                .name(BitbucketPipelineStateInProgressRunningName.RUNNING)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStatePending pipelineStatePending() {
        return BitbucketPipelineStatePendingBuilder.builder()
                .type("pipeline_state_pending")
                .name(BitbucketPipelineStatePendingName.PENDING)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineTriggerManual pipelineTriggerManual() {
        return BitbucketPipelineTriggerManualBuilder.builder()
                .type("pipeline_trigger_manual")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineTriggerPush pipelineTriggerPush() {
        return BitbucketPipelineTriggerPushBuilder.builder()
                .type("pipeline_trigger_push")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineVariable pipelineVariable() {
        return BitbucketPipelineVariableBuilder.builder()
                .type("type")
                .uuid("uuid")
                .key("key")
                .value("value")
                .secured(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelinesLinksSectionHref pipelinesLinksSectionHref() {
        return BitbucketPipelinesLinksSectionHrefBuilder.builder()
                .type("type")
                .href("href")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelinesPipelineLinks pipelinesPipelineLinks() {
        return BitbucketPipelinesPipelineLinksBuilder.builder()
                .type("type")
                .self(pipelinesLinksSectionHref())
                .steps(pipelinesLinksSectionHref())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketProject project() {
        return BitbucketProjectBuilder.builder()
                .type("type")
                .links(projectLinks())
                .uuid("uuid")
                .key("key")
                .owner(team())
                .name("name")
                .description("description")
                .isPrivate(true)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .hasPubliclyVisibleRepos(true)
                .enforcedSignedCommits(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketProjectLinks projectLinks() {
        return BitbucketProjectLinksBuilder.builder()
                .html(projectLinksHtml())
                .avatar(projectLinksAvatar())
                .build();
    }

    public static BitbucketProjectLinksAvatar projectLinksAvatar() {
        return BitbucketProjectLinksAvatarBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketProjectLinksHtml projectLinksHtml() {
        return BitbucketProjectLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketPullRequest pullRequest() {
        return BitbucketPullRequestBuilder.builder()
                .type("type")
                .links(pullRequestLinks())
                .id(3_000_000_000L)
                .title("title")
                .rendered(pullRequestRendered())
                .summary(pullRequestSummary())
                .state(BitbucketPullRequestState.OPEN)
                .author(account())
                .source(pullRequestEndpoint())
                .destination(pullRequestEndpoint())
                .mergeCommit(pullRequestMergeCommit())
                .commentCount(1)
                .taskCount(1)
                .closeSourceBranch(true)
                .closedBy(account())
                .reason("reason")
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .closedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .reviewers(List.of(account()))
                .participants(List.of(participant()))
                .draft(true)
                .queued(true)
                .description("description")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPullRequestComment pullRequestComment() {
        return BitbucketPullRequestCommentBuilder.builder()
                .type("pullrequest_comment")
                .id(3_000_000_000L)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .content(pullRequestCommentContent())
                .user(account())
                .deleted(true)
                .parent(snippetComment())
                .inline(pullRequestCommentInline())
                .links(pullRequestCommentLinks())
                .pullrequest(pullRequest())
                .resolution(commentResolution())
                .pending(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPullRequestCommentContent pullRequestCommentContent() {
        return BitbucketPullRequestCommentContentBuilder.builder()
                .raw("raw")
                .markup(BitbucketPullRequestCommentContentMarkup.MARKDOWN)
                .html("html")
                .build();
    }

    public static BitbucketPullRequestCommentInline pullRequestCommentInline() {
        return BitbucketPullRequestCommentInlineBuilder.builder()
                .from(1)
                .to(1)
                .startFrom(1)
                .startTo(1)
                .path("path")
                .build();
    }

    public static BitbucketPullRequestCommentLinks pullRequestCommentLinks() {
        return BitbucketPullRequestCommentLinksBuilder.builder()
                .self(pullRequestCommentLinksSelf())
                .html(pullRequestCommentLinksHtml())
                .code(pullRequestCommentLinksCode())
                .build();
    }

    public static BitbucketPullRequestCommentLinksCode pullRequestCommentLinksCode() {
        return BitbucketPullRequestCommentLinksCodeBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketPullRequestCommentLinksHtml pullRequestCommentLinksHtml() {
        return BitbucketPullRequestCommentLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketPullRequestCommentLinksSelf pullRequestCommentLinksSelf() {
        return BitbucketPullRequestCommentLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketPullRequestEndpoint pullRequestEndpoint() {
        return BitbucketPullRequestEndpointBuilder.builder()
                .repository(repository())
                .branch(pullRequestEndpointBranch())
                .commit(pullRequestEndpointCommit())
                .build();
    }

    public static BitbucketPullRequestEndpointBranch pullRequestEndpointBranch() {
        return BitbucketPullRequestEndpointBranchBuilder.builder()
                .name("name")
                .mergeStrategies(List.of(BitbucketPullRequestEndpointBranchMergeStrategy.MERGE_COMMIT))
                .defaultMergeStrategy("default_merge_strategy")
                .build();
    }

    public static BitbucketPullRequestEndpointCommit pullRequestEndpointCommit() {
        return BitbucketPullRequestEndpointCommitBuilder.builder()
                .hash("0123456789abcdef0123456789abcdef01234567")
                .build();
    }

    public static BitbucketPullRequestLinks pullRequestLinks() {
        return BitbucketPullRequestLinksBuilder.builder()
                .self(pullRequestLinksSelf())
                .html(pullRequestLinksHtml())
                .commits(pullRequestLinksCommits())
                .approve(pullRequestLinksApprove())
                .diff(pullRequestLinksDiff())
                .diffstat(pullRequestLinksDiffStat())
                .comments(pullRequestLinksComments())
                .activity(pullRequestLinksActivity())
                .merge(pullRequestLinksMerge())
                .decline(pullRequestLinksDecline())
                .mergeabilityChecks(pullRequestLinksMergeabilityChecks())
                .build();
    }

    public static BitbucketPullRequestLinksActivity pullRequestLinksActivity() {
        return BitbucketPullRequestLinksActivityBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketPullRequestLinksApprove pullRequestLinksApprove() {
        return BitbucketPullRequestLinksApproveBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketPullRequestLinksComments pullRequestLinksComments() {
        return BitbucketPullRequestLinksCommentsBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketPullRequestLinksCommits pullRequestLinksCommits() {
        return BitbucketPullRequestLinksCommitsBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketPullRequestLinksDecline pullRequestLinksDecline() {
        return BitbucketPullRequestLinksDeclineBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketPullRequestLinksDiff pullRequestLinksDiff() {
        return BitbucketPullRequestLinksDiffBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketPullRequestLinksDiffStat pullRequestLinksDiffStat() {
        return BitbucketPullRequestLinksDiffStatBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketPullRequestLinksHtml pullRequestLinksHtml() {
        return BitbucketPullRequestLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketPullRequestLinksMerge pullRequestLinksMerge() {
        return BitbucketPullRequestLinksMergeBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketPullRequestLinksMergeabilityChecks pullRequestLinksMergeabilityChecks() {
        return BitbucketPullRequestLinksMergeabilityChecksBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketPullRequestLinksSelf pullRequestLinksSelf() {
        return BitbucketPullRequestLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketPullRequestMergeCommit pullRequestMergeCommit() {
        return BitbucketPullRequestMergeCommitBuilder.builder()
                .hash("0123456789abcdef0123456789abcdef01234567")
                .build();
    }

    public static BitbucketPullRequestRendered pullRequestRendered() {
        return BitbucketPullRequestRenderedBuilder.builder()
                .title(pullRequestRenderedTitle())
                .description(pullRequestRenderedDescription())
                .reason(pullRequestRenderedReason())
                .build();
    }

    public static BitbucketPullRequestRenderedDescription pullRequestRenderedDescription() {
        return BitbucketPullRequestRenderedDescriptionBuilder.builder()
                .raw("raw")
                .markup(BitbucketPullRequestRenderedDescriptionMarkup.MARKDOWN)
                .html("html")
                .build();
    }

    public static BitbucketPullRequestRenderedReason pullRequestRenderedReason() {
        return BitbucketPullRequestRenderedReasonBuilder.builder()
                .raw("raw")
                .markup(BitbucketPullRequestRenderedReasonMarkup.MARKDOWN)
                .html("html")
                .build();
    }

    public static BitbucketPullRequestRenderedTitle pullRequestRenderedTitle() {
        return BitbucketPullRequestRenderedTitleBuilder.builder()
                .raw("raw")
                .markup(BitbucketPullRequestRenderedTitleMarkup.MARKDOWN)
                .html("html")
                .build();
    }

    public static BitbucketPullRequestSummary pullRequestSummary() {
        return BitbucketPullRequestSummaryBuilder.builder()
                .raw("raw")
                .markup(BitbucketPullRequestSummaryMarkup.MARKDOWN)
                .html("html")
                .build();
    }

    public static BitbucketRepository repository() {
        return BitbucketRepositoryBuilder.builder()
                .type("repository")
                .links(repositoryLinks())
                .uuid("uuid")
                .fullName("full_name")
                .isPrivate(true)
                .scm(BitbucketRepositoryScm.GIT)
                .owner(account())
                .name("name")
                .description("description")
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .size(3_000_000_000L)
                .language("language")
                .hasIssues(true)
                .hasWiki(true)
                .forkPolicy(BitbucketRepositoryForkPolicy.ALLOW_FORKS)
                .enforcedSignedCommits(true)
                .project(project())
                .workspace(workspace())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketRepositoryLinks repositoryLinks() {
        return BitbucketRepositoryLinksBuilder.builder()
                .self(repositoryLinksSelf())
                .html(repositoryLinksHtml())
                .avatar(repositoryLinksAvatar())
                .pullrequests(repositoryLinksPullRequests())
                .commits(repositoryLinksCommits())
                .forks(repositoryLinksForks())
                .watchers(repositoryLinksWatchers())
                .downloads(repositoryLinksDownloads())
                .cloneValue(List.of(repositoryLinksClone()))
                .hooks(repositoryLinksHooks())
                .build();
    }

    public static BitbucketRepositoryLinksAvatar repositoryLinksAvatar() {
        return BitbucketRepositoryLinksAvatarBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketRepositoryLinksClone repositoryLinksClone() {
        return BitbucketRepositoryLinksCloneBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketRepositoryLinksCommits repositoryLinksCommits() {
        return BitbucketRepositoryLinksCommitsBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketRepositoryLinksDownloads repositoryLinksDownloads() {
        return BitbucketRepositoryLinksDownloadsBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketRepositoryLinksForks repositoryLinksForks() {
        return BitbucketRepositoryLinksForksBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketRepositoryLinksHooks repositoryLinksHooks() {
        return BitbucketRepositoryLinksHooksBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketRepositoryLinksHtml repositoryLinksHtml() {
        return BitbucketRepositoryLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketRepositoryLinksPullRequests repositoryLinksPullRequests() {
        return BitbucketRepositoryLinksPullRequestsBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketRepositoryLinksSelf repositoryLinksSelf() {
        return BitbucketRepositoryLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketRepositoryLinksWatchers repositoryLinksWatchers() {
        return BitbucketRepositoryLinksWatchersBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketRepositoryPermission repositoryPermission() {
        return BitbucketRepositoryPermissionBuilder.builder()
                .type("type")
                .permission(BitbucketRepositoryPermissionLevel.READ)
                .user(user())
                .repository(repository())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketSnippet snippet() {
        return BitbucketSnippetBuilder.builder()
                .type("type")
                .id("id")
                .title("title")
                .scm(BitbucketSnippetScm.GIT)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .owner(account())
                .creator(account())
                .isPrivate(true)
                .files(Map.of("key", snippetFile()))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketSnippetComment snippetComment() {
        return BitbucketSnippetCommentBuilder.builder()
                .type("snippet_comment")
                .id(3_000_000_000L)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .content(snippetCommentContent())
                .user(account())
                .deleted(true)
                .inline(snippetCommentInline())
                .links(snippetCommentLinks())
                .snippet(snippet())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketSnippetCommentContent snippetCommentContent() {
        return BitbucketSnippetCommentContentBuilder.builder()
                .raw("raw")
                .markup(BitbucketSnippetCommentContentMarkup.MARKDOWN)
                .html("html")
                .build();
    }

    public static BitbucketSnippetCommentInline snippetCommentInline() {
        return BitbucketSnippetCommentInlineBuilder.builder()
                .from(1)
                .to(1)
                .startFrom(1)
                .startTo(1)
                .path("path")
                .build();
    }

    public static BitbucketSnippetCommentLinks snippetCommentLinks() {
        return BitbucketSnippetCommentLinksBuilder.builder()
                .self(snippetCommentLinksSelf())
                .html(snippetCommentLinksHtml())
                .code(snippetCommentLinksCode())
                .build();
    }

    public static BitbucketSnippetCommentLinksCode snippetCommentLinksCode() {
        return BitbucketSnippetCommentLinksCodeBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketSnippetCommentLinksHtml snippetCommentLinksHtml() {
        return BitbucketSnippetCommentLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketSnippetCommentLinksSelf snippetCommentLinksSelf() {
        return BitbucketSnippetCommentLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketSnippetCommit snippetCommit() {
        return BitbucketSnippetCommitBuilder.builder()
                .type("snippet_commit")
                .hash("0123456789abcdef0123456789abcdef01234567")
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .author(author())
                .committer(committer())
                .message("message")
                .summary(snippetCommitSummary())
                .parents(List.of(commit()))
                .links(snippetCommitLinks())
                .snippet(snippet())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketSnippetCommitLinks snippetCommitLinks() {
        return BitbucketSnippetCommitLinksBuilder.builder()
                .self(snippetCommitLinksSelf())
                .html(snippetCommitLinksHtml())
                .diff(snippetCommitLinksDiff())
                .build();
    }

    public static BitbucketSnippetCommitLinksDiff snippetCommitLinksDiff() {
        return BitbucketSnippetCommitLinksDiffBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketSnippetCommitLinksHtml snippetCommitLinksHtml() {
        return BitbucketSnippetCommitLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketSnippetCommitLinksSelf snippetCommitLinksSelf() {
        return BitbucketSnippetCommitLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketSnippetCommitSummary snippetCommitSummary() {
        return BitbucketSnippetCommitSummaryBuilder.builder()
                .raw("raw")
                .markup(BitbucketSnippetCommitSummaryMarkup.MARKDOWN)
                .html("html")
                .build();
    }

    public static BitbucketSnippetFile snippetFile() {
        return BitbucketSnippetFileBuilder.builder()
                .links(snippetFileLinks())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketSnippetFileLinks snippetFileLinks() {
        return BitbucketSnippetFileLinksBuilder.builder()
                .self(snippetFileLinksSelf())
                .html(snippetFileLinksHtml())
                .build();
    }

    public static BitbucketSnippetFileLinksHtml snippetFileLinksHtml() {
        return BitbucketSnippetFileLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketSnippetFileLinksSelf snippetFileLinksSelf() {
        return BitbucketSnippetFileLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketTag tag() {
        return BitbucketTagBuilder.builder()
                .type("tag")
                .links(tagLinks())
                .name("name")
                .target(commit())
                .message("message")
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .tagger(author())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketTagLinks tagLinks() {
        return BitbucketTagLinksBuilder.builder()
                .self(tagLinksSelf())
                .commits(tagLinksCommits())
                .html(tagLinksHtml())
                .build();
    }

    public static BitbucketTagLinksCommits tagLinksCommits() {
        return BitbucketTagLinksCommitsBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketTagLinksHtml tagLinksHtml() {
        return BitbucketTagLinksHtmlBuilder.builder().href("href").name("name").build();
    }

    public static BitbucketTagLinksSelf tagLinksSelf() {
        return BitbucketTagLinksSelfBuilder.builder().href("href").name("name").build();
    }

    public static BitbucketTeam team() {
        return BitbucketTeamBuilder.builder()
                .type("type")
                .links(teamLinks())
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .displayName("display_name")
                .uuid("uuid")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketTeamLinks teamLinks() {
        return BitbucketTeamLinksBuilder.builder()
                .avatar(link())
                .self(link())
                .html(link())
                .members(link())
                .projects(link())
                .repositories(link())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUser user() {
        return BitbucketUserBuilder.builder()
                .type("type")
                .links(userLinks())
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .displayName("display_name")
                .uuid("uuid")
                .accountId("account_id")
                .accountStatus("account_status")
                .has2faEnabled(true)
                .nickname("nickname")
                .isStaff(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUserLinks userLinks() {
        return BitbucketUserLinksBuilder.builder()
                .avatar(link())
                .self(link())
                .html(link())
                .repositories(link())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketWebhookSubscription webhookSubscription() {
        return BitbucketWebhookSubscriptionBuilder.builder()
                .type("type")
                .uuid("uuid")
                .url("url")
                .description("description")
                .subjectType(BitbucketWebhookSubscriptionSubjectType.REPOSITORY)
                .subject(repository())
                .active(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .events(List.of(BitbucketWebhookSubscriptionEvent.ISSUE_COMMENT_CREATED))
                .secretSet(true)
                .secret("secret")
                .links(webhooksSubscriptionLinks())
                .skipCertVerification(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketWebhooksSubscriptionLink webhooksSubscriptionLink() {
        return BitbucketWebhooksSubscriptionLinkBuilder.builder().href("href").build();
    }

    public static BitbucketWebhooksSubscriptionLinks webhooksSubscriptionLinks() {
        return BitbucketWebhooksSubscriptionLinksBuilder.builder()
                .self(webhooksSubscriptionLink())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketWorkspace workspace() {
        return BitbucketWorkspaceBuilder.builder()
                .type("workspace")
                .links(workspaceLinks())
                .uuid("uuid")
                .name("name")
                .slug("slug")
                .isPrivate(true)
                .isPersonal(true)
                .enforcedSignedCommits(true)
                .isPrivacyEnforced(true)
                .forkingMode(BitbucketWorkspaceForkingMode.ALLOW_FORKS)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketWorkspaceLinks workspaceLinks() {
        return BitbucketWorkspaceLinksBuilder.builder()
                .avatar(workspaceLinksAvatar())
                .html(workspaceLinksHtml())
                .members(workspaceLinksMembers())
                .owners(workspaceLinksOwners())
                .projects(workspaceLinksProjects())
                .repositories(workspaceLinksRepositories())
                .snippets(workspaceLinksSnippets())
                .self(workspaceLinksSelf())
                .build();
    }

    public static BitbucketWorkspaceLinksAvatar workspaceLinksAvatar() {
        return BitbucketWorkspaceLinksAvatarBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketWorkspaceLinksHtml workspaceLinksHtml() {
        return BitbucketWorkspaceLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketWorkspaceLinksMembers workspaceLinksMembers() {
        return BitbucketWorkspaceLinksMembersBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketWorkspaceLinksOwners workspaceLinksOwners() {
        return BitbucketWorkspaceLinksOwnersBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketWorkspaceLinksProjects workspaceLinksProjects() {
        return BitbucketWorkspaceLinksProjectsBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketWorkspaceLinksRepositories workspaceLinksRepositories() {
        return BitbucketWorkspaceLinksRepositoriesBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketWorkspaceLinksSelf workspaceLinksSelf() {
        return BitbucketWorkspaceLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketWorkspaceLinksSnippets workspaceLinksSnippets() {
        return BitbucketWorkspaceLinksSnippetsBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }
}
