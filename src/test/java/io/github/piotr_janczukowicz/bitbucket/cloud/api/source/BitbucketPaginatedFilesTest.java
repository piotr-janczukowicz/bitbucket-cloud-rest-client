package io.github.piotr_janczukowicz.bitbucket.cloud.api.source;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedFilesTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedFilesBuilder builder = BitbucketPaginatedFilesBuilder.builder(
                        SourceCatalogFixtures.paginatedFiles())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedFilesBuilder builder = BitbucketPaginatedFilesBuilder.builder(
                        SourceCatalogFixtures.paginatedFiles())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedFilesBuilder builder = BitbucketPaginatedFilesBuilder.builder(
                        SourceCatalogFixtures.paginatedFiles())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedFilesBuilder builder = BitbucketPaginatedFilesBuilder.builder(
                        SourceCatalogFixtures.paginatedFiles())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedFilesBuilder builder = BitbucketPaginatedFilesBuilder.builder(
                        SourceCatalogFixtures.paginatedFiles())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedFilesBuilder builder = BitbucketPaginatedFilesBuilder.builder(
                        SourceCatalogFixtures.paginatedFiles())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedFiles value = BitbucketPaginatedFilesBuilder.builder(
                        SourceCatalogFixtures.paginatedFiles())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
