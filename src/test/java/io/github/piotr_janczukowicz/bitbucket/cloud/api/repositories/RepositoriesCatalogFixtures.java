package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepositoryForkPolicy;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepositoryScm;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhookSubscriptionEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhookSubscriptionSubjectType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class RepositoriesCatalogFixtures {

    private RepositoriesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketCreateRepositoryForkPayload createRepositoryForkPayload() {
        return BitbucketCreateRepositoryForkPayloadBuilder.builder()
                .type("type")
                .links(CommonCatalogFixtures.repositoryLinks())
                .uuid("uuid")
                .fullName("full_name")
                .isPrivate(true)
                .parent(CommonCatalogFixtures.repository())
                .scm(BitbucketRepositoryScm.GIT)
                .owner(CommonCatalogFixtures.account())
                .name("name")
                .description("description")
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .size(3_000_000_000L)
                .language("language")
                .hasIssues(true)
                .hasWiki(true)
                .forkPolicy(BitbucketRepositoryForkPolicy.ALLOW_FORKS)
                .enforcedSignedCommits(true)
                .project(CommonCatalogFixtures.project())
                .mainbranch(CommonCatalogFixtures.branch())
                .workspace(CommonCatalogFixtures.workspace())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCreateRepositoryHookPayload createRepositoryHookPayload() {
        return BitbucketCreateRepositoryHookPayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .url("url")
                .description("description")
                .subjectType(BitbucketWebhookSubscriptionSubjectType.REPOSITORY)
                .subject(CommonCatalogFixtures.repository())
                .active(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .events(List.of(BitbucketWebhookSubscriptionEvent.ISSUE_COMMENT_CREATED))
                .secretSet(true)
                .secret("secret")
                .links(CommonCatalogFixtures.webhooksSubscriptionLinks())
                .skipCertVerification(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCreateRepositoryPayload createRepositoryPayload() {
        return BitbucketCreateRepositoryPayloadBuilder.builder()
                .type("type")
                .links(CommonCatalogFixtures.repositoryLinks())
                .uuid("uuid")
                .fullName("full_name")
                .isPrivate(true)
                .parent(CommonCatalogFixtures.repository())
                .scm(BitbucketRepositoryScm.GIT)
                .owner(CommonCatalogFixtures.account())
                .name("name")
                .description("description")
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .size(3_000_000_000L)
                .language("language")
                .hasIssues(true)
                .hasWiki(true)
                .forkPolicy(BitbucketRepositoryForkPolicy.ALLOW_FORKS)
                .enforcedSignedCommits(true)
                .project(CommonCatalogFixtures.project())
                .mainbranch(CommonCatalogFixtures.branch())
                .workspace(CommonCatalogFixtures.workspace())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketDeleteRepositoryFilter deleteRepositoryFilter() {
        return BitbucketDeleteRepositoryFilterBuilder.builder()
                .redirectTo("redirect_to")
                .build();
    }

    public static BitbucketListRepositoriesInWorkspaceFilter listRepositoriesInWorkspaceFilter() {
        return BitbucketListRepositoriesInWorkspaceFilterBuilder.builder()
                .role(BitbucketListRepositoriesInWorkspaceRole.ADMIN)
                .q("q")
                .sort("sort")
                .build();
    }

    public static BitbucketListRepositoryForksFilter listRepositoryForksFilter() {
        return BitbucketListRepositoryForksFilterBuilder.builder()
                .role(BitbucketListRepositoryForksRole.ADMIN)
                .q("q")
                .sort("sort")
                .build();
    }

    public static BitbucketListRepositoryPermissionsInWorkspaceForUserFilter
            listRepositoryPermissionsInWorkspaceForUserFilter() {
        return BitbucketListRepositoryPermissionsInWorkspaceForUserFilterBuilder.builder()
                .q("q")
                .sort("sort")
                .build();
    }

    public static BitbucketPaginatedRepositories paginatedRepositories() {
        return BitbucketPaginatedRepositoriesBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(CommonCatalogFixtures.repository()))
                .build();
    }

    public static BitbucketPaginatedRepositoryGroupPermissions paginatedRepositoryGroupPermissions() {
        return BitbucketPaginatedRepositoryGroupPermissionsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(repositoryGroupPermission()))
                .build();
    }

    public static BitbucketPaginatedRepositoryUserPermissions paginatedRepositoryUserPermissions() {
        return BitbucketPaginatedRepositoryUserPermissionsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(repositoryUserPermission()))
                .build();
    }

    public static BitbucketRepositoryGroupPermission repositoryGroupPermission() {
        return BitbucketRepositoryGroupPermissionBuilder.builder()
                .type("type")
                .links(repositoryGroupPermissionLinks())
                .permission(BitbucketRepositoryGroupPermissionLevel.READ)
                .group(CommonCatalogFixtures.group())
                .repository(CommonCatalogFixtures.repository())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketRepositoryGroupPermissionLinks repositoryGroupPermissionLinks() {
        return BitbucketRepositoryGroupPermissionLinksBuilder.builder()
                .self(repositoryGroupPermissionLinksSelf())
                .build();
    }

    public static BitbucketRepositoryGroupPermissionLinksSelf repositoryGroupPermissionLinksSelf() {
        return BitbucketRepositoryGroupPermissionLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketRepositoryInheritanceState repositoryInheritanceState() {
        return BitbucketRepositoryInheritanceStateBuilder.builder()
                .defaultMergeStrategy(true)
                .branchingModel(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketRepositoryUserPermission repositoryUserPermission() {
        return BitbucketRepositoryUserPermissionBuilder.builder()
                .type("type")
                .permission(BitbucketRepositoryUserPermissionLevel.READ)
                .user(CommonCatalogFixtures.user())
                .repository(CommonCatalogFixtures.repository())
                .links(repositoryUserPermissionLinks())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketRepositoryUserPermissionLinks repositoryUserPermissionLinks() {
        return BitbucketRepositoryUserPermissionLinksBuilder.builder()
                .self(repositoryUserPermissionLinksSelf())
                .build();
    }

    public static BitbucketRepositoryUserPermissionLinksSelf repositoryUserPermissionLinksSelf() {
        return BitbucketRepositoryUserPermissionLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketUpdateExplicitGroupPermissionForRepositoryPayload
            updateExplicitGroupPermissionForRepositoryPayload() {
        return BitbucketUpdateExplicitGroupPermissionForRepositoryPayloadBuilder.builder()
                .permission(BitbucketUpdateExplicitGroupPermissionForRepositoryPermission.READ)
                .build();
    }

    public static BitbucketUpdateExplicitUserPermissionForRepositoryPayload
            updateExplicitUserPermissionForRepositoryPayload() {
        return BitbucketUpdateExplicitUserPermissionForRepositoryPayloadBuilder.builder()
                .permission(BitbucketUpdateExplicitGroupPermissionForRepositoryPermission.READ)
                .build();
    }

    public static BitbucketUpdateRepositoryHookPayload updateRepositoryHookPayload() {
        return BitbucketUpdateRepositoryHookPayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .url("url")
                .description("description")
                .subjectType(BitbucketWebhookSubscriptionSubjectType.REPOSITORY)
                .subject(CommonCatalogFixtures.repository())
                .active(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .events(List.of(BitbucketWebhookSubscriptionEvent.ISSUE_COMMENT_CREATED))
                .secretSet(true)
                .secret("secret")
                .links(CommonCatalogFixtures.webhooksSubscriptionLinks())
                .skipCertVerification(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdateRepositoryPayload updateRepositoryPayload() {
        return BitbucketUpdateRepositoryPayloadBuilder.builder()
                .type("type")
                .links(CommonCatalogFixtures.repositoryLinks())
                .uuid("uuid")
                .fullName("full_name")
                .isPrivate(true)
                .parent(CommonCatalogFixtures.repository())
                .scm(BitbucketRepositoryScm.GIT)
                .owner(CommonCatalogFixtures.account())
                .name("name")
                .description("description")
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .size(3_000_000_000L)
                .language("language")
                .hasIssues(true)
                .hasWiki(true)
                .forkPolicy(BitbucketRepositoryForkPolicy.ALLOW_FORKS)
                .enforcedSignedCommits(true)
                .project(CommonCatalogFixtures.project())
                .mainbranch(CommonCatalogFixtures.branch())
                .workspace(CommonCatalogFixtures.workspace())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdateRepositorySettingsInheritancePayload updateRepositorySettingsInheritancePayload() {
        return BitbucketUpdateRepositorySettingsInheritancePayloadBuilder.builder()
                .defaultMergeStrategy(true)
                .branchingModel(true)
                .additionalProperties(Map.of())
                .build();
    }
}
