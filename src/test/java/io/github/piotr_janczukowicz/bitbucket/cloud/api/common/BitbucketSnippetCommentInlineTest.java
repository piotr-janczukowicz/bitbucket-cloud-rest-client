package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketSnippetCommentInlineTest {

    @Test
    void constructor_shouldRefuse_whenFromIsBelowTheMinimum() {
        final BitbucketSnippetCommentInlineBuilder builder = BitbucketSnippetCommentInlineBuilder.builder(
                        CommonCatalogFixtures.snippetCommentInline())
                .from(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenFromIsTheMinimum() {
        final BitbucketSnippetCommentInlineBuilder builder = BitbucketSnippetCommentInlineBuilder.builder(
                        CommonCatalogFixtures.snippetCommentInline())
                .from(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenToIsBelowTheMinimum() {
        final BitbucketSnippetCommentInlineBuilder builder = BitbucketSnippetCommentInlineBuilder.builder(
                        CommonCatalogFixtures.snippetCommentInline())
                .to(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenToIsTheMinimum() {
        final BitbucketSnippetCommentInlineBuilder builder = BitbucketSnippetCommentInlineBuilder.builder(
                        CommonCatalogFixtures.snippetCommentInline())
                .to(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenStartFromIsBelowTheMinimum() {
        final BitbucketSnippetCommentInlineBuilder builder = BitbucketSnippetCommentInlineBuilder.builder(
                        CommonCatalogFixtures.snippetCommentInline())
                .startFrom(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenStartFromIsTheMinimum() {
        final BitbucketSnippetCommentInlineBuilder builder = BitbucketSnippetCommentInlineBuilder.builder(
                        CommonCatalogFixtures.snippetCommentInline())
                .startFrom(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenStartToIsBelowTheMinimum() {
        final BitbucketSnippetCommentInlineBuilder builder = BitbucketSnippetCommentInlineBuilder.builder(
                        CommonCatalogFixtures.snippetCommentInline())
                .startTo(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenStartToIsTheMinimum() {
        final BitbucketSnippetCommentInlineBuilder builder = BitbucketSnippetCommentInlineBuilder.builder(
                        CommonCatalogFixtures.snippetCommentInline())
                .startTo(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
