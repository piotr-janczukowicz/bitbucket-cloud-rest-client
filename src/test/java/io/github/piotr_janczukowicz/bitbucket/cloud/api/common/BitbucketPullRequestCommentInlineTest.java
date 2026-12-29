package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPullRequestCommentInlineTest {

    @Test
    void constructor_shouldRefuse_whenFromIsBelowTheMinimum() {
        final BitbucketPullRequestCommentInlineBuilder builder = BitbucketPullRequestCommentInlineBuilder.builder(
                        CommonCatalogFixtures.pullRequestCommentInline())
                .from(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenFromIsTheMinimum() {
        final BitbucketPullRequestCommentInlineBuilder builder = BitbucketPullRequestCommentInlineBuilder.builder(
                        CommonCatalogFixtures.pullRequestCommentInline())
                .from(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenToIsBelowTheMinimum() {
        final BitbucketPullRequestCommentInlineBuilder builder = BitbucketPullRequestCommentInlineBuilder.builder(
                        CommonCatalogFixtures.pullRequestCommentInline())
                .to(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenToIsTheMinimum() {
        final BitbucketPullRequestCommentInlineBuilder builder = BitbucketPullRequestCommentInlineBuilder.builder(
                        CommonCatalogFixtures.pullRequestCommentInline())
                .to(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenStartFromIsBelowTheMinimum() {
        final BitbucketPullRequestCommentInlineBuilder builder = BitbucketPullRequestCommentInlineBuilder.builder(
                        CommonCatalogFixtures.pullRequestCommentInline())
                .startFrom(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenStartFromIsTheMinimum() {
        final BitbucketPullRequestCommentInlineBuilder builder = BitbucketPullRequestCommentInlineBuilder.builder(
                        CommonCatalogFixtures.pullRequestCommentInline())
                .startFrom(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenStartToIsBelowTheMinimum() {
        final BitbucketPullRequestCommentInlineBuilder builder = BitbucketPullRequestCommentInlineBuilder.builder(
                        CommonCatalogFixtures.pullRequestCommentInline())
                .startTo(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenStartToIsTheMinimum() {
        final BitbucketPullRequestCommentInlineBuilder builder = BitbucketPullRequestCommentInlineBuilder.builder(
                        CommonCatalogFixtures.pullRequestCommentInline())
                .startTo(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenPathIsNull() {
        final BitbucketPullRequestCommentInlineBuilder builder = BitbucketPullRequestCommentInlineBuilder.builder(
                        CommonCatalogFixtures.pullRequestCommentInline())
                .path(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("path");
    }
}
