package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedRepositoryPermissionsTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedRepositoryPermissionsBuilder builder =
                BitbucketPaginatedRepositoryPermissionsBuilder.builder(
                                CommonCatalogFixtures.paginatedRepositoryPermissions())
                        .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedRepositoryPermissionsBuilder builder =
                BitbucketPaginatedRepositoryPermissionsBuilder.builder(
                                CommonCatalogFixtures.paginatedRepositoryPermissions())
                        .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedRepositoryPermissionsBuilder builder =
                BitbucketPaginatedRepositoryPermissionsBuilder.builder(
                                CommonCatalogFixtures.paginatedRepositoryPermissions())
                        .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedRepositoryPermissionsBuilder builder =
                BitbucketPaginatedRepositoryPermissionsBuilder.builder(
                                CommonCatalogFixtures.paginatedRepositoryPermissions())
                        .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedRepositoryPermissionsBuilder builder =
                BitbucketPaginatedRepositoryPermissionsBuilder.builder(
                                CommonCatalogFixtures.paginatedRepositoryPermissions())
                        .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedRepositoryPermissionsBuilder builder =
                BitbucketPaginatedRepositoryPermissionsBuilder.builder(
                                CommonCatalogFixtures.paginatedRepositoryPermissions())
                        .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedRepositoryPermissions value = BitbucketPaginatedRepositoryPermissionsBuilder.builder(
                        CommonCatalogFixtures.paginatedRepositoryPermissions())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
