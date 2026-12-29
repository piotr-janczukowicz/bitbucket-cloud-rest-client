package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreateProjectPayloadIsCopied() {
        final BitbucketCreateProjectPayload fixture = ProjectsCatalogFixtures.createProjectPayload();

        assertThat(BitbucketCreateProjectPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedProjectGroupPermissionsIsCopied() {
        final BitbucketPaginatedProjectGroupPermissions fixture =
                ProjectsCatalogFixtures.paginatedProjectGroupPermissions();

        assertThat(BitbucketPaginatedProjectGroupPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedProjectUserPermissionsIsCopied() {
        final BitbucketPaginatedProjectUserPermissions fixture =
                ProjectsCatalogFixtures.paginatedProjectUserPermissions();

        assertThat(BitbucketPaginatedProjectUserPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectGroupPermissionIsCopied() {
        final BitbucketProjectGroupPermission fixture = ProjectsCatalogFixtures.projectGroupPermission();

        assertThat(BitbucketProjectGroupPermissionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectGroupPermissionLinksIsCopied() {
        final BitbucketProjectGroupPermissionLinks fixture = ProjectsCatalogFixtures.projectGroupPermissionLinks();

        assertThat(BitbucketProjectGroupPermissionLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectGroupPermissionLinksSelfIsCopied() {
        final BitbucketProjectGroupPermissionLinksSelf fixture =
                ProjectsCatalogFixtures.projectGroupPermissionLinksSelf();

        assertThat(BitbucketProjectGroupPermissionLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectUserPermissionIsCopied() {
        final BitbucketProjectUserPermission fixture = ProjectsCatalogFixtures.projectUserPermission();

        assertThat(BitbucketProjectUserPermissionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectUserPermissionLinksIsCopied() {
        final BitbucketProjectUserPermissionLinks fixture = ProjectsCatalogFixtures.projectUserPermissionLinks();

        assertThat(BitbucketProjectUserPermissionLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectUserPermissionLinksSelfIsCopied() {
        final BitbucketProjectUserPermissionLinksSelf fixture =
                ProjectsCatalogFixtures.projectUserPermissionLinksSelf();

        assertThat(BitbucketProjectUserPermissionLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateExplicitGroupPermissionForProjectPayloadIsCopied() {
        final BitbucketUpdateExplicitGroupPermissionForProjectPayload fixture =
                ProjectsCatalogFixtures.updateExplicitGroupPermissionForProjectPayload();

        assertThat(BitbucketUpdateExplicitGroupPermissionForProjectPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateExplicitUserPermissionForProjectPayloadIsCopied() {
        final BitbucketUpdateExplicitUserPermissionForProjectPayload fixture =
                ProjectsCatalogFixtures.updateExplicitUserPermissionForProjectPayload();

        assertThat(BitbucketUpdateExplicitUserPermissionForProjectPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateProjectPayloadIsCopied() {
        final BitbucketUpdateProjectPayload fixture = ProjectsCatalogFixtures.updateProjectPayload();

        assertThat(BitbucketUpdateProjectPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
