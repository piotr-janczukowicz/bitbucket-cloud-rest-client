package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedWorkspaceAccessTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedWorkspaceAccessBuilder builder = BitbucketPaginatedWorkspaceAccessBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedWorkspaceAccess())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedWorkspaceAccessBuilder builder = BitbucketPaginatedWorkspaceAccessBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedWorkspaceAccess())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedWorkspaceAccessBuilder builder = BitbucketPaginatedWorkspaceAccessBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedWorkspaceAccess())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedWorkspaceAccessBuilder builder = BitbucketPaginatedWorkspaceAccessBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedWorkspaceAccess())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedWorkspaceAccessBuilder builder = BitbucketPaginatedWorkspaceAccessBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedWorkspaceAccess())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedWorkspaceAccessBuilder builder = BitbucketPaginatedWorkspaceAccessBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedWorkspaceAccess())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedWorkspaceAccess value = BitbucketPaginatedWorkspaceAccessBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedWorkspaceAccess())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
