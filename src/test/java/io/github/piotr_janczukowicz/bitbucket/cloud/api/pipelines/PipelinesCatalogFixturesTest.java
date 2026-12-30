package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PipelinesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreateDeploymentVariablePayloadIsCopied() {
        final BitbucketCreateDeploymentVariablePayload fixture =
                PipelinesCatalogFixtures.createDeploymentVariablePayload();

        assertThat(BitbucketCreateDeploymentVariablePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreatePipelineForRepositoryFilterIsCopied() {
        final BitbucketCreatePipelineForRepositoryFilter fixture =
                PipelinesCatalogFixtures.createPipelineForRepositoryFilter();

        assertThat(BitbucketCreatePipelineForRepositoryFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreatePipelineForRepositoryPayloadIsCopied() {
        final BitbucketCreatePipelineForRepositoryPayload fixture =
                PipelinesCatalogFixtures.createPipelineForRepositoryPayload();

        assertThat(BitbucketCreatePipelineForRepositoryPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreatePipelineVariableForTeamPayloadIsCopied() {
        final BitbucketCreatePipelineVariableForTeamPayload fixture =
                PipelinesCatalogFixtures.createPipelineVariableForTeamPayload();

        assertThat(BitbucketCreatePipelineVariableForTeamPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreatePipelineVariableForUserPayloadIsCopied() {
        final BitbucketCreatePipelineVariableForUserPayload fixture =
                PipelinesCatalogFixtures.createPipelineVariableForUserPayload();

        assertThat(BitbucketCreatePipelineVariableForUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreatePipelineVariableForWorkspacePayloadIsCopied() {
        final BitbucketCreatePipelineVariableForWorkspacePayload fixture =
                PipelinesCatalogFixtures.createPipelineVariableForWorkspacePayload();

        assertThat(BitbucketCreatePipelineVariableForWorkspacePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepositoryPipelineKnownHostPayloadIsCopied() {
        final BitbucketCreateRepositoryPipelineKnownHostPayload fixture =
                PipelinesCatalogFixtures.createRepositoryPipelineKnownHostPayload();

        assertThat(BitbucketCreateRepositoryPipelineKnownHostPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepositoryPipelineSchedulePayloadIsCopied() {
        final BitbucketCreateRepositoryPipelineSchedulePayload fixture =
                PipelinesCatalogFixtures.createRepositoryPipelineSchedulePayload();

        assertThat(BitbucketCreateRepositoryPipelineSchedulePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepositoryPipelineScheduleTargetIsCopied() {
        final BitbucketCreateRepositoryPipelineScheduleTarget fixture =
                PipelinesCatalogFixtures.createRepositoryPipelineScheduleTarget();

        assertThat(BitbucketCreateRepositoryPipelineScheduleTargetBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepositoryPipelineVariablePayloadIsCopied() {
        final BitbucketCreateRepositoryPipelineVariablePayload fixture =
                PipelinesCatalogFixtures.createRepositoryPipelineVariablePayload();

        assertThat(BitbucketCreateRepositoryPipelineVariablePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepositoryRunnerPayloadIsCopied() {
        final BitbucketCreateRepositoryRunnerPayload fixture = PipelinesCatalogFixtures.createRepositoryRunnerPayload();

        assertThat(BitbucketCreateRepositoryRunnerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateWorkspaceRunnerPayloadIsCopied() {
        final BitbucketCreateWorkspaceRunnerPayload fixture = PipelinesCatalogFixtures.createWorkspaceRunnerPayload();

        assertThat(BitbucketCreateWorkspaceRunnerPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteRepositoryPipelineCachesFilterIsCopied() {
        final BitbucketDeleteRepositoryPipelineCachesFilter fixture =
                PipelinesCatalogFixtures.deleteRepositoryPipelineCachesFilter();

        assertThat(BitbucketDeleteRepositoryPipelineCachesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentVariableIsCopied() {
        final BitbucketDeploymentVariable fixture = PipelinesCatalogFixtures.deploymentVariable();

        assertThat(BitbucketDeploymentVariableBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetOidcConfigurationResponseIsCopied() {
        final BitbucketGetOidcConfigurationResponse fixture = PipelinesCatalogFixtures.getOidcConfigurationResponse();

        assertThat(BitbucketGetOidcConfigurationResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetOidcKeysResponseIsCopied() {
        final BitbucketGetOidcKeysResponse fixture = PipelinesCatalogFixtures.getOidcKeysResponse();

        assertThat(BitbucketGetOidcKeysResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetOidcKeysResponseKeyIsCopied() {
        final BitbucketGetOidcKeysResponseKey fixture = PipelinesCatalogFixtures.getOidcKeysResponseKey();

        assertThat(BitbucketGetOidcKeysResponseKeyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListPipelinesForRepositoryFilterIsCopied() {
        final BitbucketListPipelinesForRepositoryFilter fixture =
                PipelinesCatalogFixtures.listPipelinesForRepositoryFilter();

        assertThat(BitbucketListPipelinesForRepositoryFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedDeploymentVariablesIsCopied() {
        final BitbucketPaginatedDeploymentVariables fixture = PipelinesCatalogFixtures.paginatedDeploymentVariables();

        assertThat(BitbucketPaginatedDeploymentVariablesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedPipelineCachesIsCopied() {
        final BitbucketPaginatedPipelineCaches fixture = PipelinesCatalogFixtures.paginatedPipelineCaches();

        assertThat(BitbucketPaginatedPipelineCachesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedPipelineKnownHostsIsCopied() {
        final BitbucketPaginatedPipelineKnownHosts fixture = PipelinesCatalogFixtures.paginatedPipelineKnownHosts();

        assertThat(BitbucketPaginatedPipelineKnownHostsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedPipelineRunnersIsCopied() {
        final BitbucketPaginatedPipelineRunners fixture = PipelinesCatalogFixtures.paginatedPipelineRunners();

        assertThat(BitbucketPaginatedPipelineRunnersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedPipelineScheduleExecutionsIsCopied() {
        final BitbucketPaginatedPipelineScheduleExecutions fixture =
                PipelinesCatalogFixtures.paginatedPipelineScheduleExecutions();

        assertThat(BitbucketPaginatedPipelineScheduleExecutionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedPipelineSchedulesIsCopied() {
        final BitbucketPaginatedPipelineSchedules fixture = PipelinesCatalogFixtures.paginatedPipelineSchedules();

        assertThat(BitbucketPaginatedPipelineSchedulesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedPipelineStepsIsCopied() {
        final BitbucketPaginatedPipelineSteps fixture = PipelinesCatalogFixtures.paginatedPipelineSteps();

        assertThat(BitbucketPaginatedPipelineStepsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedPipelineVariablesIsCopied() {
        final BitbucketPaginatedPipelineVariables fixture = PipelinesCatalogFixtures.paginatedPipelineVariables();

        assertThat(BitbucketPaginatedPipelineVariablesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedPipelinesIsCopied() {
        final BitbucketPaginatedPipelines fixture = PipelinesCatalogFixtures.paginatedPipelines();

        assertThat(BitbucketPaginatedPipelinesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineBuildNumberIsCopied() {
        final BitbucketPipelineBuildNumber fixture = PipelinesCatalogFixtures.pipelineBuildNumber();

        assertThat(BitbucketPipelineBuildNumberBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineCacheIsCopied() {
        final BitbucketPipelineCache fixture = PipelinesCatalogFixtures.pipelineCache();

        assertThat(BitbucketPipelineCacheBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineCacheContentUriIsCopied() {
        final BitbucketPipelineCacheContentUri fixture = PipelinesCatalogFixtures.pipelineCacheContentUri();

        assertThat(BitbucketPipelineCacheContentUriBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineCommandIsCopied() {
        final BitbucketPipelineCommand fixture = PipelinesCatalogFixtures.pipelineCommand();

        assertThat(BitbucketPipelineCommandBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineImageIsCopied() {
        final BitbucketPipelineImage fixture = PipelinesCatalogFixtures.pipelineImage();

        assertThat(BitbucketPipelineImageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineKnownHostIsCopied() {
        final BitbucketPipelineKnownHost fixture = PipelinesCatalogFixtures.pipelineKnownHost();

        assertThat(BitbucketPipelineKnownHostBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineRunnerIsCopied() {
        final BitbucketPipelineRunner fixture = PipelinesCatalogFixtures.pipelineRunner();

        assertThat(BitbucketPipelineRunnerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineRunnerOauthClientIsCopied() {
        final BitbucketPipelineRunnerOauthClient fixture = PipelinesCatalogFixtures.pipelineRunnerOauthClient();

        assertThat(BitbucketPipelineRunnerOauthClientBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineRunnerStateIsCopied() {
        final BitbucketPipelineRunnerState fixture = PipelinesCatalogFixtures.pipelineRunnerState();

        assertThat(BitbucketPipelineRunnerStateBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineRunnerVersionIsCopied() {
        final BitbucketPipelineRunnerVersion fixture = PipelinesCatalogFixtures.pipelineRunnerVersion();

        assertThat(BitbucketPipelineRunnerVersionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineScheduleIsCopied() {
        final BitbucketPipelineSchedule fixture = PipelinesCatalogFixtures.pipelineSchedule();

        assertThat(BitbucketPipelineScheduleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineScheduleExecutionErroredIsCopied() {
        final BitbucketPipelineScheduleExecutionErrored fixture =
                PipelinesCatalogFixtures.pipelineScheduleExecutionErrored();

        assertThat(BitbucketPipelineScheduleExecutionErroredBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineScheduleExecutionExecutedIsCopied() {
        final BitbucketPipelineScheduleExecutionExecuted fixture =
                PipelinesCatalogFixtures.pipelineScheduleExecutionExecuted();

        assertThat(BitbucketPipelineScheduleExecutionExecutedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineSshKeyPairIsCopied() {
        final BitbucketPipelineSshKeyPair fixture = PipelinesCatalogFixtures.pipelineSshKeyPair();

        assertThat(BitbucketPipelineSshKeyPairBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineSshPublicKeyIsCopied() {
        final BitbucketPipelineSshPublicKey fixture = PipelinesCatalogFixtures.pipelineSshPublicKey();

        assertThat(BitbucketPipelineSshPublicKeyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStepIsCopied() {
        final BitbucketPipelineStep fixture = PipelinesCatalogFixtures.pipelineStep();

        assertThat(BitbucketPipelineStepBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStepErrorIsCopied() {
        final BitbucketPipelineStepError fixture = PipelinesCatalogFixtures.pipelineStepError();

        assertThat(BitbucketPipelineStepErrorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStepStateCompletedIsCopied() {
        final BitbucketPipelineStepStateCompleted fixture = PipelinesCatalogFixtures.pipelineStepStateCompleted();

        assertThat(BitbucketPipelineStepStateCompletedBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStepStateCompletedErrorIsCopied() {
        final BitbucketPipelineStepStateCompletedError fixture =
                PipelinesCatalogFixtures.pipelineStepStateCompletedError();

        assertThat(BitbucketPipelineStepStateCompletedErrorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStepStateCompletedExpiredIsCopied() {
        final BitbucketPipelineStepStateCompletedExpired fixture =
                PipelinesCatalogFixtures.pipelineStepStateCompletedExpired();

        assertThat(BitbucketPipelineStepStateCompletedExpiredBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStepStateCompletedFailedIsCopied() {
        final BitbucketPipelineStepStateCompletedFailed fixture =
                PipelinesCatalogFixtures.pipelineStepStateCompletedFailed();

        assertThat(BitbucketPipelineStepStateCompletedFailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStepStateCompletedNotRunIsCopied() {
        final BitbucketPipelineStepStateCompletedNotRun fixture =
                PipelinesCatalogFixtures.pipelineStepStateCompletedNotRun();

        assertThat(BitbucketPipelineStepStateCompletedNotRunBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStepStateCompletedStoppedIsCopied() {
        final BitbucketPipelineStepStateCompletedStopped fixture =
                PipelinesCatalogFixtures.pipelineStepStateCompletedStopped();

        assertThat(BitbucketPipelineStepStateCompletedStoppedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStepStateCompletedSuccessfulIsCopied() {
        final BitbucketPipelineStepStateCompletedSuccessful fixture =
                PipelinesCatalogFixtures.pipelineStepStateCompletedSuccessful();

        assertThat(BitbucketPipelineStepStateCompletedSuccessfulBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStepStateInProgressIsCopied() {
        final BitbucketPipelineStepStateInProgress fixture = PipelinesCatalogFixtures.pipelineStepStateInProgress();

        assertThat(BitbucketPipelineStepStateInProgressBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStepStatePendingIsCopied() {
        final BitbucketPipelineStepStatePending fixture = PipelinesCatalogFixtures.pipelineStepStatePending();

        assertThat(BitbucketPipelineStepStatePendingBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStepStatePendingStageIsCopied() {
        final BitbucketPipelineStepStatePendingStage fixture = PipelinesCatalogFixtures.pipelineStepStatePendingStage();

        assertThat(BitbucketPipelineStepStatePendingStageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelineStepStateReadyIsCopied() {
        final BitbucketPipelineStepStateReady fixture = PipelinesCatalogFixtures.pipelineStepStateReady();

        assertThat(BitbucketPipelineStepStateReadyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPipelinesConfigIsCopied() {
        final BitbucketPipelinesConfig fixture = PipelinesCatalogFixtures.pipelinesConfig();

        assertThat(BitbucketPipelinesConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateDeploymentVariablePayloadIsCopied() {
        final BitbucketUpdateDeploymentVariablePayload fixture =
                PipelinesCatalogFixtures.updateDeploymentVariablePayload();

        assertThat(BitbucketUpdateDeploymentVariablePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePipelineVariableForTeamPayloadIsCopied() {
        final BitbucketUpdatePipelineVariableForTeamPayload fixture =
                PipelinesCatalogFixtures.updatePipelineVariableForTeamPayload();

        assertThat(BitbucketUpdatePipelineVariableForTeamPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePipelineVariableForUserPayloadIsCopied() {
        final BitbucketUpdatePipelineVariableForUserPayload fixture =
                PipelinesCatalogFixtures.updatePipelineVariableForUserPayload();

        assertThat(BitbucketUpdatePipelineVariableForUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePipelineVariableForWorkspacePayloadIsCopied() {
        final BitbucketUpdatePipelineVariableForWorkspacePayload fixture =
                PipelinesCatalogFixtures.updatePipelineVariableForWorkspacePayload();

        assertThat(BitbucketUpdatePipelineVariableForWorkspacePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryBuildNumberPayloadIsCopied() {
        final BitbucketUpdateRepositoryBuildNumberPayload fixture =
                PipelinesCatalogFixtures.updateRepositoryBuildNumberPayload();

        assertThat(BitbucketUpdateRepositoryBuildNumberPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryPipelineConfigPayloadIsCopied() {
        final BitbucketUpdateRepositoryPipelineConfigPayload fixture =
                PipelinesCatalogFixtures.updateRepositoryPipelineConfigPayload();

        assertThat(BitbucketUpdateRepositoryPipelineConfigPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryPipelineKeyPairPayloadIsCopied() {
        final BitbucketUpdateRepositoryPipelineKeyPairPayload fixture =
                PipelinesCatalogFixtures.updateRepositoryPipelineKeyPairPayload();

        assertThat(BitbucketUpdateRepositoryPipelineKeyPairPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryPipelineKnownHostPayloadIsCopied() {
        final BitbucketUpdateRepositoryPipelineKnownHostPayload fixture =
                PipelinesCatalogFixtures.updateRepositoryPipelineKnownHostPayload();

        assertThat(BitbucketUpdateRepositoryPipelineKnownHostPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryPipelineSchedulePayloadIsCopied() {
        final BitbucketUpdateRepositoryPipelineSchedulePayload fixture =
                PipelinesCatalogFixtures.updateRepositoryPipelineSchedulePayload();

        assertThat(BitbucketUpdateRepositoryPipelineSchedulePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryPipelineVariablePayloadIsCopied() {
        final BitbucketUpdateRepositoryPipelineVariablePayload fixture =
                PipelinesCatalogFixtures.updateRepositoryPipelineVariablePayload();

        assertThat(BitbucketUpdateRepositoryPipelineVariablePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryRunnerPayloadIsCopied() {
        final BitbucketUpdateRepositoryRunnerPayload fixture = PipelinesCatalogFixtures.updateRepositoryRunnerPayload();

        assertThat(BitbucketUpdateRepositoryRunnerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateWorkspaceRunnerPayloadIsCopied() {
        final BitbucketUpdateWorkspaceRunnerPayload fixture = PipelinesCatalogFixtures.updateWorkspaceRunnerPayload();

        assertThat(BitbucketUpdateWorkspaceRunnerPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
