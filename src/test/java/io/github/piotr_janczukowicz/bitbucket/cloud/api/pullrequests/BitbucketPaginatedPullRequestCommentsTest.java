package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedPullRequestCommentsTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedPullRequestCommentsBuilder builder =
                BitbucketPaginatedPullRequestCommentsBuilder.builder(
                                PullRequestsCatalogFixtures.paginatedPullRequestComments())
                        .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedPullRequestCommentsBuilder builder =
                BitbucketPaginatedPullRequestCommentsBuilder.builder(
                                PullRequestsCatalogFixtures.paginatedPullRequestComments())
                        .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedPullRequestCommentsBuilder builder =
                BitbucketPaginatedPullRequestCommentsBuilder.builder(
                                PullRequestsCatalogFixtures.paginatedPullRequestComments())
                        .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedPullRequestCommentsBuilder builder =
                BitbucketPaginatedPullRequestCommentsBuilder.builder(
                                PullRequestsCatalogFixtures.paginatedPullRequestComments())
                        .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedPullRequestCommentsBuilder builder =
                BitbucketPaginatedPullRequestCommentsBuilder.builder(
                                PullRequestsCatalogFixtures.paginatedPullRequestComments())
                        .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedPullRequestCommentsBuilder builder =
                BitbucketPaginatedPullRequestCommentsBuilder.builder(
                                PullRequestsCatalogFixtures.paginatedPullRequestComments())
                        .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedPullRequestComments value = BitbucketPaginatedPullRequestCommentsBuilder.builder(
                        PullRequestsCatalogFixtures.paginatedPullRequestComments())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
