package io.github.piotr_janczukowicz.bitbucket.cloud.api.source;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedTreeEntriesTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedTreeEntriesBuilder builder = BitbucketPaginatedTreeEntriesBuilder.builder(
                        SourceCatalogFixtures.paginatedTreeEntries())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedTreeEntriesBuilder builder = BitbucketPaginatedTreeEntriesBuilder.builder(
                        SourceCatalogFixtures.paginatedTreeEntries())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedTreeEntriesBuilder builder = BitbucketPaginatedTreeEntriesBuilder.builder(
                        SourceCatalogFixtures.paginatedTreeEntries())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedTreeEntriesBuilder builder = BitbucketPaginatedTreeEntriesBuilder.builder(
                        SourceCatalogFixtures.paginatedTreeEntries())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedTreeEntriesBuilder builder = BitbucketPaginatedTreeEntriesBuilder.builder(
                        SourceCatalogFixtures.paginatedTreeEntries())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedTreeEntriesBuilder builder = BitbucketPaginatedTreeEntriesBuilder.builder(
                        SourceCatalogFixtures.paginatedTreeEntries())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedTreeEntries value = BitbucketPaginatedTreeEntriesBuilder.builder(
                        SourceCatalogFixtures.paginatedTreeEntries())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
