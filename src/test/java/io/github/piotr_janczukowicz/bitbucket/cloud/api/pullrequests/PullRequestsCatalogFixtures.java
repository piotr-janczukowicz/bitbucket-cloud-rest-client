package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestState;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class PullRequestsCatalogFixtures {

    private PullRequestsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketCreatePullRequestCommentPayload createPullRequestCommentPayload() {
        return BitbucketCreatePullRequestCommentPayloadBuilder.builder()
                .type("type")
                .id(3_000_000_000L)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .content(CommonCatalogFixtures.pullRequestCommentContent())
                .user(CommonCatalogFixtures.account())
                .deleted(true)
                .parent(CommonCatalogFixtures.snippetComment())
                .inline(CommonCatalogFixtures.pullRequestCommentInline())
                .links(CommonCatalogFixtures.pullRequestCommentLinks())
                .pullrequest(CommonCatalogFixtures.pullRequest())
                .resolution(CommonCatalogFixtures.commentResolution())
                .pending(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCreatePullRequestPayload createPullRequestPayload() {
        return BitbucketCreatePullRequestPayloadBuilder.builder()
                .type("type")
                .links(CommonCatalogFixtures.pullRequestLinks())
                .id(3_000_000_000L)
                .title("title")
                .rendered(CommonCatalogFixtures.pullRequestRendered())
                .summary(CommonCatalogFixtures.pullRequestSummary())
                .state(BitbucketPullRequestState.OPEN)
                .author(CommonCatalogFixtures.account())
                .source(CommonCatalogFixtures.pullRequestEndpoint())
                .destination(CommonCatalogFixtures.pullRequestEndpoint())
                .mergeCommit(CommonCatalogFixtures.pullRequestMergeCommit())
                .commentCount(1)
                .taskCount(1)
                .closeSourceBranch(true)
                .closedBy(CommonCatalogFixtures.account())
                .reason("reason")
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .closedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .reviewers(List.of(CommonCatalogFixtures.account()))
                .participants(List.of(CommonCatalogFixtures.participant()))
                .draft(true)
                .queued(true)
                .description("description")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCreatePullRequestTaskContent createPullRequestTaskContent() {
        return BitbucketCreatePullRequestTaskContentBuilder.builder().raw("raw").build();
    }

    public static BitbucketCreatePullRequestTaskPayload createPullRequestTaskPayload() {
        return BitbucketCreatePullRequestTaskPayloadBuilder.builder()
                .content(createPullRequestTaskContent())
                .comment(CommonCatalogFixtures.snippetComment())
                .pending(true)
                .build();
    }

    public static BitbucketCurrentUserPermissionCheck currentUserPermissionCheck() {
        return BitbucketCurrentUserPermissionCheckBuilder.builder()
                .type(BitbucketCurrentUserPermissionCheckType.CURRENT_USER_PERMISSION_CHECK)
                .status(BitbucketCurrentUserPermissionCheckStatus.PASSED)
                .required(true)
                .blocking(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCustomOnMergeCheck customOnMergeCheck() {
        return BitbucketCustomOnMergeCheckBuilder.builder()
                .type(BitbucketCustomOnMergeCheckType.CUSTOM_ON_MERGE_CHECK)
                .status(BitbucketCustomOnMergeCheckStatus.PASSED)
                .required(true)
                .blocking(true)
                .check(Map.of("key", "value"))
                .uuid("uuid")
                .message("message")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCustomPreMergeCheck customPreMergeCheck() {
        return BitbucketCustomPreMergeCheckBuilder.builder()
                .type(BitbucketCustomPreMergeCheckType.CUSTOM_PRE_MERGE_CHECK)
                .status(BitbucketCustomPreMergeCheckStatus.PASSED)
                .required(true)
                .blocking(true)
                .check(Map.of("key", "value"))
                .uuid("uuid")
                .message("message")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketGetMergeTaskStatusForPullRequestResponse getMergeTaskStatusForPullRequestResponse() {
        return BitbucketGetMergeTaskStatusForPullRequestResponseBuilder.builder()
                .taskStatus(BitbucketGetMergeTaskStatusForPullRequestResponseTaskStatus.PENDING)
                .links(getMergeTaskStatusForPullRequestResponseLinks())
                .mergeResult(CommonCatalogFixtures.pullRequest())
                .queuedPullrequest(CommonCatalogFixtures.mergeQueuePullRequest())
                .build();
    }

    public static BitbucketGetMergeTaskStatusForPullRequestResponseLinks
            getMergeTaskStatusForPullRequestResponseLinks() {
        return BitbucketGetMergeTaskStatusForPullRequestResponseLinksBuilder.builder()
                .self(CommonCatalogFixtures.link())
                .build();
    }

    public static BitbucketGitMergeabilityCheck gitMergeabilityCheck() {
        return BitbucketGitMergeabilityCheckBuilder.builder()
                .type(BitbucketGitMergeabilityCheckType.GIT_MERGEABILITY_CHECK)
                .status(BitbucketGitMergeabilityCheckStatus.PASSED)
                .required(true)
                .blocking(true)
                .reason(BitbucketGitMergeabilityCheckReason.CLEAN)
                .links(Map.of("key", "value"))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketListActivityLogForPullRequestResponse listActivityLogForPullRequestResponse() {
        return BitbucketListActivityLogForPullRequestResponseBuilder.builder()
                .pagelen(1)
                .next("next")
                .values(List.of(pullRequestActivity()))
                .build();
    }

    public static BitbucketListCommitStatusesForPullRequestFilter listCommitStatusesForPullRequestFilter() {
        return BitbucketListCommitStatusesForPullRequestFilterBuilder.builder()
                .q("q")
                .sort("sort")
                .build();
    }

    public static BitbucketListPullRequestCommentsFilter listPullRequestCommentsFilter() {
        return BitbucketListPullRequestCommentsFilterBuilder.builder()
                .q("q")
                .sort("sort")
                .build();
    }

    public static BitbucketListPullRequestMergeabilityChecksFilter listPullRequestMergeabilityChecksFilter() {
        return BitbucketListPullRequestMergeabilityChecksFilterBuilder.builder()
                .q("q")
                .build();
    }

    public static BitbucketListPullRequestTasksFilter listPullRequestTasksFilter() {
        return BitbucketListPullRequestTasksFilterBuilder.builder()
                .q("q")
                .sort("sort")
                .build();
    }

    public static BitbucketListPullRequestsForCommitFilter listPullRequestsForCommitFilter() {
        return BitbucketListPullRequestsForCommitFilterBuilder.builder().page(1).build();
    }

    public static BitbucketListRepositoryPullRequestActivityLogResponse listRepositoryPullRequestActivityLogResponse() {
        return BitbucketListRepositoryPullRequestActivityLogResponseBuilder.builder()
                .pagelen(1)
                .next("next")
                .values(List.of(pullRequestActivity()))
                .build();
    }

    public static BitbucketListRepositoryPullRequestsFilter listRepositoryPullRequestsFilter() {
        return BitbucketListRepositoryPullRequestsFilterBuilder.builder()
                .state(List.of(BitbucketListRepositoryPullRequestsState.OPEN))
                .q("q")
                .sort("sort")
                .build();
    }

    public static BitbucketMergePullRequestFilter mergePullRequestFilter() {
        return BitbucketMergePullRequestFilterBuilder.builder().async(true).build();
    }

    public static BitbucketMergePullRequestPayload mergePullRequestPayload() {
        return BitbucketMergePullRequestPayloadBuilder.builder()
                .type("type")
                .message("message")
                .closeSourceBranch(true)
                .mergeStrategy(BitbucketMergePullRequestMergeStrategy.MERGE_COMMIT)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketMergeQueueCheck mergeQueueCheck() {
        return BitbucketMergeQueueCheckBuilder.builder()
                .type(BitbucketMergeQueueCheckType.MERGE_QUEUE_CHECK)
                .status(BitbucketMergeQueueCheckStatus.PASSED)
                .required(true)
                .blocking(true)
                .queued(true)
                .mergeQueue(CommonCatalogFixtures.mergeQueue())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPaginatedPullRequestComments paginatedPullRequestComments() {
        return BitbucketPaginatedPullRequestCommentsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(CommonCatalogFixtures.pullRequestComment()))
                .build();
    }

    public static BitbucketPaginatedTasks paginatedTasks() {
        return BitbucketPaginatedTasksBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(pullRequestCommentTask()))
                .build();
    }

    public static BitbucketPullRequestActivity pullRequestActivity() {
        return BitbucketPullRequestActivityBuilder.builder()
                .comment(CommonCatalogFixtures.pullRequestComment())
                .update(pullRequestActivityUpdate())
                .approval(pullRequestActivityApproval())
                .pullRequest(CommonCatalogFixtures.pullRequest())
                .build();
    }

    public static BitbucketPullRequestActivityApproval pullRequestActivityApproval() {
        return BitbucketPullRequestActivityApprovalBuilder.builder()
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .pullrequest(CommonCatalogFixtures.pullRequest())
                .user(CommonCatalogFixtures.account())
                .build();
    }

    public static BitbucketPullRequestActivityUpdate pullRequestActivityUpdate() {
        return BitbucketPullRequestActivityUpdateBuilder.builder()
                .description("description")
                .title("title")
                .destination(CommonCatalogFixtures.pullRequestEndpoint())
                .source(CommonCatalogFixtures.pullRequestEndpoint())
                .reason("reason")
                .state(BitbucketPullRequestActivityUpdateState.OPEN)
                .author(CommonCatalogFixtures.account())
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static BitbucketPullRequestCommentTask pullRequestCommentTask() {
        return BitbucketPullRequestCommentTaskBuilder.builder()
                .id(3_000_000_000L)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .state(BitbucketPullRequestCommentTaskState.RESOLVED)
                .content(pullRequestCommentTaskContent())
                .creator(CommonCatalogFixtures.account())
                .pending(true)
                .resolvedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .resolvedBy(CommonCatalogFixtures.account())
                .links(pullRequestCommentTaskLinks())
                .comment(CommonCatalogFixtures.snippetComment())
                .build();
    }

    public static BitbucketPullRequestCommentTaskContent pullRequestCommentTaskContent() {
        return BitbucketPullRequestCommentTaskContentBuilder.builder()
                .raw("raw")
                .markup(BitbucketPullRequestCommentTaskContentMarkup.MARKDOWN)
                .html("html")
                .build();
    }

    public static BitbucketPullRequestCommentTaskLinks pullRequestCommentTaskLinks() {
        return BitbucketPullRequestCommentTaskLinksBuilder.builder()
                .self(pullRequestCommentTaskLinksSelf())
                .html(pullRequestCommentTaskLinksHtml())
                .build();
    }

    public static BitbucketPullRequestCommentTaskLinksHtml pullRequestCommentTaskLinksHtml() {
        return BitbucketPullRequestCommentTaskLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketPullRequestCommentTaskLinksSelf pullRequestCommentTaskLinksSelf() {
        return BitbucketPullRequestCommentTaskLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketPullRequestMergeabilityChecks pullRequestMergeabilityChecks() {
        return BitbucketPullRequestMergeabilityChecksBuilder.builder()
                .size(3_000_000_000L)
                .values(List.of(pullRequestStateCheck()))
                .build();
    }

    public static BitbucketPullRequestStateCheck pullRequestStateCheck() {
        return BitbucketPullRequestStateCheckBuilder.builder()
                .type(BitbucketPullRequestStateCheckType.PULLREQUEST_STATE_CHECK)
                .status(BitbucketPullRequestStateCheckStatus.PASSED)
                .required(true)
                .blocking(true)
                .state(BitbucketPullRequestStateCheckState.OPEN)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketStandardMergeCheck standardMergeCheck() {
        return BitbucketStandardMergeCheckBuilder.builder()
                .type(BitbucketStandardMergeCheckType.STANDARD_MERGE_CHECK)
                .status(BitbucketStandardMergeCheckStatus.PASSED)
                .required(true)
                .blocking(true)
                .check(Map.of("key", "value"))
                .requirement(Map.of("key", "value"))
                .observed(Map.of("key", "value"))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdatePullRequestCommentPayload updatePullRequestCommentPayload() {
        return BitbucketUpdatePullRequestCommentPayloadBuilder.builder()
                .type("type")
                .id(3_000_000_000L)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .content(CommonCatalogFixtures.pullRequestCommentContent())
                .user(CommonCatalogFixtures.account())
                .deleted(true)
                .parent(CommonCatalogFixtures.snippetComment())
                .inline(CommonCatalogFixtures.pullRequestCommentInline())
                .links(CommonCatalogFixtures.pullRequestCommentLinks())
                .pullrequest(CommonCatalogFixtures.pullRequest())
                .resolution(CommonCatalogFixtures.commentResolution())
                .pending(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdatePullRequestPayload updatePullRequestPayload() {
        return BitbucketUpdatePullRequestPayloadBuilder.builder()
                .type("type")
                .links(CommonCatalogFixtures.pullRequestLinks())
                .id(3_000_000_000L)
                .title("title")
                .rendered(CommonCatalogFixtures.pullRequestRendered())
                .summary(CommonCatalogFixtures.pullRequestSummary())
                .state(BitbucketPullRequestState.OPEN)
                .author(CommonCatalogFixtures.account())
                .source(CommonCatalogFixtures.pullRequestEndpoint())
                .destination(CommonCatalogFixtures.pullRequestEndpoint())
                .mergeCommit(CommonCatalogFixtures.pullRequestMergeCommit())
                .commentCount(1)
                .taskCount(1)
                .closeSourceBranch(true)
                .closedBy(CommonCatalogFixtures.account())
                .reason("reason")
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .closedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .reviewers(List.of(CommonCatalogFixtures.account()))
                .participants(List.of(CommonCatalogFixtures.participant()))
                .draft(true)
                .queued(true)
                .description("description")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdatePullRequestTaskContent updatePullRequestTaskContent() {
        return BitbucketUpdatePullRequestTaskContentBuilder.builder().raw("raw").build();
    }

    public static BitbucketUpdatePullRequestTaskPayload updatePullRequestTaskPayload() {
        return BitbucketUpdatePullRequestTaskPayloadBuilder.builder()
                .content(updatePullRequestTaskContent())
                .state(BitbucketUpdatePullRequestTaskState.RESOLVED)
                .build();
    }
}
