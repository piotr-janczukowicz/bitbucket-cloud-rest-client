package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCommitCommentInlineTest {

    @Test
    void constructor_shouldRefuse_whenFromIsBelowTheMinimum() {
        final BitbucketCommitCommentInlineBuilder builder = BitbucketCommitCommentInlineBuilder.builder(
                        CommonCatalogFixtures.commitCommentInline())
                .from(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenFromIsTheMinimum() {
        final BitbucketCommitCommentInlineBuilder builder = BitbucketCommitCommentInlineBuilder.builder(
                        CommonCatalogFixtures.commitCommentInline())
                .from(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenToIsBelowTheMinimum() {
        final BitbucketCommitCommentInlineBuilder builder = BitbucketCommitCommentInlineBuilder.builder(
                        CommonCatalogFixtures.commitCommentInline())
                .to(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenToIsTheMinimum() {
        final BitbucketCommitCommentInlineBuilder builder = BitbucketCommitCommentInlineBuilder.builder(
                        CommonCatalogFixtures.commitCommentInline())
                .to(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenStartFromIsBelowTheMinimum() {
        final BitbucketCommitCommentInlineBuilder builder = BitbucketCommitCommentInlineBuilder.builder(
                        CommonCatalogFixtures.commitCommentInline())
                .startFrom(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenStartFromIsTheMinimum() {
        final BitbucketCommitCommentInlineBuilder builder = BitbucketCommitCommentInlineBuilder.builder(
                        CommonCatalogFixtures.commitCommentInline())
                .startFrom(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenStartToIsBelowTheMinimum() {
        final BitbucketCommitCommentInlineBuilder builder = BitbucketCommitCommentInlineBuilder.builder(
                        CommonCatalogFixtures.commitCommentInline())
                .startTo(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenStartToIsTheMinimum() {
        final BitbucketCommitCommentInlineBuilder builder = BitbucketCommitCommentInlineBuilder.builder(
                        CommonCatalogFixtures.commitCommentInline())
                .startTo(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenPathIsNull() {
        final BitbucketCommitCommentInlineBuilder builder = BitbucketCommitCommentInlineBuilder.builder(
                        CommonCatalogFixtures.commitCommentInline())
                .path(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("path");
    }
}
