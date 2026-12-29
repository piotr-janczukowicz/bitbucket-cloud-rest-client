package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedTasksTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedTasksBuilder builder = BitbucketPaginatedTasksBuilder.builder(
                        PullRequestsCatalogFixtures.paginatedTasks())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedTasksBuilder builder = BitbucketPaginatedTasksBuilder.builder(
                        PullRequestsCatalogFixtures.paginatedTasks())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedTasksBuilder builder = BitbucketPaginatedTasksBuilder.builder(
                        PullRequestsCatalogFixtures.paginatedTasks())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedTasksBuilder builder = BitbucketPaginatedTasksBuilder.builder(
                        PullRequestsCatalogFixtures.paginatedTasks())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedTasksBuilder builder = BitbucketPaginatedTasksBuilder.builder(
                        PullRequestsCatalogFixtures.paginatedTasks())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedTasksBuilder builder = BitbucketPaginatedTasksBuilder.builder(
                        PullRequestsCatalogFixtures.paginatedTasks())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedTasks value = BitbucketPaginatedTasksBuilder.builder(
                        PullRequestsCatalogFixtures.paginatedTasks())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
