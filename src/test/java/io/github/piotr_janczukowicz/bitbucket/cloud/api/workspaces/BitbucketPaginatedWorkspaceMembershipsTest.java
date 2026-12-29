package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedWorkspaceMembershipsTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedWorkspaceMembershipsBuilder builder =
                BitbucketPaginatedWorkspaceMembershipsBuilder.builder(
                                WorkspacesCatalogFixtures.paginatedWorkspaceMemberships())
                        .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedWorkspaceMembershipsBuilder builder =
                BitbucketPaginatedWorkspaceMembershipsBuilder.builder(
                                WorkspacesCatalogFixtures.paginatedWorkspaceMemberships())
                        .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedWorkspaceMembershipsBuilder builder =
                BitbucketPaginatedWorkspaceMembershipsBuilder.builder(
                                WorkspacesCatalogFixtures.paginatedWorkspaceMemberships())
                        .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedWorkspaceMembershipsBuilder builder =
                BitbucketPaginatedWorkspaceMembershipsBuilder.builder(
                                WorkspacesCatalogFixtures.paginatedWorkspaceMemberships())
                        .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedWorkspaceMembershipsBuilder builder =
                BitbucketPaginatedWorkspaceMembershipsBuilder.builder(
                                WorkspacesCatalogFixtures.paginatedWorkspaceMemberships())
                        .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedWorkspaceMembershipsBuilder builder =
                BitbucketPaginatedWorkspaceMembershipsBuilder.builder(
                                WorkspacesCatalogFixtures.paginatedWorkspaceMemberships())
                        .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedWorkspaceMemberships value = BitbucketPaginatedWorkspaceMembershipsBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedWorkspaceMemberships())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
