package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedDefaultReviewerAndTypeTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedDefaultReviewerAndTypeBuilder builder =
                BitbucketPaginatedDefaultReviewerAndTypeBuilder.builder(
                                CommonCatalogFixtures.paginatedDefaultReviewerAndType())
                        .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedDefaultReviewerAndTypeBuilder builder =
                BitbucketPaginatedDefaultReviewerAndTypeBuilder.builder(
                                CommonCatalogFixtures.paginatedDefaultReviewerAndType())
                        .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedDefaultReviewerAndTypeBuilder builder =
                BitbucketPaginatedDefaultReviewerAndTypeBuilder.builder(
                                CommonCatalogFixtures.paginatedDefaultReviewerAndType())
                        .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedDefaultReviewerAndTypeBuilder builder =
                BitbucketPaginatedDefaultReviewerAndTypeBuilder.builder(
                                CommonCatalogFixtures.paginatedDefaultReviewerAndType())
                        .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedDefaultReviewerAndTypeBuilder builder =
                BitbucketPaginatedDefaultReviewerAndTypeBuilder.builder(
                                CommonCatalogFixtures.paginatedDefaultReviewerAndType())
                        .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedDefaultReviewerAndTypeBuilder builder =
                BitbucketPaginatedDefaultReviewerAndTypeBuilder.builder(
                                CommonCatalogFixtures.paginatedDefaultReviewerAndType())
                        .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedDefaultReviewerAndType value = BitbucketPaginatedDefaultReviewerAndTypeBuilder.builder(
                        CommonCatalogFixtures.paginatedDefaultReviewerAndType())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
