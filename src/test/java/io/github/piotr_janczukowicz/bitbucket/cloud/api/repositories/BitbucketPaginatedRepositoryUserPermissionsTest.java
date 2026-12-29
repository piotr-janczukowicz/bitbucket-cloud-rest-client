package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedRepositoryUserPermissionsTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedRepositoryUserPermissionsBuilder builder =
                BitbucketPaginatedRepositoryUserPermissionsBuilder.builder(
                                RepositoriesCatalogFixtures.paginatedRepositoryUserPermissions())
                        .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedRepositoryUserPermissionsBuilder builder =
                BitbucketPaginatedRepositoryUserPermissionsBuilder.builder(
                                RepositoriesCatalogFixtures.paginatedRepositoryUserPermissions())
                        .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedRepositoryUserPermissionsBuilder builder =
                BitbucketPaginatedRepositoryUserPermissionsBuilder.builder(
                                RepositoriesCatalogFixtures.paginatedRepositoryUserPermissions())
                        .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedRepositoryUserPermissionsBuilder builder =
                BitbucketPaginatedRepositoryUserPermissionsBuilder.builder(
                                RepositoriesCatalogFixtures.paginatedRepositoryUserPermissions())
                        .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedRepositoryUserPermissionsBuilder builder =
                BitbucketPaginatedRepositoryUserPermissionsBuilder.builder(
                                RepositoriesCatalogFixtures.paginatedRepositoryUserPermissions())
                        .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedRepositoryUserPermissionsBuilder builder =
                BitbucketPaginatedRepositoryUserPermissionsBuilder.builder(
                                RepositoriesCatalogFixtures.paginatedRepositoryUserPermissions())
                        .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedRepositoryUserPermissions value =
                BitbucketPaginatedRepositoryUserPermissionsBuilder.builder(
                                RepositoriesCatalogFixtures.paginatedRepositoryUserPermissions())
                        .values(null)
                        .build();

        assertThat(value.values()).isNull();
    }
}
