package io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedRefsTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedRefsBuilder builder = BitbucketPaginatedRefsBuilder.builder(
                        RefsCatalogFixtures.paginatedRefs())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedRefsBuilder builder = BitbucketPaginatedRefsBuilder.builder(
                        RefsCatalogFixtures.paginatedRefs())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedRefsBuilder builder = BitbucketPaginatedRefsBuilder.builder(
                        RefsCatalogFixtures.paginatedRefs())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedRefsBuilder builder = BitbucketPaginatedRefsBuilder.builder(
                        RefsCatalogFixtures.paginatedRefs())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedRefsBuilder builder = BitbucketPaginatedRefsBuilder.builder(
                        RefsCatalogFixtures.paginatedRefs())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedRefsBuilder builder = BitbucketPaginatedRefsBuilder.builder(
                        RefsCatalogFixtures.paginatedRefs())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedRefs value = BitbucketPaginatedRefsBuilder.builder(RefsCatalogFixtures.paginatedRefs())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
