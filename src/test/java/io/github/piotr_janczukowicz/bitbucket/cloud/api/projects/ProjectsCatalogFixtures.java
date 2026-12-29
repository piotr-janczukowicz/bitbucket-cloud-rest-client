package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class ProjectsCatalogFixtures {

    private ProjectsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketCreateProjectPayload createProjectPayload() {
        return BitbucketCreateProjectPayloadBuilder.builder()
                .type("type")
                .links(CommonCatalogFixtures.projectLinks())
                .uuid("uuid")
                .key("key")
                .owner(CommonCatalogFixtures.team())
                .name("name")
                .description("description")
                .isPrivate(true)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .hasPubliclyVisibleRepos(true)
                .enforcedSignedCommits(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPaginatedProjectGroupPermissions paginatedProjectGroupPermissions() {
        return BitbucketPaginatedProjectGroupPermissionsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(projectGroupPermission()))
                .build();
    }

    public static BitbucketPaginatedProjectUserPermissions paginatedProjectUserPermissions() {
        return BitbucketPaginatedProjectUserPermissionsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(projectUserPermission()))
                .build();
    }

    public static BitbucketProjectGroupPermission projectGroupPermission() {
        return BitbucketProjectGroupPermissionBuilder.builder()
                .type("type")
                .links(projectGroupPermissionLinks())
                .permission(BitbucketProjectGroupPermissionLevel.READ)
                .group(CommonCatalogFixtures.group())
                .project(CommonCatalogFixtures.project())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketProjectGroupPermissionLinks projectGroupPermissionLinks() {
        return BitbucketProjectGroupPermissionLinksBuilder.builder()
                .self(projectGroupPermissionLinksSelf())
                .build();
    }

    public static BitbucketProjectGroupPermissionLinksSelf projectGroupPermissionLinksSelf() {
        return BitbucketProjectGroupPermissionLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketProjectUserPermission projectUserPermission() {
        return BitbucketProjectUserPermissionBuilder.builder()
                .type("type")
                .links(projectUserPermissionLinks())
                .permission(BitbucketProjectUserPermissionLevel.READ)
                .user(CommonCatalogFixtures.user())
                .project(CommonCatalogFixtures.project())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketProjectUserPermissionLinks projectUserPermissionLinks() {
        return BitbucketProjectUserPermissionLinksBuilder.builder()
                .self(projectUserPermissionLinksSelf())
                .build();
    }

    public static BitbucketProjectUserPermissionLinksSelf projectUserPermissionLinksSelf() {
        return BitbucketProjectUserPermissionLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketUpdateExplicitGroupPermissionForProjectPayload
            updateExplicitGroupPermissionForProjectPayload() {
        return BitbucketUpdateExplicitGroupPermissionForProjectPayloadBuilder.builder()
                .permission(BitbucketUpdateExplicitGroupPermissionForProjectPermission.READ)
                .build();
    }

    public static BitbucketUpdateExplicitUserPermissionForProjectPayload
            updateExplicitUserPermissionForProjectPayload() {
        return BitbucketUpdateExplicitUserPermissionForProjectPayloadBuilder.builder()
                .permission(BitbucketUpdateExplicitGroupPermissionForProjectPermission.READ)
                .build();
    }

    public static BitbucketUpdateProjectPayload updateProjectPayload() {
        return BitbucketUpdateProjectPayloadBuilder.builder()
                .type("type")
                .links(CommonCatalogFixtures.projectLinks())
                .uuid("uuid")
                .key("key")
                .owner(CommonCatalogFixtures.team())
                .name("name")
                .description("description")
                .isPrivate(true)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .hasPubliclyVisibleRepos(true)
                .enforcedSignedCommits(true)
                .additionalProperties(Map.of())
                .build();
    }
}
