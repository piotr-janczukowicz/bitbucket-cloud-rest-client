package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CommitsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreateCommitCommentPayloadIsCopied() {
        final BitbucketCreateCommitCommentPayload fixture = CommitsCatalogFixtures.createCommitCommentPayload();

        assertThat(BitbucketCreateCommitCommentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiffStatIsCopied() {
        final BitbucketDiffStat fixture = CommitsCatalogFixtures.diffStat();

        assertThat(BitbucketDiffStatBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFileConflictIsCopied() {
        final BitbucketFileConflict fixture = CommitsCatalogFixtures.fileConflict();

        assertThat(BitbucketFileConflictBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetDiffBetweenCommitsFilterIsCopied() {
        final BitbucketGetDiffBetweenCommitsFilter fixture = CommitsCatalogFixtures.getDiffBetweenCommitsFilter();

        assertThat(BitbucketGetDiffBetweenCommitsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListCommitCommentsFilterIsCopied() {
        final BitbucketListCommitCommentsFilter fixture = CommitsCatalogFixtures.listCommitCommentsFilter();

        assertThat(BitbucketListCommitCommentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListCommitsFilterIsCopied() {
        final BitbucketListCommitsFilter fixture = CommitsCatalogFixtures.listCommitsFilter();

        assertThat(BitbucketListCommitsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListCommitsForRevisionFilterIsCopied() {
        final BitbucketListCommitsForRevisionFilter fixture = CommitsCatalogFixtures.listCommitsForRevisionFilter();

        assertThat(BitbucketListCommitsForRevisionFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListDiffStatsBetweenCommitsFilterIsCopied() {
        final BitbucketListDiffStatsBetweenCommitsFilter fixture =
                CommitsCatalogFixtures.listDiffStatsBetweenCommitsFilter();

        assertThat(BitbucketListDiffStatsBetweenCommitsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedCommitCommentsIsCopied() {
        final BitbucketPaginatedCommitComments fixture = CommitsCatalogFixtures.paginatedCommitComments();

        assertThat(BitbucketPaginatedCommitCommentsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedDiffStatsIsCopied() {
        final BitbucketPaginatedDiffStats fixture = CommitsCatalogFixtures.paginatedDiffStats();

        assertThat(BitbucketPaginatedDiffStatsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedFileConflictsIsCopied() {
        final BitbucketPaginatedFileConflicts fixture = CommitsCatalogFixtures.paginatedFileConflicts();

        assertThat(BitbucketPaginatedFileConflictsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCommitCommentPayloadIsCopied() {
        final BitbucketUpdateCommitCommentPayload fixture = CommitsCatalogFixtures.updateCommitCommentPayload();

        assertThat(BitbucketUpdateCommitCommentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
