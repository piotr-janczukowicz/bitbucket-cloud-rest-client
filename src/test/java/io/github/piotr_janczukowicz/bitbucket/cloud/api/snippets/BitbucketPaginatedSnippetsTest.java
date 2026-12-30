package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedSnippetsTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedSnippetsBuilder builder = BitbucketPaginatedSnippetsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippets())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedSnippetsBuilder builder = BitbucketPaginatedSnippetsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippets())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedSnippetsBuilder builder = BitbucketPaginatedSnippetsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippets())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedSnippetsBuilder builder = BitbucketPaginatedSnippetsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippets())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedSnippetsBuilder builder = BitbucketPaginatedSnippetsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippets())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedSnippetsBuilder builder = BitbucketPaginatedSnippetsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippets())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedSnippets value = BitbucketPaginatedSnippetsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippets())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
