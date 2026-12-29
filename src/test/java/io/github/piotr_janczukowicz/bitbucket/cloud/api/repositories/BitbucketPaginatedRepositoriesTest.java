package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedRepositoriesTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedRepositoriesBuilder builder = BitbucketPaginatedRepositoriesBuilder.builder(
                        RepositoriesCatalogFixtures.paginatedRepositories())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedRepositoriesBuilder builder = BitbucketPaginatedRepositoriesBuilder.builder(
                        RepositoriesCatalogFixtures.paginatedRepositories())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedRepositoriesBuilder builder = BitbucketPaginatedRepositoriesBuilder.builder(
                        RepositoriesCatalogFixtures.paginatedRepositories())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedRepositoriesBuilder builder = BitbucketPaginatedRepositoriesBuilder.builder(
                        RepositoriesCatalogFixtures.paginatedRepositories())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedRepositoriesBuilder builder = BitbucketPaginatedRepositoriesBuilder.builder(
                        RepositoriesCatalogFixtures.paginatedRepositories())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedRepositoriesBuilder builder = BitbucketPaginatedRepositoriesBuilder.builder(
                        RepositoriesCatalogFixtures.paginatedRepositories())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedRepositories value = BitbucketPaginatedRepositoriesBuilder.builder(
                        RepositoriesCatalogFixtures.paginatedRepositories())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
