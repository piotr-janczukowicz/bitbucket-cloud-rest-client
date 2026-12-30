package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class PipelinesCatalogFixtures {

    private PipelinesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketCreateDeploymentVariablePayload createDeploymentVariablePayload() {
        return BitbucketCreateDeploymentVariablePayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .key("key")
                .value("value")
                .secured(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCreatePipelineForRepositoryFilter createPipelineForRepositoryFilter() {
        return BitbucketCreatePipelineForRepositoryFilterBuilder.builder()
                .mergeDefaults(true)
                .targetBranchToCreate("target_branch_to_create")
                .build();
    }

    public static BitbucketCreatePipelineForRepositoryPayload createPipelineForRepositoryPayload() {
        return BitbucketCreatePipelineForRepositoryPayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .buildNumber(1)
                .creator(CommonCatalogFixtures.account())
                .repository(CommonCatalogFixtures.repository())
                .target(CommonCatalogFixtures.pipelineRefTarget())
                .trigger(CommonCatalogFixtures.pipelineTriggerPush())
                .state(CommonCatalogFixtures.pipelineStatePending())
                .variables(List.of(CommonCatalogFixtures.pipelineVariable()))
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .completedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .buildSecondsUsed(1)
                .configurationSources(List.of(CommonCatalogFixtures.pipelineConfigurationSource()))
                .links(CommonCatalogFixtures.pipelinesPipelineLinks())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCreatePipelineVariableForTeamPayload createPipelineVariableForTeamPayload() {
        return BitbucketCreatePipelineVariableForTeamPayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .key("key")
                .value("value")
                .secured(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCreatePipelineVariableForUserPayload createPipelineVariableForUserPayload() {
        return BitbucketCreatePipelineVariableForUserPayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .key("key")
                .value("value")
                .secured(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCreatePipelineVariableForWorkspacePayload createPipelineVariableForWorkspacePayload() {
        return BitbucketCreatePipelineVariableForWorkspacePayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .key("key")
                .value("value")
                .secured(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCreateRepositoryPipelineKnownHostPayload createRepositoryPipelineKnownHostPayload() {
        return BitbucketCreateRepositoryPipelineKnownHostPayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .hostname("hostname")
                .publicKey(pipelineSshPublicKey())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCreateRepositoryPipelineSchedulePayload createRepositoryPipelineSchedulePayload() {
        return BitbucketCreateRepositoryPipelineSchedulePayloadBuilder.builder()
                .type("type")
                .target(createRepositoryPipelineScheduleTarget())
                .enabled(true)
                .cronPattern("cron_pattern")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCreateRepositoryPipelineScheduleTarget createRepositoryPipelineScheduleTarget() {
        return BitbucketCreateRepositoryPipelineScheduleTargetBuilder.builder()
                .type(BitbucketCreateRepositoryPipelineScheduleTargetType.PIPELINE_REF_TARGET)
                .selector(CommonCatalogFixtures.pipelineSelector())
                .refName("ref_name")
                .refType(BitbucketCreateRepositoryPipelineScheduleTargetRefType.BRANCH)
                .build();
    }

    public static BitbucketCreateRepositoryPipelineVariablePayload createRepositoryPipelineVariablePayload() {
        return BitbucketCreateRepositoryPipelineVariablePayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .key("key")
                .value("value")
                .secured(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCreateRepositoryRunnerPayload createRepositoryRunnerPayload() {
        return BitbucketCreateRepositoryRunnerPayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .name("name")
                .labels(List.of("label"))
                .state(pipelineRunnerState())
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .oauthClient(pipelineRunnerOauthClient())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCreateWorkspaceRunnerPayload createWorkspaceRunnerPayload() {
        return BitbucketCreateWorkspaceRunnerPayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .name("name")
                .labels(List.of("label"))
                .state(pipelineRunnerState())
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .oauthClient(pipelineRunnerOauthClient())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketDeleteRepositoryPipelineCachesFilter deleteRepositoryPipelineCachesFilter() {
        return BitbucketDeleteRepositoryPipelineCachesFilterBuilder.builder()
                .name("name")
                .build();
    }

    public static BitbucketDeploymentVariable deploymentVariable() {
        return BitbucketDeploymentVariableBuilder.builder()
                .type("type")
                .uuid("uuid")
                .key("key")
                .value("value")
                .secured(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketGetOidcConfigurationResponse getOidcConfigurationResponse() {
        return BitbucketGetOidcConfigurationResponseBuilder.builder()
                .issuer("issuer")
                .jwksUri("jwks_uri")
                .responseTypesSupported(List.of("response_types_supported"))
                .subjectTypesSupported(List.of("subject_types_supported"))
                .idTokenSigningAlgValuesSupported(List.of("id_token_signing_alg_values_supported"))
                .claimsSupported(List.of("claims_supported"))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketGetOidcKeysResponse getOidcKeysResponse() {
        return BitbucketGetOidcKeysResponseBuilder.builder()
                .keys(List.of(getOidcKeysResponseKey()))
                .build();
    }

    public static BitbucketGetOidcKeysResponseKey getOidcKeysResponseKey() {
        return BitbucketGetOidcKeysResponseKeyBuilder.builder()
                .kty("kty")
                .kid("kid")
                .use("use")
                .alg("alg")
                .n("n")
                .e("e")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketListPipelinesForRepositoryFilter listPipelinesForRepositoryFilter() {
        return BitbucketListPipelinesForRepositoryFilterBuilder.builder()
                .creatorUuid("creator.uuid")
                .targetRefType(BitbucketListPipelinesForRepositoryTargetRefType.BRANCH)
                .targetRefName("target.ref_name")
                .targetBranch("target.branch")
                .targetCommitHash("target.commit.hash")
                .targetSelectorPattern("target.selector.pattern")
                .targetSelectorType(BitbucketListPipelinesForRepositoryTargetSelectorType.BRANCH)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .triggerType(BitbucketListPipelinesForRepositoryTriggerType.PUSH)
                .status(BitbucketListPipelinesForRepositoryStatus.PARSING)
                .sort(BitbucketListPipelinesForRepositorySort.CREATOR_UUID)
                .page(1)
                .build();
    }

    public static BitbucketPaginatedDeploymentVariables paginatedDeploymentVariables() {
        return BitbucketPaginatedDeploymentVariablesBuilder.builder()
                .page(1)
                .values(List.of(deploymentVariable()))
                .size(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .build();
    }

    public static BitbucketPaginatedPipelineCaches paginatedPipelineCaches() {
        return BitbucketPaginatedPipelineCachesBuilder.builder()
                .page(1)
                .values(List.of(pipelineCache()))
                .size(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .build();
    }

    public static BitbucketPaginatedPipelineKnownHosts paginatedPipelineKnownHosts() {
        return BitbucketPaginatedPipelineKnownHostsBuilder.builder()
                .page(1)
                .values(List.of(pipelineKnownHost()))
                .size(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .build();
    }

    public static BitbucketPaginatedPipelineRunners paginatedPipelineRunners() {
        return BitbucketPaginatedPipelineRunnersBuilder.builder()
                .page(1)
                .values(List.of(pipelineRunner()))
                .size(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .build();
    }

    public static BitbucketPaginatedPipelineScheduleExecutions paginatedPipelineScheduleExecutions() {
        return BitbucketPaginatedPipelineScheduleExecutionsBuilder.builder()
                .page(1)
                .values(List.of(pipelineScheduleExecutionExecuted()))
                .size(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .build();
    }

    public static BitbucketPaginatedPipelineSchedules paginatedPipelineSchedules() {
        return BitbucketPaginatedPipelineSchedulesBuilder.builder()
                .page(1)
                .values(List.of(pipelineSchedule()))
                .size(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .build();
    }

    public static BitbucketPaginatedPipelineSteps paginatedPipelineSteps() {
        return BitbucketPaginatedPipelineStepsBuilder.builder()
                .page(1)
                .values(List.of(pipelineStep()))
                .size(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .build();
    }

    public static BitbucketPaginatedPipelineVariables paginatedPipelineVariables() {
        return BitbucketPaginatedPipelineVariablesBuilder.builder()
                .page(1)
                .values(List.of(CommonCatalogFixtures.pipelineVariable()))
                .size(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .build();
    }

    public static BitbucketPaginatedPipelines paginatedPipelines() {
        return BitbucketPaginatedPipelinesBuilder.builder()
                .page(1)
                .values(List.of(CommonCatalogFixtures.pipeline()))
                .size(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .build();
    }

    public static BitbucketPipelineBuildNumber pipelineBuildNumber() {
        return BitbucketPipelineBuildNumberBuilder.builder()
                .type("type")
                .next(1)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineCache pipelineCache() {
        return BitbucketPipelineCacheBuilder.builder()
                .type("type")
                .uuid("uuid")
                .pipelineUuid("pipeline_uuid")
                .stepUuid("step_uuid")
                .name("name")
                .keyHash("key_hash")
                .path("path")
                .fileSizeBytes(3_000_000_000L)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineCacheContentUri pipelineCacheContentUri() {
        return BitbucketPipelineCacheContentUriBuilder.builder().uri("uri").build();
    }

    public static BitbucketPipelineCommand pipelineCommand() {
        return BitbucketPipelineCommandBuilder.builder()
                .name("name")
                .command("command")
                .build();
    }

    public static BitbucketPipelineImage pipelineImage() {
        return BitbucketPipelineImageBuilder.builder()
                .name("name")
                .username("username")
                .password("password")
                .email("email")
                .build();
    }

    public static BitbucketPipelineKnownHost pipelineKnownHost() {
        return BitbucketPipelineKnownHostBuilder.builder()
                .type("type")
                .uuid("uuid")
                .hostname("hostname")
                .publicKey(pipelineSshPublicKey())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineRunner pipelineRunner() {
        return BitbucketPipelineRunnerBuilder.builder()
                .type("type")
                .uuid("uuid")
                .name("name")
                .labels(List.of("label"))
                .state(pipelineRunnerState())
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .oauthClient(pipelineRunnerOauthClient())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineRunnerOauthClient pipelineRunnerOauthClient() {
        return BitbucketPipelineRunnerOauthClientBuilder.builder()
                .type("type")
                .id("id")
                .secret("secret")
                .tokenEndpoint("token_endpoint")
                .audience("audience")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineRunnerState pipelineRunnerState() {
        return BitbucketPipelineRunnerStateBuilder.builder()
                .type("type")
                .status(BitbucketPipelineRunnerStateStatus.UNREGISTERED)
                .version(pipelineRunnerVersion())
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .cordoned(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineRunnerVersion pipelineRunnerVersion() {
        return BitbucketPipelineRunnerVersionBuilder.builder()
                .type("type")
                .version("version")
                .current("current")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineSchedule pipelineSchedule() {
        return BitbucketPipelineScheduleBuilder.builder()
                .type("type")
                .uuid("uuid")
                .enabled(true)
                .target(CommonCatalogFixtures.pipelineRefTarget())
                .cronPattern("cron_pattern")
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineScheduleExecutionErrored pipelineScheduleExecutionErrored() {
        return BitbucketPipelineScheduleExecutionErroredBuilder.builder()
                .type("pipeline_schedule_execution_errored")
                .error(CommonCatalogFixtures.pipelineError())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineScheduleExecutionExecuted pipelineScheduleExecutionExecuted() {
        return BitbucketPipelineScheduleExecutionExecutedBuilder.builder()
                .type("pipeline_schedule_execution_executed")
                .pipeline(CommonCatalogFixtures.pipeline())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineSshKeyPair pipelineSshKeyPair() {
        return BitbucketPipelineSshKeyPairBuilder.builder()
                .type("type")
                .privateKey("private_key")
                .publicKey("public_key")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineSshPublicKey pipelineSshPublicKey() {
        return BitbucketPipelineSshPublicKeyBuilder.builder()
                .type("type")
                .keyType("key_type")
                .key("key")
                .md5Fingerprint("md5_fingerprint")
                .sha256Fingerprint("sha256_fingerprint")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStep pipelineStep() {
        return BitbucketPipelineStepBuilder.builder()
                .type("type")
                .uuid("uuid")
                .startedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .completedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .state(pipelineStepStatePending())
                .image(pipelineImage())
                .setupCommands(List.of(pipelineCommand()))
                .scriptCommands(List.of(pipelineCommand()))
                .name("name")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStepError pipelineStepError() {
        return BitbucketPipelineStepErrorBuilder.builder()
                .type("type")
                .key("key")
                .message("message")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStepStateCompleted pipelineStepStateCompleted() {
        return BitbucketPipelineStepStateCompletedBuilder.builder()
                .type("pipeline_step_state_completed")
                .name(BitbucketPipelineStepStateCompletedName.COMPLETED)
                .result(pipelineStepStateCompletedError())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStepStateCompletedError pipelineStepStateCompletedError() {
        return BitbucketPipelineStepStateCompletedErrorBuilder.builder()
                .type("pipeline_step_state_completed_error")
                .name(BitbucketPipelineStepStateCompletedErrorName.ERROR)
                .error(pipelineStepError())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStepStateCompletedExpired pipelineStepStateCompletedExpired() {
        return BitbucketPipelineStepStateCompletedExpiredBuilder.builder()
                .type("pipeline_step_state_completed_expired")
                .name(BitbucketPipelineStepStateCompletedExpiredName.EXPIRED)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStepStateCompletedFailed pipelineStepStateCompletedFailed() {
        return BitbucketPipelineStepStateCompletedFailedBuilder.builder()
                .type("pipeline_step_state_completed_failed")
                .name(BitbucketPipelineStepStateCompletedFailedName.FAILED)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStepStateCompletedNotRun pipelineStepStateCompletedNotRun() {
        return BitbucketPipelineStepStateCompletedNotRunBuilder.builder()
                .type("pipeline_step_state_completed_not_run")
                .name(BitbucketPipelineStepStateCompletedNotRunName.NOT_RUN)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStepStateCompletedStopped pipelineStepStateCompletedStopped() {
        return BitbucketPipelineStepStateCompletedStoppedBuilder.builder()
                .type("pipeline_step_state_completed_stopped")
                .name(BitbucketPipelineStepStateCompletedStoppedName.STOPPED)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStepStateCompletedSuccessful pipelineStepStateCompletedSuccessful() {
        return BitbucketPipelineStepStateCompletedSuccessfulBuilder.builder()
                .type("pipeline_step_state_completed_successful")
                .name(BitbucketPipelineStepStateCompletedSuccessfulName.SUCCESSFUL)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStepStateInProgress pipelineStepStateInProgress() {
        return BitbucketPipelineStepStateInProgressBuilder.builder()
                .type("pipeline_step_state_in_progress")
                .name(BitbucketPipelineStepStateInProgressName.IN_PROGRESS)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStepStatePending pipelineStepStatePending() {
        return BitbucketPipelineStepStatePendingBuilder.builder()
                .type("pipeline_step_state_pending")
                .name(BitbucketPipelineStepStatePendingName.PENDING)
                .stage(pipelineStepStatePendingStage())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStepStatePendingStage pipelineStepStatePendingStage() {
        return BitbucketPipelineStepStatePendingStageBuilder.builder()
                .name(BitbucketPipelineStepStatePendingStageName.PAUSED)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelineStepStateReady pipelineStepStateReady() {
        return BitbucketPipelineStepStateReadyBuilder.builder()
                .type("pipeline_step_state_ready")
                .name(BitbucketPipelineStepStateReadyName.READY)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPipelinesConfig pipelinesConfig() {
        return BitbucketPipelinesConfigBuilder.builder()
                .type("type")
                .enabled(true)
                .repository(CommonCatalogFixtures.repository())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdateDeploymentVariablePayload updateDeploymentVariablePayload() {
        return BitbucketUpdateDeploymentVariablePayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .key("key")
                .value("value")
                .secured(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdatePipelineVariableForTeamPayload updatePipelineVariableForTeamPayload() {
        return BitbucketUpdatePipelineVariableForTeamPayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .key("key")
                .value("value")
                .secured(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdatePipelineVariableForUserPayload updatePipelineVariableForUserPayload() {
        return BitbucketUpdatePipelineVariableForUserPayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .key("key")
                .value("value")
                .secured(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdatePipelineVariableForWorkspacePayload updatePipelineVariableForWorkspacePayload() {
        return BitbucketUpdatePipelineVariableForWorkspacePayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .key("key")
                .value("value")
                .secured(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdateRepositoryBuildNumberPayload updateRepositoryBuildNumberPayload() {
        return BitbucketUpdateRepositoryBuildNumberPayloadBuilder.builder()
                .type("type")
                .next(1)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdateRepositoryPipelineConfigPayload updateRepositoryPipelineConfigPayload() {
        return BitbucketUpdateRepositoryPipelineConfigPayloadBuilder.builder()
                .type("type")
                .enabled(true)
                .repository(CommonCatalogFixtures.repository())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdateRepositoryPipelineKeyPairPayload updateRepositoryPipelineKeyPairPayload() {
        return BitbucketUpdateRepositoryPipelineKeyPairPayloadBuilder.builder()
                .type("type")
                .privateKey("private_key")
                .publicKey("public_key")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdateRepositoryPipelineKnownHostPayload updateRepositoryPipelineKnownHostPayload() {
        return BitbucketUpdateRepositoryPipelineKnownHostPayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .hostname("hostname")
                .publicKey(pipelineSshPublicKey())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdateRepositoryPipelineSchedulePayload updateRepositoryPipelineSchedulePayload() {
        return BitbucketUpdateRepositoryPipelineSchedulePayloadBuilder.builder()
                .type("type")
                .enabled(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdateRepositoryPipelineVariablePayload updateRepositoryPipelineVariablePayload() {
        return BitbucketUpdateRepositoryPipelineVariablePayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .key("key")
                .value("value")
                .secured(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdateRepositoryRunnerPayload updateRepositoryRunnerPayload() {
        return BitbucketUpdateRepositoryRunnerPayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .name("name")
                .labels(List.of("label"))
                .state(pipelineRunnerState())
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .oauthClient(pipelineRunnerOauthClient())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdateWorkspaceRunnerPayload updateWorkspaceRunnerPayload() {
        return BitbucketUpdateWorkspaceRunnerPayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .name("name")
                .labels(List.of("label"))
                .state(pipelineRunnerState())
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .oauthClient(pipelineRunnerOauthClient())
                .additionalProperties(Map.of())
                .build();
    }
}
