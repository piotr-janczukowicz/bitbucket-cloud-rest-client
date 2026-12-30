package io.github.piotr_janczukowicz.bitbucket.cloud.api;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel.BitbucketBranchingModelBranchTypeKind;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel.BitbucketBranchingModelSettingsBranchTypeKind;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel.BitbucketEffectiveRepoBranchingModelBranchTypeKind;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel.BitbucketProjectBranchingModelBranchTypeKind;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions.BitbucketBranchRestrictionBranchMatchKind;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions.BitbucketBranchRestrictionBranchType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions.BitbucketBranchRestrictionKind;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketBranchMergeStrategy;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitCommentContentMarkup;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitFileAttribute;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitStatusState;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitSummaryMarkup;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketDiffStatStatus;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketFileConflictScenario;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketMergeQueuePullRequestStatus;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketMergeQueuePullRequestType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketMergeQueueReferenceType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketParticipantRole;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketParticipantState;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineRefTargetRefType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineSelectorType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineStateCompletedErrorName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineStateCompletedExpiredName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineStateCompletedFailedName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineStateCompletedName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineStateCompletedStoppedName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineStateCompletedSuccessfulName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineStateInProgressName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineStateInProgressPausedName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineStateInProgressRunningName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineStatePendingName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestCommentContentMarkup;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestEndpointBranchMergeStrategy;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestRenderedDescriptionMarkup;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestRenderedReasonMarkup;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestRenderedTitleMarkup;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestState;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestSummaryMarkup;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepositoryForkPolicy;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepositoryPermissionLevel;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepositoryScm;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetCommentContentMarkup;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetCommitSummaryMarkup;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetScm;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhookSubscriptionEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhookSubscriptionSubjectType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWorkspaceForkingMode;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments.BitbucketDeploymentStateCompletedName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments.BitbucketDeploymentStateCompletedStatusFailedName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments.BitbucketDeploymentStateCompletedStatusStoppedName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments.BitbucketDeploymentStateCompletedStatusSuccessfulName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments.BitbucketDeploymentStateInProgressName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments.BitbucketDeploymentStateUndeployedName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineRunnerStateStatus;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStateCompletedErrorName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStateCompletedExpiredName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStateCompletedFailedName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStateCompletedName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStateCompletedNotRunName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStateCompletedStoppedName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStateCompletedSuccessfulName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStateInProgressName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStatePendingName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStatePendingStageName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStateReadyName;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.projects.BitbucketProjectGroupPermissionLevel;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.projects.BitbucketProjectUserPermissionLevel;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.properties.BitbucketApplicationPropertyAttribute;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketCurrentUserPermissionCheckStatus;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketCurrentUserPermissionCheckType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketCustomOnMergeCheckStatus;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketCustomOnMergeCheckType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketCustomPreMergeCheckStatus;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketCustomPreMergeCheckType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketGetMergeTaskStatusForPullRequestResponseTaskStatus;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketGitMergeabilityCheckReason;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketGitMergeabilityCheckStatus;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketGitMergeabilityCheckType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketMergeQueueCheckStatus;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketMergeQueueCheckType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketPullRequestActivityUpdateState;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketPullRequestCommentTaskContentMarkup;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketPullRequestCommentTaskState;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketPullRequestStateCheckState;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketPullRequestStateCheckStatus;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketPullRequestStateCheckType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketStandardMergeCheckStatus;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketStandardMergeCheckType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.reports.BitbucketReportAnnotationResult;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.reports.BitbucketReportAnnotationSeverity;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.reports.BitbucketReportAnnotationType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.reports.BitbucketReportDataType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.reports.BitbucketReportResult;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.reports.BitbucketReportType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories.BitbucketRepositoryGroupPermissionLevel;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories.BitbucketRepositoryUserPermissionLevel;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks.BitbucketHookEventEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces.BitbucketWorkspaceMembershipPermission;
import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import java.nio.charset.StandardCharsets;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class BitbucketEnumDecodeTest extends BaseMappingTest {

    private static Stream<Arguments> openEnums() {
        return Stream.of(
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel.BitbucketBranchingModelBranchTypeKind",
                        BitbucketBranchingModelBranchTypeKind.class,
                        "\"__unknown__\"",
                        BitbucketBranchingModelBranchTypeKind.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel.BitbucketBranchingModelSettingsBranchTypeKind",
                        BitbucketBranchingModelSettingsBranchTypeKind.class,
                        "\"__unknown__\"",
                        BitbucketBranchingModelSettingsBranchTypeKind.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel.BitbucketEffectiveRepoBranchingModelBranchTypeKind",
                        BitbucketEffectiveRepoBranchingModelBranchTypeKind.class,
                        "\"__unknown__\"",
                        BitbucketEffectiveRepoBranchingModelBranchTypeKind.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel.BitbucketProjectBranchingModelBranchTypeKind",
                        BitbucketProjectBranchingModelBranchTypeKind.class,
                        "\"__unknown__\"",
                        BitbucketProjectBranchingModelBranchTypeKind.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions.BitbucketBranchRestrictionBranchMatchKind",
                        BitbucketBranchRestrictionBranchMatchKind.class,
                        "\"__unknown__\"",
                        BitbucketBranchRestrictionBranchMatchKind.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions.BitbucketBranchRestrictionBranchType",
                        BitbucketBranchRestrictionBranchType.class,
                        "\"__unknown__\"",
                        BitbucketBranchRestrictionBranchType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions.BitbucketBranchRestrictionKind",
                        BitbucketBranchRestrictionKind.class,
                        "\"__unknown__\"",
                        BitbucketBranchRestrictionKind.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketBranchMergeStrategy",
                        BitbucketBranchMergeStrategy.class,
                        "\"__unknown__\"",
                        BitbucketBranchMergeStrategy.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitCommentContentMarkup",
                        BitbucketCommitCommentContentMarkup.class,
                        "\"__unknown__\"",
                        BitbucketCommitCommentContentMarkup.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitFileAttribute",
                        BitbucketCommitFileAttribute.class,
                        "\"__unknown__\"",
                        BitbucketCommitFileAttribute.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitStatusState",
                        BitbucketCommitStatusState.class,
                        "\"__unknown__\"",
                        BitbucketCommitStatusState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitSummaryMarkup",
                        BitbucketCommitSummaryMarkup.class,
                        "\"__unknown__\"",
                        BitbucketCommitSummaryMarkup.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketDiffStatStatus",
                        BitbucketDiffStatStatus.class,
                        "\"__unknown__\"",
                        BitbucketDiffStatStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketFileConflictScenario",
                        BitbucketFileConflictScenario.class,
                        "\"__unknown__\"",
                        BitbucketFileConflictScenario.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketMergeQueuePullRequestStatus",
                        BitbucketMergeQueuePullRequestStatus.class,
                        "\"__unknown__\"",
                        BitbucketMergeQueuePullRequestStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketMergeQueuePullRequestType",
                        BitbucketMergeQueuePullRequestType.class,
                        "\"__unknown__\"",
                        BitbucketMergeQueuePullRequestType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketMergeQueueReferenceType",
                        BitbucketMergeQueueReferenceType.class,
                        "\"__unknown__\"",
                        BitbucketMergeQueueReferenceType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketParticipantRole",
                        BitbucketParticipantRole.class,
                        "\"__unknown__\"",
                        BitbucketParticipantRole.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketParticipantState",
                        BitbucketParticipantState.class,
                        "\"__unknown__\"",
                        BitbucketParticipantState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineRefTargetRefType",
                        BitbucketPipelineRefTargetRefType.class,
                        "\"__unknown__\"",
                        BitbucketPipelineRefTargetRefType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineSelectorType",
                        BitbucketPipelineSelectorType.class,
                        "\"__unknown__\"",
                        BitbucketPipelineSelectorType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineStateCompletedErrorName",
                        BitbucketPipelineStateCompletedErrorName.class,
                        "\"__unknown__\"",
                        BitbucketPipelineStateCompletedErrorName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineStateCompletedExpiredName",
                        BitbucketPipelineStateCompletedExpiredName.class,
                        "\"__unknown__\"",
                        BitbucketPipelineStateCompletedExpiredName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineStateCompletedFailedName",
                        BitbucketPipelineStateCompletedFailedName.class,
                        "\"__unknown__\"",
                        BitbucketPipelineStateCompletedFailedName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineStateCompletedName",
                        BitbucketPipelineStateCompletedName.class,
                        "\"__unknown__\"",
                        BitbucketPipelineStateCompletedName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineStateCompletedStoppedName",
                        BitbucketPipelineStateCompletedStoppedName.class,
                        "\"__unknown__\"",
                        BitbucketPipelineStateCompletedStoppedName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineStateCompletedSuccessfulName",
                        BitbucketPipelineStateCompletedSuccessfulName.class,
                        "\"__unknown__\"",
                        BitbucketPipelineStateCompletedSuccessfulName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineStateInProgressName",
                        BitbucketPipelineStateInProgressName.class,
                        "\"__unknown__\"",
                        BitbucketPipelineStateInProgressName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineStateInProgressPausedName",
                        BitbucketPipelineStateInProgressPausedName.class,
                        "\"__unknown__\"",
                        BitbucketPipelineStateInProgressPausedName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineStateInProgressRunningName",
                        BitbucketPipelineStateInProgressRunningName.class,
                        "\"__unknown__\"",
                        BitbucketPipelineStateInProgressRunningName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineStatePendingName",
                        BitbucketPipelineStatePendingName.class,
                        "\"__unknown__\"",
                        BitbucketPipelineStatePendingName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestCommentContentMarkup",
                        BitbucketPullRequestCommentContentMarkup.class,
                        "\"__unknown__\"",
                        BitbucketPullRequestCommentContentMarkup.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestEndpointBranchMergeStrategy",
                        BitbucketPullRequestEndpointBranchMergeStrategy.class,
                        "\"__unknown__\"",
                        BitbucketPullRequestEndpointBranchMergeStrategy.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestRenderedDescriptionMarkup",
                        BitbucketPullRequestRenderedDescriptionMarkup.class,
                        "\"__unknown__\"",
                        BitbucketPullRequestRenderedDescriptionMarkup.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestRenderedReasonMarkup",
                        BitbucketPullRequestRenderedReasonMarkup.class,
                        "\"__unknown__\"",
                        BitbucketPullRequestRenderedReasonMarkup.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestRenderedTitleMarkup",
                        BitbucketPullRequestRenderedTitleMarkup.class,
                        "\"__unknown__\"",
                        BitbucketPullRequestRenderedTitleMarkup.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestState",
                        BitbucketPullRequestState.class,
                        "\"__unknown__\"",
                        BitbucketPullRequestState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestSummaryMarkup",
                        BitbucketPullRequestSummaryMarkup.class,
                        "\"__unknown__\"",
                        BitbucketPullRequestSummaryMarkup.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepositoryForkPolicy",
                        BitbucketRepositoryForkPolicy.class,
                        "\"__unknown__\"",
                        BitbucketRepositoryForkPolicy.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepositoryPermissionLevel",
                        BitbucketRepositoryPermissionLevel.class,
                        "\"__unknown__\"",
                        BitbucketRepositoryPermissionLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepositoryScm",
                        BitbucketRepositoryScm.class,
                        "\"__unknown__\"",
                        BitbucketRepositoryScm.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetCommentContentMarkup",
                        BitbucketSnippetCommentContentMarkup.class,
                        "\"__unknown__\"",
                        BitbucketSnippetCommentContentMarkup.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetCommitSummaryMarkup",
                        BitbucketSnippetCommitSummaryMarkup.class,
                        "\"__unknown__\"",
                        BitbucketSnippetCommitSummaryMarkup.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetScm",
                        BitbucketSnippetScm.class,
                        "\"__unknown__\"",
                        BitbucketSnippetScm.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhookSubscriptionEvent",
                        BitbucketWebhookSubscriptionEvent.class,
                        "\"__unknown__\"",
                        BitbucketWebhookSubscriptionEvent.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhookSubscriptionSubjectType",
                        BitbucketWebhookSubscriptionSubjectType.class,
                        "\"__unknown__\"",
                        BitbucketWebhookSubscriptionSubjectType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWorkspaceForkingMode",
                        BitbucketWorkspaceForkingMode.class,
                        "\"__unknown__\"",
                        BitbucketWorkspaceForkingMode.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments.BitbucketDeploymentStateCompletedName",
                        BitbucketDeploymentStateCompletedName.class,
                        "\"__unknown__\"",
                        BitbucketDeploymentStateCompletedName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments.BitbucketDeploymentStateCompletedStatusFailedName",
                        BitbucketDeploymentStateCompletedStatusFailedName.class,
                        "\"__unknown__\"",
                        BitbucketDeploymentStateCompletedStatusFailedName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments.BitbucketDeploymentStateCompletedStatusStoppedName",
                        BitbucketDeploymentStateCompletedStatusStoppedName.class,
                        "\"__unknown__\"",
                        BitbucketDeploymentStateCompletedStatusStoppedName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments.BitbucketDeploymentStateCompletedStatusSuccessfulName",
                        BitbucketDeploymentStateCompletedStatusSuccessfulName.class,
                        "\"__unknown__\"",
                        BitbucketDeploymentStateCompletedStatusSuccessfulName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments.BitbucketDeploymentStateInProgressName",
                        BitbucketDeploymentStateInProgressName.class,
                        "\"__unknown__\"",
                        BitbucketDeploymentStateInProgressName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments.BitbucketDeploymentStateUndeployedName",
                        BitbucketDeploymentStateUndeployedName.class,
                        "\"__unknown__\"",
                        BitbucketDeploymentStateUndeployedName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineRunnerStateStatus",
                        BitbucketPipelineRunnerStateStatus.class,
                        "\"__unknown__\"",
                        BitbucketPipelineRunnerStateStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStateCompletedErrorName",
                        BitbucketPipelineStepStateCompletedErrorName.class,
                        "\"__unknown__\"",
                        BitbucketPipelineStepStateCompletedErrorName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStateCompletedExpiredName",
                        BitbucketPipelineStepStateCompletedExpiredName.class,
                        "\"__unknown__\"",
                        BitbucketPipelineStepStateCompletedExpiredName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStateCompletedFailedName",
                        BitbucketPipelineStepStateCompletedFailedName.class,
                        "\"__unknown__\"",
                        BitbucketPipelineStepStateCompletedFailedName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStateCompletedName",
                        BitbucketPipelineStepStateCompletedName.class,
                        "\"__unknown__\"",
                        BitbucketPipelineStepStateCompletedName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStateCompletedNotRunName",
                        BitbucketPipelineStepStateCompletedNotRunName.class,
                        "\"__unknown__\"",
                        BitbucketPipelineStepStateCompletedNotRunName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStateCompletedStoppedName",
                        BitbucketPipelineStepStateCompletedStoppedName.class,
                        "\"__unknown__\"",
                        BitbucketPipelineStepStateCompletedStoppedName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStateCompletedSuccessfulName",
                        BitbucketPipelineStepStateCompletedSuccessfulName.class,
                        "\"__unknown__\"",
                        BitbucketPipelineStepStateCompletedSuccessfulName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStateInProgressName",
                        BitbucketPipelineStepStateInProgressName.class,
                        "\"__unknown__\"",
                        BitbucketPipelineStepStateInProgressName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStatePendingName",
                        BitbucketPipelineStepStatePendingName.class,
                        "\"__unknown__\"",
                        BitbucketPipelineStepStatePendingName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStatePendingStageName",
                        BitbucketPipelineStepStatePendingStageName.class,
                        "\"__unknown__\"",
                        BitbucketPipelineStepStatePendingStageName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelineStepStateReadyName",
                        BitbucketPipelineStepStateReadyName.class,
                        "\"__unknown__\"",
                        BitbucketPipelineStepStateReadyName.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.projects.BitbucketProjectGroupPermissionLevel",
                        BitbucketProjectGroupPermissionLevel.class,
                        "\"__unknown__\"",
                        BitbucketProjectGroupPermissionLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.projects.BitbucketProjectUserPermissionLevel",
                        BitbucketProjectUserPermissionLevel.class,
                        "\"__unknown__\"",
                        BitbucketProjectUserPermissionLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.properties.BitbucketApplicationPropertyAttribute",
                        BitbucketApplicationPropertyAttribute.class,
                        "\"__unknown__\"",
                        BitbucketApplicationPropertyAttribute.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketCurrentUserPermissionCheckStatus",
                        BitbucketCurrentUserPermissionCheckStatus.class,
                        "\"__unknown__\"",
                        BitbucketCurrentUserPermissionCheckStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketCurrentUserPermissionCheckType",
                        BitbucketCurrentUserPermissionCheckType.class,
                        "\"__unknown__\"",
                        BitbucketCurrentUserPermissionCheckType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketCustomOnMergeCheckStatus",
                        BitbucketCustomOnMergeCheckStatus.class,
                        "\"__unknown__\"",
                        BitbucketCustomOnMergeCheckStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketCustomOnMergeCheckType",
                        BitbucketCustomOnMergeCheckType.class,
                        "\"__unknown__\"",
                        BitbucketCustomOnMergeCheckType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketCustomPreMergeCheckStatus",
                        BitbucketCustomPreMergeCheckStatus.class,
                        "\"__unknown__\"",
                        BitbucketCustomPreMergeCheckStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketCustomPreMergeCheckType",
                        BitbucketCustomPreMergeCheckType.class,
                        "\"__unknown__\"",
                        BitbucketCustomPreMergeCheckType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketGetMergeTaskStatusForPullRequestResponseTaskStatus",
                        BitbucketGetMergeTaskStatusForPullRequestResponseTaskStatus.class,
                        "\"__unknown__\"",
                        BitbucketGetMergeTaskStatusForPullRequestResponseTaskStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketGitMergeabilityCheckReason",
                        BitbucketGitMergeabilityCheckReason.class,
                        "\"__unknown__\"",
                        BitbucketGitMergeabilityCheckReason.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketGitMergeabilityCheckStatus",
                        BitbucketGitMergeabilityCheckStatus.class,
                        "\"__unknown__\"",
                        BitbucketGitMergeabilityCheckStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketGitMergeabilityCheckType",
                        BitbucketGitMergeabilityCheckType.class,
                        "\"__unknown__\"",
                        BitbucketGitMergeabilityCheckType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketMergeQueueCheckStatus",
                        BitbucketMergeQueueCheckStatus.class,
                        "\"__unknown__\"",
                        BitbucketMergeQueueCheckStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketMergeQueueCheckType",
                        BitbucketMergeQueueCheckType.class,
                        "\"__unknown__\"",
                        BitbucketMergeQueueCheckType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketPullRequestActivityUpdateState",
                        BitbucketPullRequestActivityUpdateState.class,
                        "\"__unknown__\"",
                        BitbucketPullRequestActivityUpdateState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketPullRequestCommentTaskContentMarkup",
                        BitbucketPullRequestCommentTaskContentMarkup.class,
                        "\"__unknown__\"",
                        BitbucketPullRequestCommentTaskContentMarkup.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketPullRequestCommentTaskState",
                        BitbucketPullRequestCommentTaskState.class,
                        "\"__unknown__\"",
                        BitbucketPullRequestCommentTaskState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketPullRequestStateCheckState",
                        BitbucketPullRequestStateCheckState.class,
                        "\"__unknown__\"",
                        BitbucketPullRequestStateCheckState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketPullRequestStateCheckStatus",
                        BitbucketPullRequestStateCheckStatus.class,
                        "\"__unknown__\"",
                        BitbucketPullRequestStateCheckStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketPullRequestStateCheckType",
                        BitbucketPullRequestStateCheckType.class,
                        "\"__unknown__\"",
                        BitbucketPullRequestStateCheckType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketStandardMergeCheckStatus",
                        BitbucketStandardMergeCheckStatus.class,
                        "\"__unknown__\"",
                        BitbucketStandardMergeCheckStatus.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketStandardMergeCheckType",
                        BitbucketStandardMergeCheckType.class,
                        "\"__unknown__\"",
                        BitbucketStandardMergeCheckType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.reports.BitbucketReportAnnotationResult",
                        BitbucketReportAnnotationResult.class,
                        "\"__unknown__\"",
                        BitbucketReportAnnotationResult.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.reports.BitbucketReportAnnotationSeverity",
                        BitbucketReportAnnotationSeverity.class,
                        "\"__unknown__\"",
                        BitbucketReportAnnotationSeverity.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.reports.BitbucketReportAnnotationType",
                        BitbucketReportAnnotationType.class,
                        "\"__unknown__\"",
                        BitbucketReportAnnotationType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.reports.BitbucketReportDataType",
                        BitbucketReportDataType.class,
                        "\"__unknown__\"",
                        BitbucketReportDataType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.reports.BitbucketReportResult",
                        BitbucketReportResult.class,
                        "\"__unknown__\"",
                        BitbucketReportResult.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.reports.BitbucketReportType",
                        BitbucketReportType.class,
                        "\"__unknown__\"",
                        BitbucketReportType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories.BitbucketRepositoryGroupPermissionLevel",
                        BitbucketRepositoryGroupPermissionLevel.class,
                        "\"__unknown__\"",
                        BitbucketRepositoryGroupPermissionLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories.BitbucketRepositoryUserPermissionLevel",
                        BitbucketRepositoryUserPermissionLevel.class,
                        "\"__unknown__\"",
                        BitbucketRepositoryUserPermissionLevel.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks.BitbucketHookEventEvent",
                        BitbucketHookEventEvent.class,
                        "\"__unknown__\"",
                        BitbucketHookEventEvent.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces.BitbucketWorkspaceMembershipPermission",
                        BitbucketWorkspaceMembershipPermission.class,
                        "\"__unknown__\"",
                        BitbucketWorkspaceMembershipPermission.UNRECOGNIZED));
    }

    @MethodSource("openEnums")
    @ParameterizedTest(name = "{0}")
    void decode_shouldReturnUnrecognized_whenTheValueIsUnknown(
            final String name, final Class<?> type, final String json, final Object unrecognized) {
        final Object decoded = codec().decode(json.getBytes(StandardCharsets.UTF_8), type);

        assertThat(decoded).isEqualTo(unrecognized);
    }
}
