package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedRepositoryGroupPermissionsTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedRepositoryGroupPermissionsBuilder builder =
                BitbucketPaginatedRepositoryGroupPermissionsBuilder.builder(
                                RepositoriesCatalogFixtures.paginatedRepositoryGroupPermissions())
                        .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedRepositoryGroupPermissionsBuilder builder =
                BitbucketPaginatedRepositoryGroupPermissionsBuilder.builder(
                                RepositoriesCatalogFixtures.paginatedRepositoryGroupPermissions())
                        .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedRepositoryGroupPermissionsBuilder builder =
                BitbucketPaginatedRepositoryGroupPermissionsBuilder.builder(
                                RepositoriesCatalogFixtures.paginatedRepositoryGroupPermissions())
                        .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedRepositoryGroupPermissionsBuilder builder =
                BitbucketPaginatedRepositoryGroupPermissionsBuilder.builder(
                                RepositoriesCatalogFixtures.paginatedRepositoryGroupPermissions())
                        .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedRepositoryGroupPermissionsBuilder builder =
                BitbucketPaginatedRepositoryGroupPermissionsBuilder.builder(
                                RepositoriesCatalogFixtures.paginatedRepositoryGroupPermissions())
                        .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedRepositoryGroupPermissionsBuilder builder =
                BitbucketPaginatedRepositoryGroupPermissionsBuilder.builder(
                                RepositoriesCatalogFixtures.paginatedRepositoryGroupPermissions())
                        .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedRepositoryGroupPermissions value =
                BitbucketPaginatedRepositoryGroupPermissionsBuilder.builder(
                                RepositoriesCatalogFixtures.paginatedRepositoryGroupPermissions())
                        .values(null)
                        .build();

        assertThat(value.values()).isNull();
    }
}
