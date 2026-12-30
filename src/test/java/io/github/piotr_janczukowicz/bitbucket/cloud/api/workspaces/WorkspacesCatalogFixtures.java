package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhookSubscriptionEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhookSubscriptionSubjectType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class WorkspacesCatalogFixtures {

    private WorkspacesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketCreateWorkspaceHookPayload createWorkspaceHookPayload() {
        return BitbucketCreateWorkspaceHookPayloadBuilder.builder()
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

    public static BitbucketGetWorkspaceSystemGpgPublicKeyResponse getWorkspaceSystemGpgPublicKeyResponse() {
        return BitbucketGetWorkspaceSystemGpgPublicKeyResponseBuilder.builder()
                .values(List.of(getWorkspaceSystemGpgPublicKeyResponseValue()))
                .build();
    }

    public static BitbucketGetWorkspaceSystemGpgPublicKeyResponseValue getWorkspaceSystemGpgPublicKeyResponseValue() {
        return BitbucketGetWorkspaceSystemGpgPublicKeyResponseValueBuilder.builder()
                .type("type")
                .key("key")
                .fingerprint("fingerprint")
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .expiresOn(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static BitbucketListAllRepositoryPermissionsForWorkspaceFilter
            listAllRepositoryPermissionsForWorkspaceFilter() {
        return BitbucketListAllRepositoryPermissionsForWorkspaceFilterBuilder.builder()
                .q("q")
                .sort("sort")
                .build();
    }

    public static BitbucketListRepositoryPermissionsForWorkspaceFilter listRepositoryPermissionsForWorkspaceFilter() {
        return BitbucketListRepositoryPermissionsForWorkspaceFilterBuilder.builder()
                .q("q")
                .sort("sort")
                .build();
    }

    public static BitbucketListUserPermissionsInWorkspaceFilter listUserPermissionsInWorkspaceFilter() {
        return BitbucketListUserPermissionsInWorkspaceFilterBuilder.builder()
                .q("q")
                .build();
    }

    public static BitbucketListUsersInWorkspaceFilter listUsersInWorkspaceFilter() {
        return BitbucketListUsersInWorkspaceFilterBuilder.builder().q("q").build();
    }

    public static BitbucketListWorkspacePullRequestsForUserFilter listWorkspacePullRequestsForUserFilter() {
        return BitbucketListWorkspacePullRequestsForUserFilterBuilder.builder()
                .state(List.of(BitbucketListWorkspacePullRequestsForUserState.OPEN))
                .q("q")
                .sort("sort")
                .build();
    }

    public static BitbucketListWorkspacesForCurrentUserFilter listWorkspacesForCurrentUserFilter() {
        return BitbucketListWorkspacesForCurrentUserFilterBuilder.builder()
                .q("q")
                .sort("sort")
                .administrator(true)
                .build();
    }

    public static BitbucketPaginatedProjects paginatedProjects() {
        return BitbucketPaginatedProjectsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(CommonCatalogFixtures.project()))
                .build();
    }

    public static BitbucketPaginatedWorkspaceAccess paginatedWorkspaceAccess() {
        return BitbucketPaginatedWorkspaceAccessBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(workspaceAccess()))
                .build();
    }

    public static BitbucketPaginatedWorkspaceMemberships paginatedWorkspaceMemberships() {
        return BitbucketPaginatedWorkspaceMembershipsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(workspaceMembership()))
                .build();
    }

    public static BitbucketSearchCodeConfig searchCodeConfig() {
        return BitbucketSearchCodeConfigBuilder.builder().maxResults(1).build();
    }

    public static BitbucketSearchCodePagination searchCodePagination() {
        return BitbucketSearchCodePaginationBuilder.builder()
                .nextCursor("next_cursor")
                .build();
    }

    public static BitbucketSearchCodePayload searchCodePayload() {
        return BitbucketSearchCodePayloadBuilder.builder()
                .query(searchCodeQuery())
                .config(searchCodeConfig())
                .requestId("request_id")
                .pagination(searchCodePagination())
                .build();
    }

    public static BitbucketSearchCodeQuery searchCodeQuery() {
        return BitbucketSearchCodeQueryBuilder.builder()
                .searchTerm("search_term")
                .filters(Map.of("key", "value"))
                .build();
    }

    public static BitbucketSearchCodeResponse searchCodeResponse() {
        return BitbucketSearchCodeResponseBuilder.builder()
                .id("id")
                .pagination(searchCodeResponsePagination())
                .repositories(List.of(searchCodeResponseRepository()))
                .matchedFiles(List.of(searchCodeResponseMatchedFile()))
                .metadata(searchCodeResponseMetadata())
                .build();
    }

    public static BitbucketSearchCodeResponseMatchedFile searchCodeResponseMatchedFile() {
        return BitbucketSearchCodeResponseMatchedFileBuilder.builder()
                .path("path")
                .name("name")
                .language("language")
                .url("url")
                .repositoryId("repositoryId")
                .version("version")
                .branchOrTagName("branch_or_tag_name")
                .isDefaultBranch(true)
                .matchedChunks(List.of(searchCodeResponseMatchedFileMatchedChunk()))
                .build();
    }

    public static BitbucketSearchCodeResponseMatchedFileMatchedChunk searchCodeResponseMatchedFileMatchedChunk() {
        return BitbucketSearchCodeResponseMatchedFileMatchedChunkBuilder.builder()
                .sourceCode("source_code")
                .lineRange(searchCodeResponseMatchedFileMatchedChunkLineRange())
                .matchedLineNumbers(List.of(1))
                .matchedRanges(List.of(List.of(1)))
                .build();
    }

    public static BitbucketSearchCodeResponseMatchedFileMatchedChunkLineRange
            searchCodeResponseMatchedFileMatchedChunkLineRange() {
        return BitbucketSearchCodeResponseMatchedFileMatchedChunkLineRangeBuilder.builder()
                .start(1)
                .end(1)
                .build();
    }

    public static BitbucketSearchCodeResponseMetadata searchCodeResponseMetadata() {
        return BitbucketSearchCodeResponseMetadataBuilder.builder()
                .totalCount(1)
                .build();
    }

    public static BitbucketSearchCodeResponsePagination searchCodeResponsePagination() {
        return BitbucketSearchCodeResponsePaginationBuilder.builder()
                .nextCursor("next_cursor")
                .hasMore(true)
                .build();
    }

    public static BitbucketSearchCodeResponseRepository searchCodeResponseRepository() {
        return BitbucketSearchCodeResponseRepositoryBuilder.builder()
                .url("url")
                .host("host")
                .ns("ns")
                .name("name")
                .build();
    }

    public static BitbucketUpdateWorkspaceHookPayload updateWorkspaceHookPayload() {
        return BitbucketUpdateWorkspaceHookPayloadBuilder.builder()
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

    public static BitbucketWorkspaceAccess workspaceAccess() {
        return BitbucketWorkspaceAccessBuilder.builder()
                .type("type")
                .administrator(true)
                .workspace(workspaceBase())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketWorkspaceBase workspaceBase() {
        return BitbucketWorkspaceBaseBuilder.builder()
                .type("type")
                .links(workspaceBaseLinks())
                .uuid("uuid")
                .slug("slug")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketWorkspaceBaseLinks workspaceBaseLinks() {
        return BitbucketWorkspaceBaseLinksBuilder.builder()
                .avatar(workspaceBaseLinksAvatar())
                .self(workspaceBaseLinksSelf())
                .build();
    }

    public static BitbucketWorkspaceBaseLinksAvatar workspaceBaseLinksAvatar() {
        return BitbucketWorkspaceBaseLinksAvatarBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketWorkspaceBaseLinksSelf workspaceBaseLinksSelf() {
        return BitbucketWorkspaceBaseLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketWorkspaceMembership workspaceMembership() {
        return BitbucketWorkspaceMembershipBuilder.builder()
                .type("type")
                .links(workspaceMembershipLinks())
                .user(CommonCatalogFixtures.account())
                .workspace(CommonCatalogFixtures.workspace())
                .permission(BitbucketWorkspaceMembershipPermission.OWNER)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketWorkspaceMembershipLinks workspaceMembershipLinks() {
        return BitbucketWorkspaceMembershipLinksBuilder.builder()
                .self(workspaceMembershipLinksSelf())
                .build();
    }

    public static BitbucketWorkspaceMembershipLinksSelf workspaceMembershipLinksSelf() {
        return BitbucketWorkspaceMembershipLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }
}
