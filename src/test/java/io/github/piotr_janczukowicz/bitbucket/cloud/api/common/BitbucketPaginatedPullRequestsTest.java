package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedPullRequestsTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedPullRequestsBuilder builder = BitbucketPaginatedPullRequestsBuilder.builder(
                        CommonCatalogFixtures.paginatedPullRequests())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedPullRequestsBuilder builder = BitbucketPaginatedPullRequestsBuilder.builder(
                        CommonCatalogFixtures.paginatedPullRequests())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedPullRequestsBuilder builder = BitbucketPaginatedPullRequestsBuilder.builder(
                        CommonCatalogFixtures.paginatedPullRequests())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedPullRequestsBuilder builder = BitbucketPaginatedPullRequestsBuilder.builder(
                        CommonCatalogFixtures.paginatedPullRequests())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedPullRequestsBuilder builder = BitbucketPaginatedPullRequestsBuilder.builder(
                        CommonCatalogFixtures.paginatedPullRequests())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedPullRequestsBuilder builder = BitbucketPaginatedPullRequestsBuilder.builder(
                        CommonCatalogFixtures.paginatedPullRequests())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedPullRequests value = BitbucketPaginatedPullRequestsBuilder.builder(
                        CommonCatalogFixtures.paginatedPullRequests())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
