package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetScm;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class SnippetsCatalogFixtures {

    private SnippetsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketCreateSnippetCommentPayload createSnippetCommentPayload() {
        return BitbucketCreateSnippetCommentPayloadBuilder.builder()
                .type("type")
                .id(3_000_000_000L)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .content(CommonCatalogFixtures.snippetCommentContent())
                .user(CommonCatalogFixtures.account())
                .deleted(true)
                .parent(CommonCatalogFixtures.snippetComment())
                .inline(CommonCatalogFixtures.snippetCommentInline())
                .links(CommonCatalogFixtures.snippetCommentLinks())
                .snippet(CommonCatalogFixtures.snippet())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCreateSnippetForWorkspacePayload createSnippetForWorkspacePayload() {
        return BitbucketCreateSnippetForWorkspacePayloadBuilder.builder()
                .type("type")
                .id("id")
                .title("title")
                .scm(BitbucketSnippetScm.GIT)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .owner(CommonCatalogFixtures.account())
                .creator(CommonCatalogFixtures.account())
                .isPrivate(true)
                .files(Map.of("key", CommonCatalogFixtures.snippetFile()))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCreateSnippetPayload createSnippetPayload() {
        return BitbucketCreateSnippetPayloadBuilder.builder()
                .type("type")
                .id("id")
                .title("title")
                .scm(BitbucketSnippetScm.GIT)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .owner(CommonCatalogFixtures.account())
                .creator(CommonCatalogFixtures.account())
                .isPrivate(true)
                .files(Map.of("key", CommonCatalogFixtures.snippetFile()))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketGetSnippetChangesBetweenVersionsFilter getSnippetChangesBetweenVersionsFilter() {
        return BitbucketGetSnippetChangesBetweenVersionsFilterBuilder.builder()
                .path("path")
                .build();
    }

    public static BitbucketListSnippetCommentsFilter listSnippetCommentsFilter() {
        return BitbucketListSnippetCommentsFilterBuilder.builder().sort("sort").build();
    }

    public static BitbucketListSnippetsInWorkspaceFilter listSnippetsInWorkspaceFilter() {
        return BitbucketListSnippetsInWorkspaceFilterBuilder.builder()
                .role(BitbucketListSnippetsInWorkspaceRole.OWNER)
                .build();
    }

    public static BitbucketPaginatedSnippetComments paginatedSnippetComments() {
        return BitbucketPaginatedSnippetCommentsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(CommonCatalogFixtures.snippetComment()))
                .build();
    }

    public static BitbucketPaginatedSnippetCommits paginatedSnippetCommits() {
        return BitbucketPaginatedSnippetCommitsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(CommonCatalogFixtures.snippetCommit()))
                .build();
    }

    public static BitbucketPaginatedSnippets paginatedSnippets() {
        return BitbucketPaginatedSnippetsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(CommonCatalogFixtures.snippet()))
                .build();
    }

    public static BitbucketUpdatePreviousRevisionOfSnippetPayload updatePreviousRevisionOfSnippetPayload() {
        return BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder.builder()
                .type("type")
                .id("id")
                .title("title")
                .scm(BitbucketSnippetScm.GIT)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .owner(CommonCatalogFixtures.account())
                .creator(CommonCatalogFixtures.account())
                .isPrivate(true)
                .files(Map.of("key", CommonCatalogFixtures.snippetFile()))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdateSnippetCommentPayload updateSnippetCommentPayload() {
        return BitbucketUpdateSnippetCommentPayloadBuilder.builder()
                .type("type")
                .id(3_000_000_000L)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .content(CommonCatalogFixtures.snippetCommentContent())
                .user(CommonCatalogFixtures.account())
                .deleted(true)
                .parent(CommonCatalogFixtures.snippetComment())
                .inline(CommonCatalogFixtures.snippetCommentInline())
                .links(CommonCatalogFixtures.snippetCommentLinks())
                .snippet(CommonCatalogFixtures.snippet())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdateSnippetPayload updateSnippetPayload() {
        return BitbucketUpdateSnippetPayloadBuilder.builder()
                .type("type")
                .id("id")
                .title("title")
                .scm(BitbucketSnippetScm.GIT)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .owner(CommonCatalogFixtures.account())
                .creator(CommonCatalogFixtures.account())
                .isPrivate(true)
                .files(Map.of("key", CommonCatalogFixtures.snippetFile()))
                .additionalProperties(Map.of())
                .build();
    }
}
