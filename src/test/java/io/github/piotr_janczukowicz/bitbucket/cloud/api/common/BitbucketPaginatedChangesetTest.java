package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedChangesetTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedChangesetBuilder builder = BitbucketPaginatedChangesetBuilder.builder(
                        CommonCatalogFixtures.paginatedChangeset())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedChangesetBuilder builder = BitbucketPaginatedChangesetBuilder.builder(
                        CommonCatalogFixtures.paginatedChangeset())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedChangesetBuilder builder = BitbucketPaginatedChangesetBuilder.builder(
                        CommonCatalogFixtures.paginatedChangeset())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedChangesetBuilder builder = BitbucketPaginatedChangesetBuilder.builder(
                        CommonCatalogFixtures.paginatedChangeset())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedChangesetBuilder builder = BitbucketPaginatedChangesetBuilder.builder(
                        CommonCatalogFixtures.paginatedChangeset())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedChangesetBuilder builder = BitbucketPaginatedChangesetBuilder.builder(
                        CommonCatalogFixtures.paginatedChangeset())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedChangeset value = BitbucketPaginatedChangesetBuilder.builder(
                        CommonCatalogFixtures.paginatedChangeset())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
