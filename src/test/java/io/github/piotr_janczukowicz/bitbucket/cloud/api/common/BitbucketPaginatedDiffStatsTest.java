package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedDiffStatsTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedDiffStatsBuilder builder = BitbucketPaginatedDiffStatsBuilder.builder(
                        CommonCatalogFixtures.paginatedDiffStats())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedDiffStatsBuilder builder = BitbucketPaginatedDiffStatsBuilder.builder(
                        CommonCatalogFixtures.paginatedDiffStats())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedDiffStatsBuilder builder = BitbucketPaginatedDiffStatsBuilder.builder(
                        CommonCatalogFixtures.paginatedDiffStats())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedDiffStatsBuilder builder = BitbucketPaginatedDiffStatsBuilder.builder(
                        CommonCatalogFixtures.paginatedDiffStats())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedDiffStatsBuilder builder = BitbucketPaginatedDiffStatsBuilder.builder(
                        CommonCatalogFixtures.paginatedDiffStats())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedDiffStatsBuilder builder = BitbucketPaginatedDiffStatsBuilder.builder(
                        CommonCatalogFixtures.paginatedDiffStats())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedDiffStats value = BitbucketPaginatedDiffStatsBuilder.builder(
                        CommonCatalogFixtures.paginatedDiffStats())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
