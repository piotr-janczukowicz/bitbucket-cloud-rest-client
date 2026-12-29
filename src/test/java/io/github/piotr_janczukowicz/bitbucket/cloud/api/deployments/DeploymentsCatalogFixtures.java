package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class DeploymentsCatalogFixtures {

    private DeploymentsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketCreateEnvironmentPayload createEnvironmentPayload() {
        return BitbucketCreateEnvironmentPayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .name("name")
                .environmentType(deploymentEnvironmentType())
                .slug("slug")
                .rank(1)
                .category(deploymentEnvironmentCategory())
                .lock(deploymentEnvironmentLock())
                .restrictions(deploymentEnvironmentRestrictions())
                .hidden(true)
                .environmentLockEnabled(true)
                .deploymentGateEnabled(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCreateProjectDeployKeyPayload createProjectDeployKeyPayload() {
        return BitbucketCreateProjectDeployKeyPayloadBuilder.builder()
                .type("type")
                .key("key")
                .project(CommonCatalogFixtures.project())
                .comment("comment")
                .label("label")
                .addedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsed(OptionalNull.of(Instant.parse("2026-01-01T00:00:00Z")))
                .links(projectDeployKeyLinks())
                .createdBy(CommonCatalogFixtures.account())
                .id(3_000_000_000L)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCreateRepositoryDeployKeyPayload createRepositoryDeployKeyPayload() {
        return BitbucketCreateRepositoryDeployKeyPayloadBuilder.builder()
                .type("type")
                .key("key")
                .repository(CommonCatalogFixtures.repository())
                .comment("comment")
                .label("label")
                .addedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsed(OptionalNull.of(Instant.parse("2026-01-01T00:00:00Z")))
                .links(deployKeyLinks())
                .owner(CommonCatalogFixtures.account())
                .id(3_000_000_000L)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketDeployKey deployKey() {
        return BitbucketDeployKeyBuilder.builder()
                .type("type")
                .key("key")
                .repository(CommonCatalogFixtures.repository())
                .comment("comment")
                .label("label")
                .addedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsed(Instant.parse("2026-01-01T00:00:00Z"))
                .links(deployKeyLinks())
                .owner(CommonCatalogFixtures.account())
                .id(3_000_000_000L)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketDeployKeyLinks deployKeyLinks() {
        return BitbucketDeployKeyLinksBuilder.builder()
                .self(deployKeyLinksSelf())
                .build();
    }

    public static BitbucketDeployKeyLinksSelf deployKeyLinksSelf() {
        return BitbucketDeployKeyLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketDeployment deployment() {
        return BitbucketDeploymentBuilder.builder()
                .type("type")
                .uuid("uuid")
                .state(deploymentStateUndeployed())
                .environment(deploymentEnvironment())
                .release(deploymentRelease())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketDeploymentEnvironment deploymentEnvironment() {
        return BitbucketDeploymentEnvironmentBuilder.builder()
                .type("type")
                .uuid("uuid")
                .name("name")
                .environmentType(deploymentEnvironmentType())
                .slug("slug")
                .rank(1)
                .category(deploymentEnvironmentCategory())
                .lock(deploymentEnvironmentLock())
                .restrictions(deploymentEnvironmentRestrictions())
                .hidden(true)
                .environmentLockEnabled(true)
                .deploymentGateEnabled(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketDeploymentEnvironmentCategory deploymentEnvironmentCategory() {
        return BitbucketDeploymentEnvironmentCategoryBuilder.builder()
                .name("name")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketDeploymentEnvironmentLock deploymentEnvironmentLock() {
        return BitbucketDeploymentEnvironmentLockBuilder.builder()
                .name("name")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketDeploymentEnvironmentRestrictions deploymentEnvironmentRestrictions() {
        return BitbucketDeploymentEnvironmentRestrictionsBuilder.builder()
                .adminOnly(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketDeploymentEnvironmentType deploymentEnvironmentType() {
        return BitbucketDeploymentEnvironmentTypeBuilder.builder()
                .name("name")
                .rank(1)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketDeploymentRelease deploymentRelease() {
        return BitbucketDeploymentReleaseBuilder.builder()
                .type("type")
                .uuid("uuid")
                .name("name")
                .url("url")
                .commit(CommonCatalogFixtures.commit())
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketDeploymentStateCompleted deploymentStateCompleted() {
        return BitbucketDeploymentStateCompletedBuilder.builder()
                .type("deployment_state_completed")
                .name(BitbucketDeploymentStateCompletedName.COMPLETED)
                .url("url")
                .deployer(CommonCatalogFixtures.account())
                .status(deploymentStateCompletedStatusSuccessful())
                .startDate(Instant.parse("2026-01-01T00:00:00Z"))
                .completionDate(Instant.parse("2026-01-01T00:00:00Z"))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketDeploymentStateCompletedStatusFailed deploymentStateCompletedStatusFailed() {
        return BitbucketDeploymentStateCompletedStatusFailedBuilder.builder()
                .type("deployment_state_completed_status_failed")
                .name(BitbucketDeploymentStateCompletedStatusFailedName.FAILED)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketDeploymentStateCompletedStatusStopped deploymentStateCompletedStatusStopped() {
        return BitbucketDeploymentStateCompletedStatusStoppedBuilder.builder()
                .type("deployment_state_completed_status_stopped")
                .name(BitbucketDeploymentStateCompletedStatusStoppedName.STOPPED)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketDeploymentStateCompletedStatusSuccessful deploymentStateCompletedStatusSuccessful() {
        return BitbucketDeploymentStateCompletedStatusSuccessfulBuilder.builder()
                .type("deployment_state_completed_status_successful")
                .name(BitbucketDeploymentStateCompletedStatusSuccessfulName.SUCCESSFUL)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketDeploymentStateInProgress deploymentStateInProgress() {
        return BitbucketDeploymentStateInProgressBuilder.builder()
                .type("deployment_state_in_progress")
                .name(BitbucketDeploymentStateInProgressName.IN_PROGRESS)
                .url("url")
                .deployer(CommonCatalogFixtures.account())
                .startDate(Instant.parse("2026-01-01T00:00:00Z"))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketDeploymentStateUndeployed deploymentStateUndeployed() {
        return BitbucketDeploymentStateUndeployedBuilder.builder()
                .type("deployment_state_undeployed")
                .name(BitbucketDeploymentStateUndeployedName.UNDEPLOYED)
                .triggerUrl("trigger_url")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPaginatedDeployKeys paginatedDeployKeys() {
        return BitbucketPaginatedDeployKeysBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(deployKey()))
                .build();
    }

    public static BitbucketPaginatedDeployments paginatedDeployments() {
        return BitbucketPaginatedDeploymentsBuilder.builder()
                .page(1)
                .values(List.of(deployment()))
                .size(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .build();
    }

    public static BitbucketPaginatedEnvironments paginatedEnvironments() {
        return BitbucketPaginatedEnvironmentsBuilder.builder()
                .page(1)
                .values(List.of(deploymentEnvironment()))
                .size(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .build();
    }

    public static BitbucketPaginatedProjectDeployKeys paginatedProjectDeployKeys() {
        return BitbucketPaginatedProjectDeployKeysBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(projectDeployKey()))
                .build();
    }

    public static BitbucketProjectDeployKey projectDeployKey() {
        return BitbucketProjectDeployKeyBuilder.builder()
                .type("type")
                .key("key")
                .project(CommonCatalogFixtures.project())
                .comment("comment")
                .label("label")
                .addedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsed(Instant.parse("2026-01-01T00:00:00Z"))
                .links(projectDeployKeyLinks())
                .createdBy(CommonCatalogFixtures.account())
                .id(3_000_000_000L)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketProjectDeployKeyLinks projectDeployKeyLinks() {
        return BitbucketProjectDeployKeyLinksBuilder.builder()
                .self(projectDeployKeyLinksSelf())
                .build();
    }

    public static BitbucketProjectDeployKeyLinksSelf projectDeployKeyLinksSelf() {
        return BitbucketProjectDeployKeyLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketUpdateRepositoryDeployKeyPayload updateRepositoryDeployKeyPayload() {
        return BitbucketUpdateRepositoryDeployKeyPayloadBuilder.builder()
                .type("type")
                .key("key")
                .repository(CommonCatalogFixtures.repository())
                .comment("comment")
                .label("label")
                .addedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsed(OptionalNull.of(Instant.parse("2026-01-01T00:00:00Z")))
                .links(deployKeyLinks())
                .owner(CommonCatalogFixtures.account())
                .id(3_000_000_000L)
                .additionalProperties(Map.of())
                .build();
    }
}
