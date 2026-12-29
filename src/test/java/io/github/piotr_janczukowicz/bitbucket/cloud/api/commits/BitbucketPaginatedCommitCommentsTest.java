package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedCommitCommentsTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedCommitCommentsBuilder builder = BitbucketPaginatedCommitCommentsBuilder.builder(
                        CommitsCatalogFixtures.paginatedCommitComments())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedCommitCommentsBuilder builder = BitbucketPaginatedCommitCommentsBuilder.builder(
                        CommitsCatalogFixtures.paginatedCommitComments())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedCommitCommentsBuilder builder = BitbucketPaginatedCommitCommentsBuilder.builder(
                        CommitsCatalogFixtures.paginatedCommitComments())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedCommitCommentsBuilder builder = BitbucketPaginatedCommitCommentsBuilder.builder(
                        CommitsCatalogFixtures.paginatedCommitComments())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedCommitCommentsBuilder builder = BitbucketPaginatedCommitCommentsBuilder.builder(
                        CommitsCatalogFixtures.paginatedCommitComments())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedCommitCommentsBuilder builder = BitbucketPaginatedCommitCommentsBuilder.builder(
                        CommitsCatalogFixtures.paginatedCommitComments())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedCommitComments value = BitbucketPaginatedCommitCommentsBuilder.builder(
                        CommitsCatalogFixtures.paginatedCommitComments())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
