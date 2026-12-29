package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedFileConflictsTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedFileConflictsBuilder builder = BitbucketPaginatedFileConflictsBuilder.builder(
                        CommitsCatalogFixtures.paginatedFileConflicts())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedFileConflictsBuilder builder = BitbucketPaginatedFileConflictsBuilder.builder(
                        CommitsCatalogFixtures.paginatedFileConflicts())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedFileConflictsBuilder builder = BitbucketPaginatedFileConflictsBuilder.builder(
                        CommitsCatalogFixtures.paginatedFileConflicts())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedFileConflictsBuilder builder = BitbucketPaginatedFileConflictsBuilder.builder(
                        CommitsCatalogFixtures.paginatedFileConflicts())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedFileConflictsBuilder builder = BitbucketPaginatedFileConflictsBuilder.builder(
                        CommitsCatalogFixtures.paginatedFileConflicts())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedFileConflictsBuilder builder = BitbucketPaginatedFileConflictsBuilder.builder(
                        CommitsCatalogFixtures.paginatedFileConflicts())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedFileConflicts value = BitbucketPaginatedFileConflictsBuilder.builder(
                        CommitsCatalogFixtures.paginatedFileConflicts())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
