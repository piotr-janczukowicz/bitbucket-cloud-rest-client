package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CommonCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAccountIsCopied() {
        final BitbucketAccount fixture = CommonCatalogFixtures.account();

        assertThat(BitbucketAccountBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAuthorIsCopied() {
        final BitbucketAuthor fixture = CommonCatalogFixtures.author();

        assertThat(BitbucketAuthorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchIsCopied() {
        final BitbucketBranch fixture = CommonCatalogFixtures.branch();

        assertThat(BitbucketBranchBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchLinksIsCopied() {
        final BitbucketBranchLinks fixture = CommonCatalogFixtures.branchLinks();

        assertThat(BitbucketBranchLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchLinksCommitsIsCopied() {
        final BitbucketBranchLinksCommits fixture = CommonCatalogFixtures.branchLinksCommits();

        assertThat(BitbucketBranchLinksCommitsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchLinksHtmlIsCopied() {
        final BitbucketBranchLinksHtml fixture = CommonCatalogFixtures.branchLinksHtml();

        assertThat(BitbucketBranchLinksHtmlBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchLinksSelfIsCopied() {
        final BitbucketBranchLinksSelf fixture = CommonCatalogFixtures.branchLinksSelf();

        assertThat(BitbucketBranchLinksSelfBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommentResolutionIsCopied() {
        final BitbucketCommentResolution fixture = CommonCatalogFixtures.commentResolution();

        assertThat(BitbucketCommentResolutionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitIsCopied() {
        final BitbucketCommit fixture = CommonCatalogFixtures.commit();

        assertThat(BitbucketCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitCommentIsCopied() {
        final BitbucketCommitComment fixture = CommonCatalogFixtures.commitComment();

        assertThat(BitbucketCommitCommentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitCommentContentIsCopied() {
        final BitbucketCommitCommentContent fixture = CommonCatalogFixtures.commitCommentContent();

        assertThat(BitbucketCommitCommentContentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitCommentInlineIsCopied() {
        final BitbucketCommitCommentInline fixture = CommonCatalogFixtures.commitCommentInline();

        assertThat(BitbucketCommitCommentInlineBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitCommentLinksIsCopied() {
        final BitbucketCommitCommentLinks fixture = CommonCatalogFixtures.commitCommentLinks();

        assertThat(BitbucketCommitCommentLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitCommentLinksCodeIsCopied() {
        final BitbucketCommitCommentLinksCode fixture = CommonCatalogFixtures.commitCommentLinksCode();

        assertThat(BitbucketCommitCommentLinksCodeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitCommentLinksHtmlIsCopied() {
        final BitbucketCommitCommentLinksHtml fixture = CommonCatalogFixtures.commitCommentLinksHtml();

        assertThat(BitbucketCommitCommentLinksHtmlBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitCommentLinksSelfIsCopied() {
        final BitbucketCommitCommentLinksSelf fixture = CommonCatalogFixtures.commitCommentLinksSelf();

        assertThat(BitbucketCommitCommentLinksSelfBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitFileIsCopied() {
        final BitbucketCommitFile fixture = CommonCatalogFixtures.commitFile();

        assertThat(BitbucketCommitFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitStatusIsCopied() {
        final BitbucketCommitStatus fixture = CommonCatalogFixtures.commitStatus();

        assertThat(BitbucketCommitStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitStatusLinksIsCopied() {
        final BitbucketCommitStatusLinks fixture = CommonCatalogFixtures.commitStatusLinks();

        assertThat(BitbucketCommitStatusLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitStatusLinksCommitIsCopied() {
        final BitbucketCommitStatusLinksCommit fixture = CommonCatalogFixtures.commitStatusLinksCommit();

        assertThat(BitbucketCommitStatusLinksCommitBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitStatusLinksSelfIsCopied() {
        final BitbucketCommitStatusLinksSelf fixture = CommonCatalogFixtures.commitStatusLinksSelf();

        assertThat(BitbucketCommitStatusLinksSelfBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitSummaryIsCopied() {
        final BitbucketCommitSummary fixture = CommonCatalogFixtures.commitSummary();

        assertThat(BitbucketCommitSummaryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitterIsCopied() {
        final BitbucketCommitter fixture = CommonCatalogFixtures.committer();

        assertThat(BitbucketCommitterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDefaultReviewerAndTypeIsCopied() {
        final BitbucketDefaultReviewerAndType fixture = CommonCatalogFixtures.defaultReviewerAndType();

        assertThat(BitbucketDefaultReviewerAndTypeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiffStatIsCopied() {
        final BitbucketDiffStat fixture = CommonCatalogFixtures.diffStat();

        assertThat(BitbucketDiffStatBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFileConflictIsCopied() {
        final BitbucketFileConflict fixture = CommonCatalogFixtures.fileConflict();

        assertThat(BitbucketFileConflictBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupIsCopied() {
        final BitbucketGroup fixture = CommonCatalogFixtures.group();

        assertThat(BitbucketGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupLinksIsCopied() {
        final BitbucketGroupLinks fixture = CommonCatalogFixtures.groupLinks();

        assertThat(BitbucketGroupLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupLinksHtmlIsCopied() {
        final BitbucketGroupLinksHtml fixture = CommonCatalogFixtures.groupLinksHtml();

        assertThat(BitbucketGroupLinksHtmlBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupLinksSelfIsCopied() {
        final BitbucketGroupLinksSelf fixture = CommonCatalogFixtures.groupLinksSelf();

        assertThat(BitbucketGroupLinksSelfBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLinkIsCopied() {
        final BitbucketLink fixture = CommonCatalogFixtures.link();

        assertThat(BitbucketLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeQueueIsCopied() {
        final BitbucketMergeQueue fixture = CommonCatalogFixtures.mergeQueue();

        assertThat(BitbucketMergeQueueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeQueuePullRequestIsCopied() {
        final BitbucketMergeQueuePullRequest fixture = CommonCatalogFixtures.mergeQueuePullRequest();

        assertThat(BitbucketMergeQueuePullRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeQueueReferenceIsCopied() {
        final BitbucketMergeQueueReference fixture = CommonCatalogFixtures.mergeQueueReference();

        assertThat(BitbucketMergeQueueReferenceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedAccountsIsCopied() {
        final BitbucketPaginatedAccounts fixture = CommonCatalogFixtures.paginatedAccounts();

        assertThat(BitbucketPaginatedAccountsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedChangesetIsCopied() {
        final BitbucketPaginatedChangeset fixture = CommonCatalogFixtures.paginatedChangeset();

        assertThat(BitbucketPaginatedChangesetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedCommitStatusesIsCopied() {
        final BitbucketPaginatedCommitStatuses fixture = CommonCatalogFixtures.paginatedCommitStatuses();

        assertThat(BitbucketPaginatedCommitStatusesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedDefaultReviewerAndTypeIsCopied() {
        final BitbucketPaginatedDefaultReviewerAndType fixture =
                CommonCatalogFixtures.paginatedDefaultReviewerAndType();

        assertThat(BitbucketPaginatedDefaultReviewerAndTypeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedDiffStatsIsCopied() {
        final BitbucketPaginatedDiffStats fixture = CommonCatalogFixtures.paginatedDiffStats();

        assertThat(BitbucketPaginatedDiffStatsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedFileConflictsIsCopied() {
        final BitbucketPaginatedFileConflicts fixture = CommonCatalogFixtures.paginatedFileConflicts();

        assertThat(BitbucketPaginatedFileConflictsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedPullRequestsIsCopied() {
        final BitbucketPaginatedPullRequests fixture = CommonCatalogFixtures.paginatedPullRequests();

        assertThat(BitbucketPaginatedPullRequestsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedRepositoryPermissionsIsCopied() {
        final BitbucketPaginatedRepositoryPermissions fixture = CommonCatalogFixtures.paginatedRepositoryPermissions();

        assertThat(BitbucketPaginatedRepositoryPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedWebhookSubscriptionsIsCopied() {
        final BitbucketPaginatedWebhookSubscriptions fixture = CommonCatalogFixtures.paginatedWebhookSubscriptions();

        assertThat(BitbucketPaginatedWebhookSubscriptionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenParticipantIsCopied() {
        final BitbucketParticipant fixture = CommonCatalogFixtures.participant();

        assertThat(BitbucketParticipantBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineIsCopied() {
        final BitbucketPipeline fixture = CommonCatalogFixtures.pipeline();

        assertThat(BitbucketPipelineBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineCommitTargetIsCopied() {
        final BitbucketPipelineCommitTarget fixture = CommonCatalogFixtures.pipelineCommitTarget();

        assertThat(BitbucketPipelineCommitTargetBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineConfigurationSourceIsCopied() {
        final BitbucketPipelineConfigurationSource fixture = CommonCatalogFixtures.pipelineConfigurationSource();

        assertThat(BitbucketPipelineConfigurationSourceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineErrorIsCopied() {
        final BitbucketPipelineError fixture = CommonCatalogFixtures.pipelineError();

        assertThat(BitbucketPipelineErrorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelinePullRequestTargetIsCopied() {
        final BitbucketPipelinePullRequestTarget fixture = CommonCatalogFixtures.pipelinePullRequestTarget();

        assertThat(BitbucketPipelinePullRequestTargetBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineRefTargetIsCopied() {
        final BitbucketPipelineRefTarget fixture = CommonCatalogFixtures.pipelineRefTarget();

        assertThat(BitbucketPipelineRefTargetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineSelectorIsCopied() {
        final BitbucketPipelineSelector fixture = CommonCatalogFixtures.pipelineSelector();

        assertThat(BitbucketPipelineSelectorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStateCompletedIsCopied() {
        final BitbucketPipelineStateCompleted fixture = CommonCatalogFixtures.pipelineStateCompleted();

        assertThat(BitbucketPipelineStateCompletedBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStateCompletedErrorIsCopied() {
        final BitbucketPipelineStateCompletedError fixture = CommonCatalogFixtures.pipelineStateCompletedError();

        assertThat(BitbucketPipelineStateCompletedErrorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStateCompletedExpiredIsCopied() {
        final BitbucketPipelineStateCompletedExpired fixture = CommonCatalogFixtures.pipelineStateCompletedExpired();

        assertThat(BitbucketPipelineStateCompletedExpiredBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStateCompletedFailedIsCopied() {
        final BitbucketPipelineStateCompletedFailed fixture = CommonCatalogFixtures.pipelineStateCompletedFailed();

        assertThat(BitbucketPipelineStateCompletedFailedBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStateCompletedStoppedIsCopied() {
        final BitbucketPipelineStateCompletedStopped fixture = CommonCatalogFixtures.pipelineStateCompletedStopped();

        assertThat(BitbucketPipelineStateCompletedStoppedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStateCompletedSuccessfulIsCopied() {
        final BitbucketPipelineStateCompletedSuccessful fixture =
                CommonCatalogFixtures.pipelineStateCompletedSuccessful();

        assertThat(BitbucketPipelineStateCompletedSuccessfulBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStateInProgressIsCopied() {
        final BitbucketPipelineStateInProgress fixture = CommonCatalogFixtures.pipelineStateInProgress();

        assertThat(BitbucketPipelineStateInProgressBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStateInProgressPausedIsCopied() {
        final BitbucketPipelineStateInProgressPaused fixture = CommonCatalogFixtures.pipelineStateInProgressPaused();

        assertThat(BitbucketPipelineStateInProgressPausedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStateInProgressRunningIsCopied() {
        final BitbucketPipelineStateInProgressRunning fixture = CommonCatalogFixtures.pipelineStateInProgressRunning();

        assertThat(BitbucketPipelineStateInProgressRunningBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStatePendingIsCopied() {
        final BitbucketPipelineStatePending fixture = CommonCatalogFixtures.pipelineStatePending();

        assertThat(BitbucketPipelineStatePendingBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineTriggerManualIsCopied() {
        final BitbucketPipelineTriggerManual fixture = CommonCatalogFixtures.pipelineTriggerManual();

        assertThat(BitbucketPipelineTriggerManualBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineTriggerPushIsCopied() {
        final BitbucketPipelineTriggerPush fixture = CommonCatalogFixtures.pipelineTriggerPush();

        assertThat(BitbucketPipelineTriggerPushBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineVariableIsCopied() {
        final BitbucketPipelineVariable fixture = CommonCatalogFixtures.pipelineVariable();

        assertThat(BitbucketPipelineVariableBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelinesLinksSectionHrefIsCopied() {
        final BitbucketPipelinesLinksSectionHref fixture = CommonCatalogFixtures.pipelinesLinksSectionHref();

        assertThat(BitbucketPipelinesLinksSectionHrefBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelinesPipelineLinksIsCopied() {
        final BitbucketPipelinesPipelineLinks fixture = CommonCatalogFixtures.pipelinesPipelineLinks();

        assertThat(BitbucketPipelinesPipelineLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIsCopied() {
        final BitbucketProject fixture = CommonCatalogFixtures.project();

        assertThat(BitbucketProjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLinksIsCopied() {
        final BitbucketProjectLinks fixture = CommonCatalogFixtures.projectLinks();

        assertThat(BitbucketProjectLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLinksAvatarIsCopied() {
        final BitbucketProjectLinksAvatar fixture = CommonCatalogFixtures.projectLinksAvatar();

        assertThat(BitbucketProjectLinksAvatarBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectLinksHtmlIsCopied() {
        final BitbucketProjectLinksHtml fixture = CommonCatalogFixtures.projectLinksHtml();

        assertThat(BitbucketProjectLinksHtmlBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestIsCopied() {
        final BitbucketPullRequest fixture = CommonCatalogFixtures.pullRequest();

        assertThat(BitbucketPullRequestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestCommentIsCopied() {
        final BitbucketPullRequestComment fixture = CommonCatalogFixtures.pullRequestComment();

        assertThat(BitbucketPullRequestCommentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestCommentContentIsCopied() {
        final BitbucketPullRequestCommentContent fixture = CommonCatalogFixtures.pullRequestCommentContent();

        assertThat(BitbucketPullRequestCommentContentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestCommentInlineIsCopied() {
        final BitbucketPullRequestCommentInline fixture = CommonCatalogFixtures.pullRequestCommentInline();

        assertThat(BitbucketPullRequestCommentInlineBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestCommentLinksIsCopied() {
        final BitbucketPullRequestCommentLinks fixture = CommonCatalogFixtures.pullRequestCommentLinks();

        assertThat(BitbucketPullRequestCommentLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestCommentLinksCodeIsCopied() {
        final BitbucketPullRequestCommentLinksCode fixture = CommonCatalogFixtures.pullRequestCommentLinksCode();

        assertThat(BitbucketPullRequestCommentLinksCodeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestCommentLinksHtmlIsCopied() {
        final BitbucketPullRequestCommentLinksHtml fixture = CommonCatalogFixtures.pullRequestCommentLinksHtml();

        assertThat(BitbucketPullRequestCommentLinksHtmlBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestCommentLinksSelfIsCopied() {
        final BitbucketPullRequestCommentLinksSelf fixture = CommonCatalogFixtures.pullRequestCommentLinksSelf();

        assertThat(BitbucketPullRequestCommentLinksSelfBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestEndpointIsCopied() {
        final BitbucketPullRequestEndpoint fixture = CommonCatalogFixtures.pullRequestEndpoint();

        assertThat(BitbucketPullRequestEndpointBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestEndpointBranchIsCopied() {
        final BitbucketPullRequestEndpointBranch fixture = CommonCatalogFixtures.pullRequestEndpointBranch();

        assertThat(BitbucketPullRequestEndpointBranchBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestEndpointCommitIsCopied() {
        final BitbucketPullRequestEndpointCommit fixture = CommonCatalogFixtures.pullRequestEndpointCommit();

        assertThat(BitbucketPullRequestEndpointCommitBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestLinksIsCopied() {
        final BitbucketPullRequestLinks fixture = CommonCatalogFixtures.pullRequestLinks();

        assertThat(BitbucketPullRequestLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestLinksActivityIsCopied() {
        final BitbucketPullRequestLinksActivity fixture = CommonCatalogFixtures.pullRequestLinksActivity();

        assertThat(BitbucketPullRequestLinksActivityBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestLinksApproveIsCopied() {
        final BitbucketPullRequestLinksApprove fixture = CommonCatalogFixtures.pullRequestLinksApprove();

        assertThat(BitbucketPullRequestLinksApproveBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestLinksCommentsIsCopied() {
        final BitbucketPullRequestLinksComments fixture = CommonCatalogFixtures.pullRequestLinksComments();

        assertThat(BitbucketPullRequestLinksCommentsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestLinksCommitsIsCopied() {
        final BitbucketPullRequestLinksCommits fixture = CommonCatalogFixtures.pullRequestLinksCommits();

        assertThat(BitbucketPullRequestLinksCommitsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestLinksDeclineIsCopied() {
        final BitbucketPullRequestLinksDecline fixture = CommonCatalogFixtures.pullRequestLinksDecline();

        assertThat(BitbucketPullRequestLinksDeclineBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestLinksDiffIsCopied() {
        final BitbucketPullRequestLinksDiff fixture = CommonCatalogFixtures.pullRequestLinksDiff();

        assertThat(BitbucketPullRequestLinksDiffBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestLinksDiffStatIsCopied() {
        final BitbucketPullRequestLinksDiffStat fixture = CommonCatalogFixtures.pullRequestLinksDiffStat();

        assertThat(BitbucketPullRequestLinksDiffStatBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestLinksHtmlIsCopied() {
        final BitbucketPullRequestLinksHtml fixture = CommonCatalogFixtures.pullRequestLinksHtml();

        assertThat(BitbucketPullRequestLinksHtmlBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestLinksMergeIsCopied() {
        final BitbucketPullRequestLinksMerge fixture = CommonCatalogFixtures.pullRequestLinksMerge();

        assertThat(BitbucketPullRequestLinksMergeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestLinksMergeabilityChecksIsCopied() {
        final BitbucketPullRequestLinksMergeabilityChecks fixture =
                CommonCatalogFixtures.pullRequestLinksMergeabilityChecks();

        assertThat(BitbucketPullRequestLinksMergeabilityChecksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestLinksSelfIsCopied() {
        final BitbucketPullRequestLinksSelf fixture = CommonCatalogFixtures.pullRequestLinksSelf();

        assertThat(BitbucketPullRequestLinksSelfBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestMergeCommitIsCopied() {
        final BitbucketPullRequestMergeCommit fixture = CommonCatalogFixtures.pullRequestMergeCommit();

        assertThat(BitbucketPullRequestMergeCommitBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestRenderedIsCopied() {
        final BitbucketPullRequestRendered fixture = CommonCatalogFixtures.pullRequestRendered();

        assertThat(BitbucketPullRequestRenderedBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestRenderedDescriptionIsCopied() {
        final BitbucketPullRequestRenderedDescription fixture = CommonCatalogFixtures.pullRequestRenderedDescription();

        assertThat(BitbucketPullRequestRenderedDescriptionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestRenderedReasonIsCopied() {
        final BitbucketPullRequestRenderedReason fixture = CommonCatalogFixtures.pullRequestRenderedReason();

        assertThat(BitbucketPullRequestRenderedReasonBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestRenderedTitleIsCopied() {
        final BitbucketPullRequestRenderedTitle fixture = CommonCatalogFixtures.pullRequestRenderedTitle();

        assertThat(BitbucketPullRequestRenderedTitleBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestSummaryIsCopied() {
        final BitbucketPullRequestSummary fixture = CommonCatalogFixtures.pullRequestSummary();

        assertThat(BitbucketPullRequestSummaryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryIsCopied() {
        final BitbucketRepository fixture = CommonCatalogFixtures.repository();

        assertThat(BitbucketRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryLinksIsCopied() {
        final BitbucketRepositoryLinks fixture = CommonCatalogFixtures.repositoryLinks();

        assertThat(BitbucketRepositoryLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryLinksAvatarIsCopied() {
        final BitbucketRepositoryLinksAvatar fixture = CommonCatalogFixtures.repositoryLinksAvatar();

        assertThat(BitbucketRepositoryLinksAvatarBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryLinksCloneIsCopied() {
        final BitbucketRepositoryLinksClone fixture = CommonCatalogFixtures.repositoryLinksClone();

        assertThat(BitbucketRepositoryLinksCloneBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryLinksCommitsIsCopied() {
        final BitbucketRepositoryLinksCommits fixture = CommonCatalogFixtures.repositoryLinksCommits();

        assertThat(BitbucketRepositoryLinksCommitsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryLinksDownloadsIsCopied() {
        final BitbucketRepositoryLinksDownloads fixture = CommonCatalogFixtures.repositoryLinksDownloads();

        assertThat(BitbucketRepositoryLinksDownloadsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryLinksForksIsCopied() {
        final BitbucketRepositoryLinksForks fixture = CommonCatalogFixtures.repositoryLinksForks();

        assertThat(BitbucketRepositoryLinksForksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryLinksHooksIsCopied() {
        final BitbucketRepositoryLinksHooks fixture = CommonCatalogFixtures.repositoryLinksHooks();

        assertThat(BitbucketRepositoryLinksHooksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryLinksHtmlIsCopied() {
        final BitbucketRepositoryLinksHtml fixture = CommonCatalogFixtures.repositoryLinksHtml();

        assertThat(BitbucketRepositoryLinksHtmlBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryLinksPullRequestsIsCopied() {
        final BitbucketRepositoryLinksPullRequests fixture = CommonCatalogFixtures.repositoryLinksPullRequests();

        assertThat(BitbucketRepositoryLinksPullRequestsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryLinksSelfIsCopied() {
        final BitbucketRepositoryLinksSelf fixture = CommonCatalogFixtures.repositoryLinksSelf();

        assertThat(BitbucketRepositoryLinksSelfBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryLinksWatchersIsCopied() {
        final BitbucketRepositoryLinksWatchers fixture = CommonCatalogFixtures.repositoryLinksWatchers();

        assertThat(BitbucketRepositoryLinksWatchersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryPermissionIsCopied() {
        final BitbucketRepositoryPermission fixture = CommonCatalogFixtures.repositoryPermission();

        assertThat(BitbucketRepositoryPermissionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetIsCopied() {
        final BitbucketSnippet fixture = CommonCatalogFixtures.snippet();

        assertThat(BitbucketSnippetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetCommentIsCopied() {
        final BitbucketSnippetComment fixture = CommonCatalogFixtures.snippetComment();

        assertThat(BitbucketSnippetCommentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetCommentContentIsCopied() {
        final BitbucketSnippetCommentContent fixture = CommonCatalogFixtures.snippetCommentContent();

        assertThat(BitbucketSnippetCommentContentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetCommentInlineIsCopied() {
        final BitbucketSnippetCommentInline fixture = CommonCatalogFixtures.snippetCommentInline();

        assertThat(BitbucketSnippetCommentInlineBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetCommentLinksIsCopied() {
        final BitbucketSnippetCommentLinks fixture = CommonCatalogFixtures.snippetCommentLinks();

        assertThat(BitbucketSnippetCommentLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetCommentLinksCodeIsCopied() {
        final BitbucketSnippetCommentLinksCode fixture = CommonCatalogFixtures.snippetCommentLinksCode();

        assertThat(BitbucketSnippetCommentLinksCodeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetCommentLinksHtmlIsCopied() {
        final BitbucketSnippetCommentLinksHtml fixture = CommonCatalogFixtures.snippetCommentLinksHtml();

        assertThat(BitbucketSnippetCommentLinksHtmlBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetCommentLinksSelfIsCopied() {
        final BitbucketSnippetCommentLinksSelf fixture = CommonCatalogFixtures.snippetCommentLinksSelf();

        assertThat(BitbucketSnippetCommentLinksSelfBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetCommitIsCopied() {
        final BitbucketSnippetCommit fixture = CommonCatalogFixtures.snippetCommit();

        assertThat(BitbucketSnippetCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetCommitLinksIsCopied() {
        final BitbucketSnippetCommitLinks fixture = CommonCatalogFixtures.snippetCommitLinks();

        assertThat(BitbucketSnippetCommitLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetCommitLinksDiffIsCopied() {
        final BitbucketSnippetCommitLinksDiff fixture = CommonCatalogFixtures.snippetCommitLinksDiff();

        assertThat(BitbucketSnippetCommitLinksDiffBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetCommitLinksHtmlIsCopied() {
        final BitbucketSnippetCommitLinksHtml fixture = CommonCatalogFixtures.snippetCommitLinksHtml();

        assertThat(BitbucketSnippetCommitLinksHtmlBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetCommitLinksSelfIsCopied() {
        final BitbucketSnippetCommitLinksSelf fixture = CommonCatalogFixtures.snippetCommitLinksSelf();

        assertThat(BitbucketSnippetCommitLinksSelfBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetCommitSummaryIsCopied() {
        final BitbucketSnippetCommitSummary fixture = CommonCatalogFixtures.snippetCommitSummary();

        assertThat(BitbucketSnippetCommitSummaryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetFileIsCopied() {
        final BitbucketSnippetFile fixture = CommonCatalogFixtures.snippetFile();

        assertThat(BitbucketSnippetFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetFileLinksIsCopied() {
        final BitbucketSnippetFileLinks fixture = CommonCatalogFixtures.snippetFileLinks();

        assertThat(BitbucketSnippetFileLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetFileLinksHtmlIsCopied() {
        final BitbucketSnippetFileLinksHtml fixture = CommonCatalogFixtures.snippetFileLinksHtml();

        assertThat(BitbucketSnippetFileLinksHtmlBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetFileLinksSelfIsCopied() {
        final BitbucketSnippetFileLinksSelf fixture = CommonCatalogFixtures.snippetFileLinksSelf();

        assertThat(BitbucketSnippetFileLinksSelfBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTagIsCopied() {
        final BitbucketTag fixture = CommonCatalogFixtures.tag();

        assertThat(BitbucketTagBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTagLinksIsCopied() {
        final BitbucketTagLinks fixture = CommonCatalogFixtures.tagLinks();

        assertThat(BitbucketTagLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTagLinksCommitsIsCopied() {
        final BitbucketTagLinksCommits fixture = CommonCatalogFixtures.tagLinksCommits();

        assertThat(BitbucketTagLinksCommitsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTagLinksHtmlIsCopied() {
        final BitbucketTagLinksHtml fixture = CommonCatalogFixtures.tagLinksHtml();

        assertThat(BitbucketTagLinksHtmlBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTagLinksSelfIsCopied() {
        final BitbucketTagLinksSelf fixture = CommonCatalogFixtures.tagLinksSelf();

        assertThat(BitbucketTagLinksSelfBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamIsCopied() {
        final BitbucketTeam fixture = CommonCatalogFixtures.team();

        assertThat(BitbucketTeamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTeamLinksIsCopied() {
        final BitbucketTeamLinks fixture = CommonCatalogFixtures.teamLinks();

        assertThat(BitbucketTeamLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserIsCopied() {
        final BitbucketUser fixture = CommonCatalogFixtures.user();

        assertThat(BitbucketUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserLinksIsCopied() {
        final BitbucketUserLinks fixture = CommonCatalogFixtures.userLinks();

        assertThat(BitbucketUserLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSubscriptionIsCopied() {
        final BitbucketWebhookSubscription fixture = CommonCatalogFixtures.webhookSubscription();

        assertThat(BitbucketWebhookSubscriptionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhooksSubscriptionLinkIsCopied() {
        final BitbucketWebhooksSubscriptionLink fixture = CommonCatalogFixtures.webhooksSubscriptionLink();

        assertThat(BitbucketWebhooksSubscriptionLinkBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhooksSubscriptionLinksIsCopied() {
        final BitbucketWebhooksSubscriptionLinks fixture = CommonCatalogFixtures.webhooksSubscriptionLinks();

        assertThat(BitbucketWebhooksSubscriptionLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkspaceIsCopied() {
        final BitbucketWorkspace fixture = CommonCatalogFixtures.workspace();

        assertThat(BitbucketWorkspaceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkspaceLinksIsCopied() {
        final BitbucketWorkspaceLinks fixture = CommonCatalogFixtures.workspaceLinks();

        assertThat(BitbucketWorkspaceLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkspaceLinksAvatarIsCopied() {
        final BitbucketWorkspaceLinksAvatar fixture = CommonCatalogFixtures.workspaceLinksAvatar();

        assertThat(BitbucketWorkspaceLinksAvatarBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkspaceLinksHtmlIsCopied() {
        final BitbucketWorkspaceLinksHtml fixture = CommonCatalogFixtures.workspaceLinksHtml();

        assertThat(BitbucketWorkspaceLinksHtmlBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkspaceLinksMembersIsCopied() {
        final BitbucketWorkspaceLinksMembers fixture = CommonCatalogFixtures.workspaceLinksMembers();

        assertThat(BitbucketWorkspaceLinksMembersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkspaceLinksOwnersIsCopied() {
        final BitbucketWorkspaceLinksOwners fixture = CommonCatalogFixtures.workspaceLinksOwners();

        assertThat(BitbucketWorkspaceLinksOwnersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkspaceLinksProjectsIsCopied() {
        final BitbucketWorkspaceLinksProjects fixture = CommonCatalogFixtures.workspaceLinksProjects();

        assertThat(BitbucketWorkspaceLinksProjectsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkspaceLinksRepositoriesIsCopied() {
        final BitbucketWorkspaceLinksRepositories fixture = CommonCatalogFixtures.workspaceLinksRepositories();

        assertThat(BitbucketWorkspaceLinksRepositoriesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkspaceLinksSelfIsCopied() {
        final BitbucketWorkspaceLinksSelf fixture = CommonCatalogFixtures.workspaceLinksSelf();

        assertThat(BitbucketWorkspaceLinksSelfBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkspaceLinksSnippetsIsCopied() {
        final BitbucketWorkspaceLinksSnippets fixture = CommonCatalogFixtures.workspaceLinksSnippets();

        assertThat(BitbucketWorkspaceLinksSnippetsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
