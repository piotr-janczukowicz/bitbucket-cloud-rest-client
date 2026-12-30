package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class WorkspacesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreateWorkspaceHookPayloadIsCopied() {
        final BitbucketCreateWorkspaceHookPayload fixture = WorkspacesCatalogFixtures.createWorkspaceHookPayload();

        assertThat(BitbucketCreateWorkspaceHookPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetWorkspaceSystemGpgPublicKeyResponseIsCopied() {
        final BitbucketGetWorkspaceSystemGpgPublicKeyResponse fixture =
                WorkspacesCatalogFixtures.getWorkspaceSystemGpgPublicKeyResponse();

        assertThat(BitbucketGetWorkspaceSystemGpgPublicKeyResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetWorkspaceSystemGpgPublicKeyResponseValueIsCopied() {
        final BitbucketGetWorkspaceSystemGpgPublicKeyResponseValue fixture =
                WorkspacesCatalogFixtures.getWorkspaceSystemGpgPublicKeyResponseValue();

        assertThat(BitbucketGetWorkspaceSystemGpgPublicKeyResponseValueBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAllRepositoryPermissionsForWorkspaceFilterIsCopied() {
        final BitbucketListAllRepositoryPermissionsForWorkspaceFilter fixture =
                WorkspacesCatalogFixtures.listAllRepositoryPermissionsForWorkspaceFilter();

        assertThat(BitbucketListAllRepositoryPermissionsForWorkspaceFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepositoryPermissionsForWorkspaceFilterIsCopied() {
        final BitbucketListRepositoryPermissionsForWorkspaceFilter fixture =
                WorkspacesCatalogFixtures.listRepositoryPermissionsForWorkspaceFilter();

        assertThat(BitbucketListRepositoryPermissionsForWorkspaceFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListUserPermissionsInWorkspaceFilterIsCopied() {
        final BitbucketListUserPermissionsInWorkspaceFilter fixture =
                WorkspacesCatalogFixtures.listUserPermissionsInWorkspaceFilter();

        assertThat(BitbucketListUserPermissionsInWorkspaceFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListUsersInWorkspaceFilterIsCopied() {
        final BitbucketListUsersInWorkspaceFilter fixture = WorkspacesCatalogFixtures.listUsersInWorkspaceFilter();

        assertThat(BitbucketListUsersInWorkspaceFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListWorkspacePullRequestsForUserFilterIsCopied() {
        final BitbucketListWorkspacePullRequestsForUserFilter fixture =
                WorkspacesCatalogFixtures.listWorkspacePullRequestsForUserFilter();

        assertThat(BitbucketListWorkspacePullRequestsForUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListWorkspacesForCurrentUserFilterIsCopied() {
        final BitbucketListWorkspacesForCurrentUserFilter fixture =
                WorkspacesCatalogFixtures.listWorkspacesForCurrentUserFilter();

        assertThat(BitbucketListWorkspacesForCurrentUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedProjectsIsCopied() {
        final BitbucketPaginatedProjects fixture = WorkspacesCatalogFixtures.paginatedProjects();

        assertThat(BitbucketPaginatedProjectsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedWorkspaceAccessIsCopied() {
        final BitbucketPaginatedWorkspaceAccess fixture = WorkspacesCatalogFixtures.paginatedWorkspaceAccess();

        assertThat(BitbucketPaginatedWorkspaceAccessBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedWorkspaceMembershipsIsCopied() {
        final BitbucketPaginatedWorkspaceMemberships fixture =
                WorkspacesCatalogFixtures.paginatedWorkspaceMemberships();

        assertThat(BitbucketPaginatedWorkspaceMembershipsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchCodeConfigIsCopied() {
        final BitbucketSearchCodeConfig fixture = WorkspacesCatalogFixtures.searchCodeConfig();

        assertThat(BitbucketSearchCodeConfigBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchCodePaginationIsCopied() {
        final BitbucketSearchCodePagination fixture = WorkspacesCatalogFixtures.searchCodePagination();

        assertThat(BitbucketSearchCodePaginationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchCodePayloadIsCopied() {
        final BitbucketSearchCodePayload fixture = WorkspacesCatalogFixtures.searchCodePayload();

        assertThat(BitbucketSearchCodePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchCodeQueryIsCopied() {
        final BitbucketSearchCodeQuery fixture = WorkspacesCatalogFixtures.searchCodeQuery();

        assertThat(BitbucketSearchCodeQueryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchCodeResponseIsCopied() {
        final BitbucketSearchCodeResponse fixture = WorkspacesCatalogFixtures.searchCodeResponse();

        assertThat(BitbucketSearchCodeResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchCodeResponseMatchedFileIsCopied() {
        final BitbucketSearchCodeResponseMatchedFile fixture =
                WorkspacesCatalogFixtures.searchCodeResponseMatchedFile();

        assertThat(BitbucketSearchCodeResponseMatchedFileBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchCodeResponseMatchedFileMatchedChunkIsCopied() {
        final BitbucketSearchCodeResponseMatchedFileMatchedChunk fixture =
                WorkspacesCatalogFixtures.searchCodeResponseMatchedFileMatchedChunk();

        assertThat(BitbucketSearchCodeResponseMatchedFileMatchedChunkBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchCodeResponseMatchedFileMatchedChunkLineRangeIsCopied() {
        final BitbucketSearchCodeResponseMatchedFileMatchedChunkLineRange fixture =
                WorkspacesCatalogFixtures.searchCodeResponseMatchedFileMatchedChunkLineRange();

        assertThat(BitbucketSearchCodeResponseMatchedFileMatchedChunkLineRangeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchCodeResponseMetadataIsCopied() {
        final BitbucketSearchCodeResponseMetadata fixture = WorkspacesCatalogFixtures.searchCodeResponseMetadata();

        assertThat(BitbucketSearchCodeResponseMetadataBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchCodeResponsePaginationIsCopied() {
        final BitbucketSearchCodeResponsePagination fixture = WorkspacesCatalogFixtures.searchCodeResponsePagination();

        assertThat(BitbucketSearchCodeResponsePaginationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchCodeResponseRepositoryIsCopied() {
        final BitbucketSearchCodeResponseRepository fixture = WorkspacesCatalogFixtures.searchCodeResponseRepository();

        assertThat(BitbucketSearchCodeResponseRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateWorkspaceHookPayloadIsCopied() {
        final BitbucketUpdateWorkspaceHookPayload fixture = WorkspacesCatalogFixtures.updateWorkspaceHookPayload();

        assertThat(BitbucketUpdateWorkspaceHookPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkspaceAccessIsCopied() {
        final BitbucketWorkspaceAccess fixture = WorkspacesCatalogFixtures.workspaceAccess();

        assertThat(BitbucketWorkspaceAccessBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkspaceBaseIsCopied() {
        final BitbucketWorkspaceBase fixture = WorkspacesCatalogFixtures.workspaceBase();

        assertThat(BitbucketWorkspaceBaseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkspaceBaseLinksIsCopied() {
        final BitbucketWorkspaceBaseLinks fixture = WorkspacesCatalogFixtures.workspaceBaseLinks();

        assertThat(BitbucketWorkspaceBaseLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkspaceBaseLinksAvatarIsCopied() {
        final BitbucketWorkspaceBaseLinksAvatar fixture = WorkspacesCatalogFixtures.workspaceBaseLinksAvatar();

        assertThat(BitbucketWorkspaceBaseLinksAvatarBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkspaceBaseLinksSelfIsCopied() {
        final BitbucketWorkspaceBaseLinksSelf fixture = WorkspacesCatalogFixtures.workspaceBaseLinksSelf();

        assertThat(BitbucketWorkspaceBaseLinksSelfBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkspaceMembershipIsCopied() {
        final BitbucketWorkspaceMembership fixture = WorkspacesCatalogFixtures.workspaceMembership();

        assertThat(BitbucketWorkspaceMembershipBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkspaceMembershipLinksIsCopied() {
        final BitbucketWorkspaceMembershipLinks fixture = WorkspacesCatalogFixtures.workspaceMembershipLinks();

        assertThat(BitbucketWorkspaceMembershipLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkspaceMembershipLinksSelfIsCopied() {
        final BitbucketWorkspaceMembershipLinksSelf fixture = WorkspacesCatalogFixtures.workspaceMembershipLinksSelf();

        assertThat(BitbucketWorkspaceMembershipLinksSelfBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
