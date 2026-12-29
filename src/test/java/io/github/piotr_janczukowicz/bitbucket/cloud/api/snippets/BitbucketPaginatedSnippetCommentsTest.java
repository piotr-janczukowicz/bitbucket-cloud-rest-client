package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedSnippetCommentsTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedSnippetCommentsBuilder builder = BitbucketPaginatedSnippetCommentsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippetComments())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedSnippetCommentsBuilder builder = BitbucketPaginatedSnippetCommentsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippetComments())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedSnippetCommentsBuilder builder = BitbucketPaginatedSnippetCommentsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippetComments())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedSnippetCommentsBuilder builder = BitbucketPaginatedSnippetCommentsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippetComments())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedSnippetCommentsBuilder builder = BitbucketPaginatedSnippetCommentsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippetComments())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedSnippetCommentsBuilder builder = BitbucketPaginatedSnippetCommentsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippetComments())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedSnippetComments value = BitbucketPaginatedSnippetCommentsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippetComments())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
