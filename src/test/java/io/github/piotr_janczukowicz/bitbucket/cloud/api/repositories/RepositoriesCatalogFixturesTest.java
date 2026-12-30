package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepositoriesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepositoryForkPayloadIsCopied() {
        final BitbucketCreateRepositoryForkPayload fixture = RepositoriesCatalogFixtures.createRepositoryForkPayload();

        assertThat(BitbucketCreateRepositoryForkPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepositoryHookPayloadIsCopied() {
        final BitbucketCreateRepositoryHookPayload fixture = RepositoriesCatalogFixtures.createRepositoryHookPayload();

        assertThat(BitbucketCreateRepositoryHookPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRepositoryPayloadIsCopied() {
        final BitbucketCreateRepositoryPayload fixture = RepositoriesCatalogFixtures.createRepositoryPayload();

        assertThat(BitbucketCreateRepositoryPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteRepositoryFilterIsCopied() {
        final BitbucketDeleteRepositoryFilter fixture = RepositoriesCatalogFixtures.deleteRepositoryFilter();

        assertThat(BitbucketDeleteRepositoryFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepositoriesInWorkspaceFilterIsCopied() {
        final BitbucketListRepositoriesInWorkspaceFilter fixture =
                RepositoriesCatalogFixtures.listRepositoriesInWorkspaceFilter();

        assertThat(BitbucketListRepositoriesInWorkspaceFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepositoryForksFilterIsCopied() {
        final BitbucketListRepositoryForksFilter fixture = RepositoriesCatalogFixtures.listRepositoryForksFilter();

        assertThat(BitbucketListRepositoryForksFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepositoryPermissionsInWorkspaceForUserFilterIsCopied() {
        final BitbucketListRepositoryPermissionsInWorkspaceForUserFilter fixture =
                RepositoriesCatalogFixtures.listRepositoryPermissionsInWorkspaceForUserFilter();

        assertThat(BitbucketListRepositoryPermissionsInWorkspaceForUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedRepositoriesIsCopied() {
        final BitbucketPaginatedRepositories fixture = RepositoriesCatalogFixtures.paginatedRepositories();

        assertThat(BitbucketPaginatedRepositoriesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedRepositoryGroupPermissionsIsCopied() {
        final BitbucketPaginatedRepositoryGroupPermissions fixture =
                RepositoriesCatalogFixtures.paginatedRepositoryGroupPermissions();

        assertThat(BitbucketPaginatedRepositoryGroupPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedRepositoryUserPermissionsIsCopied() {
        final BitbucketPaginatedRepositoryUserPermissions fixture =
                RepositoriesCatalogFixtures.paginatedRepositoryUserPermissions();

        assertThat(BitbucketPaginatedRepositoryUserPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryGroupPermissionIsCopied() {
        final BitbucketRepositoryGroupPermission fixture = RepositoriesCatalogFixtures.repositoryGroupPermission();

        assertThat(BitbucketRepositoryGroupPermissionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryGroupPermissionLinksIsCopied() {
        final BitbucketRepositoryGroupPermissionLinks fixture =
                RepositoriesCatalogFixtures.repositoryGroupPermissionLinks();

        assertThat(BitbucketRepositoryGroupPermissionLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryGroupPermissionLinksSelfIsCopied() {
        final BitbucketRepositoryGroupPermissionLinksSelf fixture =
                RepositoriesCatalogFixtures.repositoryGroupPermissionLinksSelf();

        assertThat(BitbucketRepositoryGroupPermissionLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryInheritanceStateIsCopied() {
        final BitbucketRepositoryInheritanceState fixture = RepositoriesCatalogFixtures.repositoryInheritanceState();

        assertThat(BitbucketRepositoryInheritanceStateBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryUserPermissionIsCopied() {
        final BitbucketRepositoryUserPermission fixture = RepositoriesCatalogFixtures.repositoryUserPermission();

        assertThat(BitbucketRepositoryUserPermissionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryUserPermissionLinksIsCopied() {
        final BitbucketRepositoryUserPermissionLinks fixture =
                RepositoriesCatalogFixtures.repositoryUserPermissionLinks();

        assertThat(BitbucketRepositoryUserPermissionLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryUserPermissionLinksSelfIsCopied() {
        final BitbucketRepositoryUserPermissionLinksSelf fixture =
                RepositoriesCatalogFixtures.repositoryUserPermissionLinksSelf();

        assertThat(BitbucketRepositoryUserPermissionLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateExplicitGroupPermissionForRepositoryPayloadIsCopied() {
        final BitbucketUpdateExplicitGroupPermissionForRepositoryPayload fixture =
                RepositoriesCatalogFixtures.updateExplicitGroupPermissionForRepositoryPayload();

        assertThat(BitbucketUpdateExplicitGroupPermissionForRepositoryPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateExplicitUserPermissionForRepositoryPayloadIsCopied() {
        final BitbucketUpdateExplicitUserPermissionForRepositoryPayload fixture =
                RepositoriesCatalogFixtures.updateExplicitUserPermissionForRepositoryPayload();

        assertThat(BitbucketUpdateExplicitUserPermissionForRepositoryPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryHookPayloadIsCopied() {
        final BitbucketUpdateRepositoryHookPayload fixture = RepositoriesCatalogFixtures.updateRepositoryHookPayload();

        assertThat(BitbucketUpdateRepositoryHookPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryPayloadIsCopied() {
        final BitbucketUpdateRepositoryPayload fixture = RepositoriesCatalogFixtures.updateRepositoryPayload();

        assertThat(BitbucketUpdateRepositoryPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositorySettingsInheritancePayloadIsCopied() {
        final BitbucketUpdateRepositorySettingsInheritancePayload fixture =
                RepositoriesCatalogFixtures.updateRepositorySettingsInheritancePayload();

        assertThat(BitbucketUpdateRepositorySettingsInheritancePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
