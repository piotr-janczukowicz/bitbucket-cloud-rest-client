package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedProjectUserPermissionsTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedProjectUserPermissionsBuilder builder =
                BitbucketPaginatedProjectUserPermissionsBuilder.builder(
                                ProjectsCatalogFixtures.paginatedProjectUserPermissions())
                        .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedProjectUserPermissionsBuilder builder =
                BitbucketPaginatedProjectUserPermissionsBuilder.builder(
                                ProjectsCatalogFixtures.paginatedProjectUserPermissions())
                        .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedProjectUserPermissionsBuilder builder =
                BitbucketPaginatedProjectUserPermissionsBuilder.builder(
                                ProjectsCatalogFixtures.paginatedProjectUserPermissions())
                        .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedProjectUserPermissionsBuilder builder =
                BitbucketPaginatedProjectUserPermissionsBuilder.builder(
                                ProjectsCatalogFixtures.paginatedProjectUserPermissions())
                        .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedProjectUserPermissionsBuilder builder =
                BitbucketPaginatedProjectUserPermissionsBuilder.builder(
                                ProjectsCatalogFixtures.paginatedProjectUserPermissions())
                        .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedProjectUserPermissionsBuilder builder =
                BitbucketPaginatedProjectUserPermissionsBuilder.builder(
                                ProjectsCatalogFixtures.paginatedProjectUserPermissions())
                        .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedProjectUserPermissions value = BitbucketPaginatedProjectUserPermissionsBuilder.builder(
                        ProjectsCatalogFixtures.paginatedProjectUserPermissions())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
