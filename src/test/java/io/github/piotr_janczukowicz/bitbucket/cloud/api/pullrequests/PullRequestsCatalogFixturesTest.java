package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullRequestsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreatePullRequestCommentPayloadIsCopied() {
        final BitbucketCreatePullRequestCommentPayload fixture =
                PullRequestsCatalogFixtures.createPullRequestCommentPayload();

        assertThat(BitbucketCreatePullRequestCommentPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreatePullRequestPayloadIsCopied() {
        final BitbucketCreatePullRequestPayload fixture = PullRequestsCatalogFixtures.createPullRequestPayload();

        assertThat(BitbucketCreatePullRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreatePullRequestTaskContentIsCopied() {
        final BitbucketCreatePullRequestTaskContent fixture =
                PullRequestsCatalogFixtures.createPullRequestTaskContent();

        assertThat(BitbucketCreatePullRequestTaskContentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreatePullRequestTaskPayloadIsCopied() {
        final BitbucketCreatePullRequestTaskPayload fixture =
                PullRequestsCatalogFixtures.createPullRequestTaskPayload();

        assertThat(BitbucketCreatePullRequestTaskPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCurrentUserPermissionCheckIsCopied() {
        final BitbucketCurrentUserPermissionCheck fixture = PullRequestsCatalogFixtures.currentUserPermissionCheck();

        assertThat(BitbucketCurrentUserPermissionCheckBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomOnMergeCheckIsCopied() {
        final BitbucketCustomOnMergeCheck fixture = PullRequestsCatalogFixtures.customOnMergeCheck();

        assertThat(BitbucketCustomOnMergeCheckBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCustomPreMergeCheckIsCopied() {
        final BitbucketCustomPreMergeCheck fixture = PullRequestsCatalogFixtures.customPreMergeCheck();

        assertThat(BitbucketCustomPreMergeCheckBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetMergeTaskStatusForPullRequestResponseIsCopied() {
        final BitbucketGetMergeTaskStatusForPullRequestResponse fixture =
                PullRequestsCatalogFixtures.getMergeTaskStatusForPullRequestResponse();

        assertThat(BitbucketGetMergeTaskStatusForPullRequestResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetMergeTaskStatusForPullRequestResponseLinksIsCopied() {
        final BitbucketGetMergeTaskStatusForPullRequestResponseLinks fixture =
                PullRequestsCatalogFixtures.getMergeTaskStatusForPullRequestResponseLinks();

        assertThat(BitbucketGetMergeTaskStatusForPullRequestResponseLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGitMergeabilityCheckIsCopied() {
        final BitbucketGitMergeabilityCheck fixture = PullRequestsCatalogFixtures.gitMergeabilityCheck();

        assertThat(BitbucketGitMergeabilityCheckBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListActivityLogForPullRequestResponseIsCopied() {
        final BitbucketListActivityLogForPullRequestResponse fixture =
                PullRequestsCatalogFixtures.listActivityLogForPullRequestResponse();

        assertThat(BitbucketListActivityLogForPullRequestResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListCommitStatusesForPullRequestFilterIsCopied() {
        final BitbucketListCommitStatusesForPullRequestFilter fixture =
                PullRequestsCatalogFixtures.listCommitStatusesForPullRequestFilter();

        assertThat(BitbucketListCommitStatusesForPullRequestFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListPullRequestCommentsFilterIsCopied() {
        final BitbucketListPullRequestCommentsFilter fixture =
                PullRequestsCatalogFixtures.listPullRequestCommentsFilter();

        assertThat(BitbucketListPullRequestCommentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListPullRequestMergeabilityChecksFilterIsCopied() {
        final BitbucketListPullRequestMergeabilityChecksFilter fixture =
                PullRequestsCatalogFixtures.listPullRequestMergeabilityChecksFilter();

        assertThat(BitbucketListPullRequestMergeabilityChecksFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListPullRequestTasksFilterIsCopied() {
        final BitbucketListPullRequestTasksFilter fixture = PullRequestsCatalogFixtures.listPullRequestTasksFilter();

        assertThat(BitbucketListPullRequestTasksFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListPullRequestsForCommitFilterIsCopied() {
        final BitbucketListPullRequestsForCommitFilter fixture =
                PullRequestsCatalogFixtures.listPullRequestsForCommitFilter();

        assertThat(BitbucketListPullRequestsForCommitFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepositoryPullRequestActivityLogResponseIsCopied() {
        final BitbucketListRepositoryPullRequestActivityLogResponse fixture =
                PullRequestsCatalogFixtures.listRepositoryPullRequestActivityLogResponse();

        assertThat(BitbucketListRepositoryPullRequestActivityLogResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepositoryPullRequestsFilterIsCopied() {
        final BitbucketListRepositoryPullRequestsFilter fixture =
                PullRequestsCatalogFixtures.listRepositoryPullRequestsFilter();

        assertThat(BitbucketListRepositoryPullRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergePullRequestFilterIsCopied() {
        final BitbucketMergePullRequestFilter fixture = PullRequestsCatalogFixtures.mergePullRequestFilter();

        assertThat(BitbucketMergePullRequestFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergePullRequestPayloadIsCopied() {
        final BitbucketMergePullRequestPayload fixture = PullRequestsCatalogFixtures.mergePullRequestPayload();

        assertThat(BitbucketMergePullRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeQueueCheckIsCopied() {
        final BitbucketMergeQueueCheck fixture = PullRequestsCatalogFixtures.mergeQueueCheck();

        assertThat(BitbucketMergeQueueCheckBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedPullRequestCommentsIsCopied() {
        final BitbucketPaginatedPullRequestComments fixture =
                PullRequestsCatalogFixtures.paginatedPullRequestComments();

        assertThat(BitbucketPaginatedPullRequestCommentsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedTasksIsCopied() {
        final BitbucketPaginatedTasks fixture = PullRequestsCatalogFixtures.paginatedTasks();

        assertThat(BitbucketPaginatedTasksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestActivityIsCopied() {
        final BitbucketPullRequestActivity fixture = PullRequestsCatalogFixtures.pullRequestActivity();

        assertThat(BitbucketPullRequestActivityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestActivityApprovalIsCopied() {
        final BitbucketPullRequestActivityApproval fixture = PullRequestsCatalogFixtures.pullRequestActivityApproval();

        assertThat(BitbucketPullRequestActivityApprovalBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestActivityUpdateIsCopied() {
        final BitbucketPullRequestActivityUpdate fixture = PullRequestsCatalogFixtures.pullRequestActivityUpdate();

        assertThat(BitbucketPullRequestActivityUpdateBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestCommentTaskIsCopied() {
        final BitbucketPullRequestCommentTask fixture = PullRequestsCatalogFixtures.pullRequestCommentTask();

        assertThat(BitbucketPullRequestCommentTaskBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestCommentTaskContentIsCopied() {
        final BitbucketPullRequestCommentTaskContent fixture =
                PullRequestsCatalogFixtures.pullRequestCommentTaskContent();

        assertThat(BitbucketPullRequestCommentTaskContentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestCommentTaskLinksIsCopied() {
        final BitbucketPullRequestCommentTaskLinks fixture = PullRequestsCatalogFixtures.pullRequestCommentTaskLinks();

        assertThat(BitbucketPullRequestCommentTaskLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestCommentTaskLinksHtmlIsCopied() {
        final BitbucketPullRequestCommentTaskLinksHtml fixture =
                PullRequestsCatalogFixtures.pullRequestCommentTaskLinksHtml();

        assertThat(BitbucketPullRequestCommentTaskLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestCommentTaskLinksSelfIsCopied() {
        final BitbucketPullRequestCommentTaskLinksSelf fixture =
                PullRequestsCatalogFixtures.pullRequestCommentTaskLinksSelf();

        assertThat(BitbucketPullRequestCommentTaskLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestMergeabilityChecksIsCopied() {
        final BitbucketPullRequestMergeabilityChecks fixture =
                PullRequestsCatalogFixtures.pullRequestMergeabilityChecks();

        assertThat(BitbucketPullRequestMergeabilityChecksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestStateCheckIsCopied() {
        final BitbucketPullRequestStateCheck fixture = PullRequestsCatalogFixtures.pullRequestStateCheck();

        assertThat(BitbucketPullRequestStateCheckBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenStandardMergeCheckIsCopied() {
        final BitbucketStandardMergeCheck fixture = PullRequestsCatalogFixtures.standardMergeCheck();

        assertThat(BitbucketStandardMergeCheckBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePullRequestCommentPayloadIsCopied() {
        final BitbucketUpdatePullRequestCommentPayload fixture =
                PullRequestsCatalogFixtures.updatePullRequestCommentPayload();

        assertThat(BitbucketUpdatePullRequestCommentPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePullRequestPayloadIsCopied() {
        final BitbucketUpdatePullRequestPayload fixture = PullRequestsCatalogFixtures.updatePullRequestPayload();

        assertThat(BitbucketUpdatePullRequestPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePullRequestTaskContentIsCopied() {
        final BitbucketUpdatePullRequestTaskContent fixture =
                PullRequestsCatalogFixtures.updatePullRequestTaskContent();

        assertThat(BitbucketUpdatePullRequestTaskContentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePullRequestTaskPayloadIsCopied() {
        final BitbucketUpdatePullRequestTaskPayload fixture =
                PullRequestsCatalogFixtures.updatePullRequestTaskPayload();

        assertThat(BitbucketUpdatePullRequestTaskPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
