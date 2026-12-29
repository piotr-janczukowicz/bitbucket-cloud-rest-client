package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedCommitStatusesTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedCommitStatusesBuilder builder = BitbucketPaginatedCommitStatusesBuilder.builder(
                        CommonCatalogFixtures.paginatedCommitStatuses())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedCommitStatusesBuilder builder = BitbucketPaginatedCommitStatusesBuilder.builder(
                        CommonCatalogFixtures.paginatedCommitStatuses())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedCommitStatusesBuilder builder = BitbucketPaginatedCommitStatusesBuilder.builder(
                        CommonCatalogFixtures.paginatedCommitStatuses())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedCommitStatusesBuilder builder = BitbucketPaginatedCommitStatusesBuilder.builder(
                        CommonCatalogFixtures.paginatedCommitStatuses())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedCommitStatusesBuilder builder = BitbucketPaginatedCommitStatusesBuilder.builder(
                        CommonCatalogFixtures.paginatedCommitStatuses())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedCommitStatusesBuilder builder = BitbucketPaginatedCommitStatusesBuilder.builder(
                        CommonCatalogFixtures.paginatedCommitStatuses())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedCommitStatuses value = BitbucketPaginatedCommitStatusesBuilder.builder(
                        CommonCatalogFixtures.paginatedCommitStatuses())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
