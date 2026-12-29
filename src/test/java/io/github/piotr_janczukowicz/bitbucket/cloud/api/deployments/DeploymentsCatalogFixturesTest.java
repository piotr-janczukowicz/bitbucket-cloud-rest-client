package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DeploymentsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreateEnvironmentPayloadIsCopied() {
        final BitbucketCreateEnvironmentPayload fixture = DeploymentsCatalogFixtures.createEnvironmentPayload();

        assertThat(BitbucketCreateEnvironmentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateProjectDeployKeyPayloadIsCopied() {
        final BitbucketCreateProjectDeployKeyPayload fixture =
                DeploymentsCatalogFixtures.createProjectDeployKeyPayload();

        assertThat(BitbucketCreateProjectDeployKeyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepositoryDeployKeyPayloadIsCopied() {
        final BitbucketCreateRepositoryDeployKeyPayload fixture =
                DeploymentsCatalogFixtures.createRepositoryDeployKeyPayload();

        assertThat(BitbucketCreateRepositoryDeployKeyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeployKeyIsCopied() {
        final BitbucketDeployKey fixture = DeploymentsCatalogFixtures.deployKey();

        assertThat(BitbucketDeployKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeployKeyLinksIsCopied() {
        final BitbucketDeployKeyLinks fixture = DeploymentsCatalogFixtures.deployKeyLinks();

        assertThat(BitbucketDeployKeyLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeployKeyLinksSelfIsCopied() {
        final BitbucketDeployKeyLinksSelf fixture = DeploymentsCatalogFixtures.deployKeyLinksSelf();

        assertThat(BitbucketDeployKeyLinksSelfBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentIsCopied() {
        final BitbucketDeployment fixture = DeploymentsCatalogFixtures.deployment();

        assertThat(BitbucketDeploymentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentEnvironmentIsCopied() {
        final BitbucketDeploymentEnvironment fixture = DeploymentsCatalogFixtures.deploymentEnvironment();

        assertThat(BitbucketDeploymentEnvironmentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentEnvironmentCategoryIsCopied() {
        final BitbucketDeploymentEnvironmentCategory fixture =
                DeploymentsCatalogFixtures.deploymentEnvironmentCategory();

        assertThat(BitbucketDeploymentEnvironmentCategoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentEnvironmentLockIsCopied() {
        final BitbucketDeploymentEnvironmentLock fixture = DeploymentsCatalogFixtures.deploymentEnvironmentLock();

        assertThat(BitbucketDeploymentEnvironmentLockBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentEnvironmentRestrictionsIsCopied() {
        final BitbucketDeploymentEnvironmentRestrictions fixture =
                DeploymentsCatalogFixtures.deploymentEnvironmentRestrictions();

        assertThat(BitbucketDeploymentEnvironmentRestrictionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentEnvironmentTypeIsCopied() {
        final BitbucketDeploymentEnvironmentType fixture = DeploymentsCatalogFixtures.deploymentEnvironmentType();

        assertThat(BitbucketDeploymentEnvironmentTypeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentReleaseIsCopied() {
        final BitbucketDeploymentRelease fixture = DeploymentsCatalogFixtures.deploymentRelease();

        assertThat(BitbucketDeploymentReleaseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentStateCompletedIsCopied() {
        final BitbucketDeploymentStateCompleted fixture = DeploymentsCatalogFixtures.deploymentStateCompleted();

        assertThat(BitbucketDeploymentStateCompletedBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentStateCompletedStatusFailedIsCopied() {
        final BitbucketDeploymentStateCompletedStatusFailed fixture =
                DeploymentsCatalogFixtures.deploymentStateCompletedStatusFailed();

        assertThat(BitbucketDeploymentStateCompletedStatusFailedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentStateCompletedStatusStoppedIsCopied() {
        final BitbucketDeploymentStateCompletedStatusStopped fixture =
                DeploymentsCatalogFixtures.deploymentStateCompletedStatusStopped();

        assertThat(BitbucketDeploymentStateCompletedStatusStoppedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentStateCompletedStatusSuccessfulIsCopied() {
        final BitbucketDeploymentStateCompletedStatusSuccessful fixture =
                DeploymentsCatalogFixtures.deploymentStateCompletedStatusSuccessful();

        assertThat(BitbucketDeploymentStateCompletedStatusSuccessfulBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentStateInProgressIsCopied() {
        final BitbucketDeploymentStateInProgress fixture = DeploymentsCatalogFixtures.deploymentStateInProgress();

        assertThat(BitbucketDeploymentStateInProgressBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeploymentStateUndeployedIsCopied() {
        final BitbucketDeploymentStateUndeployed fixture = DeploymentsCatalogFixtures.deploymentStateUndeployed();

        assertThat(BitbucketDeploymentStateUndeployedBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedDeployKeysIsCopied() {
        final BitbucketPaginatedDeployKeys fixture = DeploymentsCatalogFixtures.paginatedDeployKeys();

        assertThat(BitbucketPaginatedDeployKeysBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedDeploymentsIsCopied() {
        final BitbucketPaginatedDeployments fixture = DeploymentsCatalogFixtures.paginatedDeployments();

        assertThat(BitbucketPaginatedDeploymentsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedEnvironmentsIsCopied() {
        final BitbucketPaginatedEnvironments fixture = DeploymentsCatalogFixtures.paginatedEnvironments();

        assertThat(BitbucketPaginatedEnvironmentsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedProjectDeployKeysIsCopied() {
        final BitbucketPaginatedProjectDeployKeys fixture = DeploymentsCatalogFixtures.paginatedProjectDeployKeys();

        assertThat(BitbucketPaginatedProjectDeployKeysBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDeployKeyIsCopied() {
        final BitbucketProjectDeployKey fixture = DeploymentsCatalogFixtures.projectDeployKey();

        assertThat(BitbucketProjectDeployKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDeployKeyLinksIsCopied() {
        final BitbucketProjectDeployKeyLinks fixture = DeploymentsCatalogFixtures.projectDeployKeyLinks();

        assertThat(BitbucketProjectDeployKeyLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDeployKeyLinksSelfIsCopied() {
        final BitbucketProjectDeployKeyLinksSelf fixture = DeploymentsCatalogFixtures.projectDeployKeyLinksSelf();

        assertThat(BitbucketProjectDeployKeyLinksSelfBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryDeployKeyPayloadIsCopied() {
        final BitbucketUpdateRepositoryDeployKeyPayload fixture =
                DeploymentsCatalogFixtures.updateRepositoryDeployKeyPayload();

        assertThat(BitbucketUpdateRepositoryDeployKeyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
