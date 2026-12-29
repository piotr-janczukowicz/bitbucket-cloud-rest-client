package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class CommitsCatalogFixtures {

    private CommitsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketCreateCommitCommentPayload createCommitCommentPayload() {
        return BitbucketCreateCommitCommentPayloadBuilder.builder()
                .type("type")
                .id(3_000_000_000L)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .content(CommonCatalogFixtures.commitCommentContent())
                .user(CommonCatalogFixtures.account())
                .deleted(true)
                .parent(CommonCatalogFixtures.pullRequestComment())
                .inline(CommonCatalogFixtures.commitCommentInline())
                .links(CommonCatalogFixtures.commitCommentLinks())
                .commit(CommonCatalogFixtures.commit())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketDiffStat diffStat() {
        return BitbucketDiffStatBuilder.builder()
                .type("type")
                .status(BitbucketDiffStatStatus.ADDED)
                .linesAdded(1)
                .linesRemoved(1)
                .old(CommonCatalogFixtures.commitFile())
                .newValue(CommonCatalogFixtures.commitFile())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketFileConflict fileConflict() {
        return BitbucketFileConflictBuilder.builder()
                .type("type")
                .path("path")
                .scenario(BitbucketFileConflictScenario.DELETE_MODIFY)
                .message("message")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketGetDiffBetweenCommitsFilter getDiffBetweenCommitsFilter() {
        return BitbucketGetDiffBetweenCommitsFilterBuilder.builder()
                .context(1)
                .path(List.of("path"))
                .ignoreWhitespace(true)
                .binary(true)
                .renames(true)
                .merge(true)
                .topic(true)
                .build();
    }

    public static BitbucketListCommitCommentsFilter listCommitCommentsFilter() {
        return BitbucketListCommitCommentsFilterBuilder.builder()
                .q("q")
                .sort("sort")
                .build();
    }

    public static BitbucketListCommitsFilter listCommitsFilter() {
        return BitbucketListCommitsFilterBuilder.builder()
                .include(List.of("include"))
                .exclude(List.of("exclude"))
                .path("path")
                .build();
    }

    public static BitbucketListCommitsForRevisionFilter listCommitsForRevisionFilter() {
        return BitbucketListCommitsForRevisionFilterBuilder.builder()
                .include(List.of("include"))
                .exclude(List.of("exclude"))
                .path("path")
                .build();
    }

    public static BitbucketListDiffStatsBetweenCommitsFilter listDiffStatsBetweenCommitsFilter() {
        return BitbucketListDiffStatsBetweenCommitsFilterBuilder.builder()
                .ignoreWhitespace(true)
                .merge(true)
                .path(List.of("path"))
                .renames(true)
                .topic(true)
                .build();
    }

    public static BitbucketPaginatedCommitComments paginatedCommitComments() {
        return BitbucketPaginatedCommitCommentsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(CommonCatalogFixtures.commitComment()))
                .build();
    }

    public static BitbucketPaginatedDiffStats paginatedDiffStats() {
        return BitbucketPaginatedDiffStatsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(diffStat()))
                .build();
    }

    public static BitbucketPaginatedFileConflicts paginatedFileConflicts() {
        return BitbucketPaginatedFileConflictsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(fileConflict()))
                .build();
    }

    public static BitbucketUpdateCommitCommentPayload updateCommitCommentPayload() {
        return BitbucketUpdateCommitCommentPayloadBuilder.builder()
                .type("type")
                .id(3_000_000_000L)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .content(CommonCatalogFixtures.commitCommentContent())
                .user(CommonCatalogFixtures.account())
                .deleted(true)
                .parent(CommonCatalogFixtures.pullRequestComment())
                .inline(CommonCatalogFixtures.commitCommentInline())
                .links(CommonCatalogFixtures.commitCommentLinks())
                .commit(CommonCatalogFixtures.commit())
                .additionalProperties(Map.of())
                .build();
    }
}
