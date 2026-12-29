package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SnippetsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreateSnippetCommentPayloadIsCopied() {
        final BitbucketCreateSnippetCommentPayload fixture = SnippetsCatalogFixtures.createSnippetCommentPayload();

        assertThat(BitbucketCreateSnippetCommentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateSnippetForWorkspacePayloadIsCopied() {
        final BitbucketCreateSnippetForWorkspacePayload fixture =
                SnippetsCatalogFixtures.createSnippetForWorkspacePayload();

        assertThat(BitbucketCreateSnippetForWorkspacePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateSnippetPayloadIsCopied() {
        final BitbucketCreateSnippetPayload fixture = SnippetsCatalogFixtures.createSnippetPayload();

        assertThat(BitbucketCreateSnippetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetSnippetChangesBetweenVersionsFilterIsCopied() {
        final BitbucketGetSnippetChangesBetweenVersionsFilter fixture =
                SnippetsCatalogFixtures.getSnippetChangesBetweenVersionsFilter();

        assertThat(BitbucketGetSnippetChangesBetweenVersionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListSnippetCommentsFilterIsCopied() {
        final BitbucketListSnippetCommentsFilter fixture = SnippetsCatalogFixtures.listSnippetCommentsFilter();

        assertThat(BitbucketListSnippetCommentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListSnippetsInWorkspaceFilterIsCopied() {
        final BitbucketListSnippetsInWorkspaceFilter fixture = SnippetsCatalogFixtures.listSnippetsInWorkspaceFilter();

        assertThat(BitbucketListSnippetsInWorkspaceFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedSnippetCommentsIsCopied() {
        final BitbucketPaginatedSnippetComments fixture = SnippetsCatalogFixtures.paginatedSnippetComments();

        assertThat(BitbucketPaginatedSnippetCommentsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedSnippetCommitsIsCopied() {
        final BitbucketPaginatedSnippetCommits fixture = SnippetsCatalogFixtures.paginatedSnippetCommits();

        assertThat(BitbucketPaginatedSnippetCommitsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedSnippetsIsCopied() {
        final BitbucketPaginatedSnippets fixture = SnippetsCatalogFixtures.paginatedSnippets();

        assertThat(BitbucketPaginatedSnippetsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetCommentIsCopied() {
        final BitbucketSnippetComment fixture = SnippetsCatalogFixtures.snippetComment();

        assertThat(BitbucketSnippetCommentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetCommentLinksIsCopied() {
        final BitbucketSnippetCommentLinks fixture = SnippetsCatalogFixtures.snippetCommentLinks();

        assertThat(BitbucketSnippetCommentLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetCommentLinksHtmlIsCopied() {
        final BitbucketSnippetCommentLinksHtml fixture = SnippetsCatalogFixtures.snippetCommentLinksHtml();

        assertThat(BitbucketSnippetCommentLinksHtmlBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSnippetCommentLinksSelfIsCopied() {
        final BitbucketSnippetCommentLinksSelf fixture = SnippetsCatalogFixtures.snippetCommentLinksSelf();

        assertThat(BitbucketSnippetCommentLinksSelfBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePreviousRevisionOfSnippetPayloadIsCopied() {
        final BitbucketUpdatePreviousRevisionOfSnippetPayload fixture =
                SnippetsCatalogFixtures.updatePreviousRevisionOfSnippetPayload();

        assertThat(BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateSnippetCommentPayloadIsCopied() {
        final BitbucketUpdateSnippetCommentPayload fixture = SnippetsCatalogFixtures.updateSnippetCommentPayload();

        assertThat(BitbucketUpdateSnippetCommentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateSnippetPayloadIsCopied() {
        final BitbucketUpdateSnippetPayload fixture = SnippetsCatalogFixtures.updateSnippetPayload();

        assertThat(BitbucketUpdateSnippetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
