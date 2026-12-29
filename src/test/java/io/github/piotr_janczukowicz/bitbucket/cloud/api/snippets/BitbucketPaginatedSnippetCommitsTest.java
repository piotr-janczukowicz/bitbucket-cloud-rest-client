package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedSnippetCommitsTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedSnippetCommitsBuilder builder = BitbucketPaginatedSnippetCommitsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippetCommits())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedSnippetCommitsBuilder builder = BitbucketPaginatedSnippetCommitsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippetCommits())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedSnippetCommitsBuilder builder = BitbucketPaginatedSnippetCommitsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippetCommits())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedSnippetCommitsBuilder builder = BitbucketPaginatedSnippetCommitsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippetCommits())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedSnippetCommitsBuilder builder = BitbucketPaginatedSnippetCommitsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippetCommits())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedSnippetCommitsBuilder builder = BitbucketPaginatedSnippetCommitsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippetCommits())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
