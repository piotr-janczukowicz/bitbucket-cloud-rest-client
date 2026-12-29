package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedProjectsTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedProjectsBuilder builder = BitbucketPaginatedProjectsBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedProjects())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedProjectsBuilder builder = BitbucketPaginatedProjectsBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedProjects())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedProjectsBuilder builder = BitbucketPaginatedProjectsBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedProjects())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedProjectsBuilder builder = BitbucketPaginatedProjectsBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedProjects())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedProjectsBuilder builder = BitbucketPaginatedProjectsBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedProjects())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedProjectsBuilder builder = BitbucketPaginatedProjectsBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedProjects())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedProjects value = BitbucketPaginatedProjectsBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedProjects())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
