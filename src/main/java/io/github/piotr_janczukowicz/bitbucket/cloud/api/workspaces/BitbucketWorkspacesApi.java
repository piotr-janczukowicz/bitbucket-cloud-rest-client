package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketListSpec;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketResourceApi;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketApiException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedPullRequests;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedRepositoryPermissions;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedWebhookSubscriptions;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketProject;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepositoryPermission;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhookSubscription;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWorkspace;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;

public final class BitbucketWorkspacesApi extends BitbucketResourceApi {
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_UID = "uid";
    private static final String PARAM_WORKSPACE = "workspace";
    private static final PathTemplate LIST_WORKSPACES_FOR_CURRENT_USER = PathTemplate.of("/user/workspaces");
    private static final PathTemplate GET_USER_PERMISSION_ON_WORKSPACE =
            PathTemplate.of("/user/workspaces/{workspace}/permission");
    private static final PathTemplate GET_WORKSPACE = PathTemplate.of("/workspaces/{workspace}");
    private static final PathTemplate SEARCH_CODE = PathTemplate.of("/workspaces/{workspace}/codesearch");
    private static final PathTemplate LIST_WORKSPACE_HOOKS = PathTemplate.of("/workspaces/{workspace}/hooks");
    private static final PathTemplate GET_WORKSPACE_HOOK = PathTemplate.of("/workspaces/{workspace}/hooks/{uid}");
    private static final PathTemplate LIST_USERS_IN_WORKSPACE = PathTemplate.of("/workspaces/{workspace}/members");
    private static final PathTemplate GET_USER_MEMBERSHIP_FOR_WORKSPACE =
            PathTemplate.of("/workspaces/{workspace}/members/{member}");
    private static final PathTemplate LIST_USER_PERMISSIONS_IN_WORKSPACE =
            PathTemplate.of("/workspaces/{workspace}/permissions");
    private static final PathTemplate LIST_ALL_REPOSITORY_PERMISSIONS_FOR_WORK =
            PathTemplate.of("/workspaces/{workspace}/permissions/repositories");
    private static final PathTemplate LIST_REPOSITORY_PERMISSIONS_FOR_WORKSPAC =
            PathTemplate.of("/workspaces/{workspace}/permissions/repositories/{repo_slug}");
    private static final PathTemplate LIST_PROJECTS = PathTemplate.of("/workspaces/{workspace}/projects");
    private static final PathTemplate LIST_WORKSPACE_PULL_REQUESTS_FOR_USER =
            PathTemplate.of("/workspaces/{workspace}/pullrequests/{selected_user}");
    private static final PathTemplate GET_WORKSPACE_SYSTEM_GPG_PUBLIC_KEY =
            PathTemplate.of("/workspaces/{workspace}/settings/gpg/public-key");
    private static final BitbucketListSpec<BitbucketWorkspaceAccess> PAGINATED_WORKSPACE_ACCESS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedWorkspaceAccess.class),
                    BitbucketPaginatedWorkspaceAccess::values,
                    BitbucketPaginatedWorkspaceAccess::next,
                    BitbucketPaginatedWorkspaceAccess::size);
    private static final BitbucketListSpec<BitbucketWebhookSubscription> PAGINATED_WEBHOOK_SUBSCRIPTIONS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedWebhookSubscriptions.class),
                    BitbucketPaginatedWebhookSubscriptions::values,
                    BitbucketPaginatedWebhookSubscriptions::next,
                    w -> null);
    private static final BitbucketListSpec<BitbucketWorkspaceMembership> PAGINATED_WORKSPACE_MEMBERSHIPS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedWorkspaceMemberships.class),
                    BitbucketPaginatedWorkspaceMemberships::values,
                    BitbucketPaginatedWorkspaceMemberships::next,
                    BitbucketPaginatedWorkspaceMemberships::size);
    private static final BitbucketListSpec<BitbucketRepositoryPermission> PAGINATED_REPOSITORY_PERMISSIONS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedRepositoryPermissions.class),
                    BitbucketPaginatedRepositoryPermissions::values,
                    BitbucketPaginatedRepositoryPermissions::next,
                    BitbucketPaginatedRepositoryPermissions::size);
    private static final BitbucketListSpec<BitbucketProject> PAGINATED_PROJECTS_PAGE_SPEC = BitbucketListSpec.cloud(
            JsonTypes.of(BitbucketPaginatedProjects.class),
            BitbucketPaginatedProjects::values,
            BitbucketPaginatedProjects::next,
            BitbucketPaginatedProjects::size);
    private static final BitbucketListSpec<BitbucketPullRequest> PAGINATED_PULL_REQUESTS_PAGE_MAX_50_SPEC =
            BitbucketListSpec.cloud(
                            JsonTypes.of(BitbucketPaginatedPullRequests.class),
                            BitbucketPaginatedPullRequests::values,
                            BitbucketPaginatedPullRequests::next,
                            BitbucketPaginatedPullRequests::size)
                    .withMaxPerPage(50);

    public BitbucketWorkspacesApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * List workspaces for current user ({@code GET /user/workspaces}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketWorkspaceAccess> listWorkspacesForCurrentUser() throws IOException {
        return listWorkspacesForCurrentUser(
                BitbucketListWorkspacesForCurrentUserFilter.empty(), BitbucketPageRequest.byPage());
    }

    /**
     * List workspaces for current user ({@code GET /user/workspaces}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketWorkspaceAccess> listWorkspacesForCurrentUser(final BitbucketPageRequest request)
            throws IOException {
        return listWorkspacesForCurrentUser(BitbucketListWorkspacesForCurrentUserFilter.empty(), request);
    }

    /**
     * List workspaces for current user ({@code GET /user/workspaces}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketWorkspaceAccess> listWorkspacesForCurrentUser(
            final BitbucketListWorkspacesForCurrentUserFilter filter) throws IOException {
        return listWorkspacesForCurrentUser(filter, BitbucketPageRequest.byPage());
    }

    /**
     * List workspaces for current user ({@code GET /user/workspaces}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketWorkspaceAccess> listWorkspacesForCurrentUser(
            final BitbucketListWorkspacesForCurrentUserFilter filter, final BitbucketPageRequest request)
            throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_WORKSPACES_FOR_CURRENT_USER,
                filter.toQueryParameters(),
                request,
                PAGINATED_WORKSPACE_ACCESS_PAGE_SPEC);
    }

    /**
     * Get user permission on workspace ({@code GET /user/workspaces/{workspace}/permission}).
     *
     * @param workspace the workspace
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketWorkspaceMembership> getUserPermissionOnWorkspace(final String workspace)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        return caller.find(get(GET_USER_PERMISSION_ON_WORKSPACE, workspace), BitbucketWorkspaceMembership.class);
    }

    /**
     * Get workspace ({@code GET /workspaces/{workspace}}).
     *
     * @param workspace the workspace
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketWorkspace> getWorkspace(final String workspace) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        return caller.find(get(GET_WORKSPACE, workspace), BitbucketWorkspace.class);
    }

    /**
     * Search code ({@code POST /workspaces/{workspace}/codesearch}).
     *
     * @param workspace the workspace
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketSearchCodeResponse searchCode(final String workspace, final BitbucketSearchCodePayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(SEARCH_CODE, workspace), payload), BitbucketSearchCodeResponse.class);
    }

    /**
     * List workspace hooks ({@code GET /workspaces/{workspace}/hooks}).
     *
     * @param workspace the workspace
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketWebhookSubscription> listWorkspaceHooks(final String workspace) throws IOException {
        return listWorkspaceHooks(workspace, BitbucketPageRequest.byPage());
    }

    /**
     * List workspace hooks ({@code GET /workspaces/{workspace}/hooks}).
     *
     * @param workspace the workspace
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketWebhookSubscription> listWorkspaceHooks(
            final String workspace, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_WORKSPACE_HOOKS, Map.of(), request, PAGINATED_WEBHOOK_SUBSCRIPTIONS_PAGE_SPEC, workspace);
    }

    /**
     * Create workspace hook ({@code POST /workspaces/{workspace}/hooks}).
     *
     * @param workspace the workspace
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketWebhookSubscription createWorkspaceHook(
            final String workspace, final BitbucketCreateWorkspaceHookPayload payload) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_WORKSPACE_HOOKS, workspace), payload), BitbucketWebhookSubscription.class);
    }

    /**
     * Get workspace hook ({@code GET /workspaces/{workspace}/hooks/{uid}}).
     *
     * @param workspace the workspace
     * @param uid the uid
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} or {@code uid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketWebhookSubscription> getWorkspaceHook(final String workspace, final String uid)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(uid, PARAM_UID);
        return caller.find(get(GET_WORKSPACE_HOOK, workspace, uid), BitbucketWebhookSubscription.class);
    }

    /**
     * Update workspace hook ({@code PUT /workspaces/{workspace}/hooks/{uid}}).
     *
     * @param workspace the workspace
     * @param uid the uid
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code uid} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketWebhookSubscription updateWorkspaceHook(
            final String workspace, final String uid, final BitbucketUpdateWorkspaceHookPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(uid, PARAM_UID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_WORKSPACE_HOOK, workspace, uid), payload), BitbucketWebhookSubscription.class);
    }

    /**
     * Delete workspace hook ({@code DELETE /workspaces/{workspace}/hooks/{uid}}).
     *
     * @param workspace the workspace
     * @param uid the uid
     * @throws IllegalArgumentException if {@code workspace} or {@code uid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteWorkspaceHook(final String workspace, final String uid) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(uid, PARAM_UID);
        caller.send(delete(GET_WORKSPACE_HOOK, workspace, uid));
    }

    /**
     * List users in workspace ({@code GET /workspaces/{workspace}/members}).
     *
     * @param workspace the workspace
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketWorkspaceMembership> listUsersInWorkspace(final String workspace) throws IOException {
        return listUsersInWorkspace(
                workspace, BitbucketListUsersInWorkspaceFilter.empty(), BitbucketPageRequest.byPage());
    }

    /**
     * List users in workspace ({@code GET /workspaces/{workspace}/members}).
     *
     * @param workspace the workspace
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketWorkspaceMembership> listUsersInWorkspace(
            final String workspace, final BitbucketPageRequest request) throws IOException {
        return listUsersInWorkspace(workspace, BitbucketListUsersInWorkspaceFilter.empty(), request);
    }

    /**
     * List users in workspace ({@code GET /workspaces/{workspace}/members}).
     *
     * @param workspace the workspace
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketWorkspaceMembership> listUsersInWorkspace(
            final String workspace, final BitbucketListUsersInWorkspaceFilter filter) throws IOException {
        return listUsersInWorkspace(workspace, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List users in workspace ({@code GET /workspaces/{workspace}/members}).
     *
     * @param workspace the workspace
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketWorkspaceMembership> listUsersInWorkspace(
            final String workspace,
            final BitbucketListUsersInWorkspaceFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_USERS_IN_WORKSPACE,
                filter.toQueryParameters(),
                request,
                PAGINATED_WORKSPACE_MEMBERSHIPS_PAGE_SPEC,
                workspace);
    }

    /**
     * Get user membership for workspace ({@code GET /workspaces/{workspace}/members/{member}}).
     *
     * @param workspace the workspace
     * @param member the member
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} or {@code member} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketWorkspaceMembership> getUserMembershipForWorkspace(
            final String workspace, final String member) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(member, "member");
        return caller.find(
                get(GET_USER_MEMBERSHIP_FOR_WORKSPACE, workspace, member), BitbucketWorkspaceMembership.class);
    }

    /**
     * List user permissions in workspace ({@code GET /workspaces/{workspace}/permissions}).
     *
     * @param workspace the workspace
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketWorkspaceMembership> listUserPermissionsInWorkspace(final String workspace)
            throws IOException {
        return listUserPermissionsInWorkspace(
                workspace, BitbucketListUserPermissionsInWorkspaceFilter.empty(), BitbucketPageRequest.byPage());
    }

    /**
     * List user permissions in workspace ({@code GET /workspaces/{workspace}/permissions}).
     *
     * @param workspace the workspace
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketWorkspaceMembership> listUserPermissionsInWorkspace(
            final String workspace, final BitbucketPageRequest request) throws IOException {
        return listUserPermissionsInWorkspace(
                workspace, BitbucketListUserPermissionsInWorkspaceFilter.empty(), request);
    }

    /**
     * List user permissions in workspace ({@code GET /workspaces/{workspace}/permissions}).
     *
     * @param workspace the workspace
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketWorkspaceMembership> listUserPermissionsInWorkspace(
            final String workspace, final BitbucketListUserPermissionsInWorkspaceFilter filter) throws IOException {
        return listUserPermissionsInWorkspace(workspace, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List user permissions in workspace ({@code GET /workspaces/{workspace}/permissions}).
     *
     * @param workspace the workspace
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketWorkspaceMembership> listUserPermissionsInWorkspace(
            final String workspace,
            final BitbucketListUserPermissionsInWorkspaceFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_USER_PERMISSIONS_IN_WORKSPACE,
                filter.toQueryParameters(),
                request,
                PAGINATED_WORKSPACE_MEMBERSHIPS_PAGE_SPEC,
                workspace);
    }

    /**
     * List all repository permissions for workspace ({@code GET /workspaces/{workspace}/permissions/repositories}).
     *
     * @param workspace the workspace
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketRepositoryPermission> listAllRepositoryPermissionsForWorkspace(final String workspace)
            throws IOException {
        return listAllRepositoryPermissionsForWorkspace(
                workspace,
                BitbucketListAllRepositoryPermissionsForWorkspaceFilter.empty(),
                BitbucketPageRequest.byPage());
    }

    /**
     * List all repository permissions for workspace ({@code GET /workspaces/{workspace}/permissions/repositories}).
     *
     * @param workspace the workspace
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketRepositoryPermission> listAllRepositoryPermissionsForWorkspace(
            final String workspace, final BitbucketPageRequest request) throws IOException {
        return listAllRepositoryPermissionsForWorkspace(
                workspace, BitbucketListAllRepositoryPermissionsForWorkspaceFilter.empty(), request);
    }

    /**
     * List all repository permissions for workspace ({@code GET /workspaces/{workspace}/permissions/repositories}).
     *
     * @param workspace the workspace
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketRepositoryPermission> listAllRepositoryPermissionsForWorkspace(
            final String workspace, final BitbucketListAllRepositoryPermissionsForWorkspaceFilter filter)
            throws IOException {
        return listAllRepositoryPermissionsForWorkspace(workspace, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List all repository permissions for workspace ({@code GET /workspaces/{workspace}/permissions/repositories}).
     *
     * @param workspace the workspace
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketRepositoryPermission> listAllRepositoryPermissionsForWorkspace(
            final String workspace,
            final BitbucketListAllRepositoryPermissionsForWorkspaceFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ALL_REPOSITORY_PERMISSIONS_FOR_WORK,
                filter.toQueryParameters(),
                request,
                PAGINATED_REPOSITORY_PERMISSIONS_PAGE_SPEC,
                workspace);
    }

    /**
     * List repository permissions for workspace ({@code GET
     * /workspaces/{workspace}/permissions/repositories/{repo_slug}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketRepositoryPermission> listRepositoryPermissionsForWorkspace(
            final String workspace, final String repoSlug) throws IOException {
        return listRepositoryPermissionsForWorkspace(
                workspace,
                repoSlug,
                BitbucketListRepositoryPermissionsForWorkspaceFilter.empty(),
                BitbucketPageRequest.byPage());
    }

    /**
     * List repository permissions for workspace ({@code GET
     * /workspaces/{workspace}/permissions/repositories/{repo_slug}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketRepositoryPermission> listRepositoryPermissionsForWorkspace(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        return listRepositoryPermissionsForWorkspace(
                workspace, repoSlug, BitbucketListRepositoryPermissionsForWorkspaceFilter.empty(), request);
    }

    /**
     * List repository permissions for workspace ({@code GET
     * /workspaces/{workspace}/permissions/repositories/{repo_slug}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketRepositoryPermission> listRepositoryPermissionsForWorkspace(
            final String workspace,
            final String repoSlug,
            final BitbucketListRepositoryPermissionsForWorkspaceFilter filter)
            throws IOException {
        return listRepositoryPermissionsForWorkspace(workspace, repoSlug, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List repository permissions for workspace ({@code GET
     * /workspaces/{workspace}/permissions/repositories/{repo_slug}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketRepositoryPermission> listRepositoryPermissionsForWorkspace(
            final String workspace,
            final String repoSlug,
            final BitbucketListRepositoryPermissionsForWorkspaceFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, "repoSlug");
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPOSITORY_PERMISSIONS_FOR_WORKSPAC,
                filter.toQueryParameters(),
                request,
                PAGINATED_REPOSITORY_PERMISSIONS_PAGE_SPEC,
                workspace,
                repoSlug);
    }

    /**
     * List projects ({@code GET /workspaces/{workspace}/projects}).
     *
     * @param workspace the workspace
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketProject> listProjects(final String workspace) throws IOException {
        return listProjects(workspace, BitbucketPageRequest.byPage());
    }

    /**
     * List projects ({@code GET /workspaces/{workspace}/projects}).
     *
     * @param workspace the workspace
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketProject> listProjects(final String workspace, final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_PROJECTS, Map.of(), request, PAGINATED_PROJECTS_PAGE_SPEC, workspace);
    }

    /**
     * List workspace pull requests for user ({@code GET /workspaces/{workspace}/pullrequests/{selected_user}}).
     *
     * @param workspace the workspace
     * @param selectedUser the selected user
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code selectedUser} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPullRequest> listWorkspacePullRequestsForUser(
            final String workspace, final String selectedUser) throws IOException {
        return listWorkspacePullRequestsForUser(
                workspace,
                selectedUser,
                BitbucketListWorkspacePullRequestsForUserFilter.empty(),
                BitbucketPageRequest.byPage());
    }

    /**
     * List workspace pull requests for user ({@code GET /workspaces/{workspace}/pullrequests/{selected_user}}).
     *
     * @param workspace the workspace
     * @param selectedUser the selected user
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code selectedUser} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPullRequest> listWorkspacePullRequestsForUser(
            final String workspace, final String selectedUser, final BitbucketPageRequest request) throws IOException {
        return listWorkspacePullRequestsForUser(
                workspace, selectedUser, BitbucketListWorkspacePullRequestsForUserFilter.empty(), request);
    }

    /**
     * List workspace pull requests for user ({@code GET /workspaces/{workspace}/pullrequests/{selected_user}}).
     *
     * @param workspace the workspace
     * @param selectedUser the selected user
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code selectedUser} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPullRequest> listWorkspacePullRequestsForUser(
            final String workspace,
            final String selectedUser,
            final BitbucketListWorkspacePullRequestsForUserFilter filter)
            throws IOException {
        return listWorkspacePullRequestsForUser(workspace, selectedUser, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List workspace pull requests for user ({@code GET /workspaces/{workspace}/pullrequests/{selected_user}}).
     *
     * @param workspace the workspace
     * @param selectedUser the selected user
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code selectedUser} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPullRequest> listWorkspacePullRequestsForUser(
            final String workspace,
            final String selectedUser,
            final BitbucketListWorkspacePullRequestsForUserFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(selectedUser, "selectedUser");
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return listValues(
                LIST_WORKSPACE_PULL_REQUESTS_FOR_USER,
                filter.toQueryValues(),
                request,
                PAGINATED_PULL_REQUESTS_PAGE_MAX_50_SPEC,
                workspace,
                selectedUser);
    }

    /**
     * Get workspace system gpg public key ({@code GET /workspaces/{workspace}/settings/gpg/public-key}).
     *
     * @param workspace the workspace
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketGetWorkspaceSystemGpgPublicKeyResponse> getWorkspaceSystemGpgPublicKey(
            final String workspace) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        return caller.find(
                get(GET_WORKSPACE_SYSTEM_GPG_PUBLIC_KEY, workspace),
                BitbucketGetWorkspaceSystemGpgPublicKeyResponse.class);
    }
}
