package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedProjectGroupPermissionsTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedProjectGroupPermissionsBuilder builder =
                BitbucketPaginatedProjectGroupPermissionsBuilder.builder(
                                ProjectsCatalogFixtures.paginatedProjectGroupPermissions())
                        .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedProjectGroupPermissionsBuilder builder =
                BitbucketPaginatedProjectGroupPermissionsBuilder.builder(
                                ProjectsCatalogFixtures.paginatedProjectGroupPermissions())
                        .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedProjectGroupPermissionsBuilder builder =
                BitbucketPaginatedProjectGroupPermissionsBuilder.builder(
                                ProjectsCatalogFixtures.paginatedProjectGroupPermissions())
                        .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedProjectGroupPermissionsBuilder builder =
                BitbucketPaginatedProjectGroupPermissionsBuilder.builder(
                                ProjectsCatalogFixtures.paginatedProjectGroupPermissions())
                        .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedProjectGroupPermissionsBuilder builder =
                BitbucketPaginatedProjectGroupPermissionsBuilder.builder(
                                ProjectsCatalogFixtures.paginatedProjectGroupPermissions())
                        .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedProjectGroupPermissionsBuilder builder =
                BitbucketPaginatedProjectGroupPermissionsBuilder.builder(
                                ProjectsCatalogFixtures.paginatedProjectGroupPermissions())
                        .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedProjectGroupPermissions value =
                BitbucketPaginatedProjectGroupPermissionsBuilder.builder(
                                ProjectsCatalogFixtures.paginatedProjectGroupPermissions())
                        .values(null)
                        .build();

        assertThat(value.values()).isNull();
    }
}
