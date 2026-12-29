package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketListSpec;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketResourceApi;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketApiException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketDefaultReviewerAndType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedDefaultReviewerAndType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketProject;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketUser;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;

public final class BitbucketProjectsApi extends BitbucketResourceApi {
    private static final String PARAM_GROUPSLUG = "groupSlug";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_PROJECTKEY = "projectKey";
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_SELECTEDUSER = "selectedUser";
    private static final String PARAM_SELECTEDUSERID = "selectedUserId";
    private static final String PARAM_WORKSPACE = "workspace";
    private static final PathTemplate CREATE_PROJECT = PathTemplate.of("/workspaces/{workspace}/projects");
    private static final PathTemplate GET_PROJECT = PathTemplate.of("/workspaces/{workspace}/projects/{project_key}");
    private static final PathTemplate LIST_PROJECT_DEFAULT_REVIEWERS =
            PathTemplate.of("/workspaces/{workspace}/projects/{project_key}/default-reviewers");
    private static final PathTemplate GET_PROJECT_DEFAULT_REVIEWER =
            PathTemplate.of("/workspaces/{workspace}/projects/{project_key}/default-reviewers/{selected_user}");
    private static final PathTemplate LIST_EXPLICIT_GROUP_PERMISSIONS_FOR_PROJ =
            PathTemplate.of("/workspaces/{workspace}/projects/{project_key}/permissions-config/groups");
    private static final PathTemplate GET_EXPLICIT_GROUP_PERMISSION_FOR_PROJEC =
            PathTemplate.of("/workspaces/{workspace}/projects/{project_key}/permissions-config/groups/{group_slug}");
    private static final PathTemplate LIST_EXPLICIT_USER_PERMISSIONS_FOR_PROJE =
            PathTemplate.of("/workspaces/{workspace}/projects/{project_key}/permissions-config/users");
    private static final PathTemplate GET_EXPLICIT_USER_PERMISSION_FOR_PROJECT = PathTemplate.of(
            "/workspaces/{workspace}/projects/{project_key}/permissions-config/users/{selected_user_id}");
    private static final BitbucketListSpec<BitbucketDefaultReviewerAndType>
            PAGINATED_DEFAULT_REVIEWER_AND_TYPE_PAGE_SPEC = BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedDefaultReviewerAndType.class),
                    BitbucketPaginatedDefaultReviewerAndType::values,
                    BitbucketPaginatedDefaultReviewerAndType::next,
                    BitbucketPaginatedDefaultReviewerAndType::size);
    private static final BitbucketListSpec<BitbucketProjectGroupPermission>
            PAGINATED_PROJECT_GROUP_PERMISSIONS_PAGE_SPEC = BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedProjectGroupPermissions.class),
                    BitbucketPaginatedProjectGroupPermissions::values,
                    BitbucketPaginatedProjectGroupPermissions::next,
                    BitbucketPaginatedProjectGroupPermissions::size);
    private static final BitbucketListSpec<BitbucketProjectUserPermission>
            PAGINATED_PROJECT_USER_PERMISSIONS_PAGE_SPEC = BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedProjectUserPermissions.class),
                    BitbucketPaginatedProjectUserPermissions::values,
                    BitbucketPaginatedProjectUserPermissions::next,
                    BitbucketPaginatedProjectUserPermissions::size);

    public BitbucketProjectsApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * Create project ({@code POST /workspaces/{workspace}/projects}).
     *
     * @param workspace the workspace
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketProject createProject(final String workspace, final BitbucketCreateProjectPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(CREATE_PROJECT, workspace), payload), BitbucketProject.class);
    }

    /**
     * Get project ({@code GET /workspaces/{workspace}/projects/{project_key}}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} or {@code projectKey} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketProject> getProject(final String workspace, final String projectKey) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        return caller.find(get(GET_PROJECT, workspace, projectKey), BitbucketProject.class);
    }

    /**
     * Update project ({@code PUT /workspaces/{workspace}/projects/{project_key}}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code projectKey} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketProject updateProject(
            final String workspace, final String projectKey, final BitbucketUpdateProjectPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(GET_PROJECT, workspace, projectKey), payload), BitbucketProject.class);
    }

    /**
     * Delete project ({@code DELETE /workspaces/{workspace}/projects/{project_key}}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @throws IllegalArgumentException if {@code workspace} or {@code projectKey} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteProject(final String workspace, final String projectKey) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        caller.send(delete(GET_PROJECT, workspace, projectKey));
    }

    /**
     * List project default reviewers ({@code GET /workspaces/{workspace}/projects/{project_key}/default-reviewers}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code projectKey} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketDefaultReviewerAndType> listProjectDefaultReviewers(
            final String workspace, final String projectKey) throws IOException {
        return listProjectDefaultReviewers(workspace, projectKey, BitbucketPageRequest.byPage());
    }

    /**
     * List project default reviewers ({@code GET /workspaces/{workspace}/projects/{project_key}/default-reviewers}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code projectKey} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketDefaultReviewerAndType> listProjectDefaultReviewers(
            final String workspace, final String projectKey, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_PROJECT_DEFAULT_REVIEWERS,
                Map.of(),
                request,
                PAGINATED_DEFAULT_REVIEWER_AND_TYPE_PAGE_SPEC,
                workspace,
                projectKey);
    }

    /**
     * Get project default reviewer ({@code GET
     * /workspaces/{workspace}/projects/{project_key}/default-reviewers/{selected_user}}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @param selectedUser the selected user
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code projectKey} or {@code selectedUser} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketUser> getProjectDefaultReviewer(
            final String workspace, final String projectKey, final String selectedUser) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        return caller.find(get(GET_PROJECT_DEFAULT_REVIEWER, workspace, projectKey, selectedUser), BitbucketUser.class);
    }

    /**
     * Add project default reviewer ({@code PUT
     * /workspaces/{workspace}/projects/{project_key}/default-reviewers/{selected_user}}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @param selectedUser the selected user
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code projectKey} or {@code selectedUser} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketUser addProjectDefaultReviewer(
            final String workspace, final String projectKey, final String selectedUser) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        return caller.fetch(
                put(GET_PROJECT_DEFAULT_REVIEWER, workspace, projectKey, selectedUser), BitbucketUser.class);
    }

    /**
     * Delete project default reviewer ({@code DELETE
     * /workspaces/{workspace}/projects/{project_key}/default-reviewers/{selected_user}}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @param selectedUser the selected user
     * @throws IllegalArgumentException if {@code workspace}, {@code projectKey} or {@code selectedUser} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteProjectDefaultReviewer(final String workspace, final String projectKey, final String selectedUser)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        caller.send(delete(GET_PROJECT_DEFAULT_REVIEWER, workspace, projectKey, selectedUser));
    }

    /**
     * List explicit group permissions for project ({@code GET
     * /workspaces/{workspace}/projects/{project_key}/permissions-config/groups}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code projectKey} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketProjectGroupPermission> listExplicitGroupPermissionsForProject(
            final String workspace, final String projectKey) throws IOException {
        return listExplicitGroupPermissionsForProject(workspace, projectKey, BitbucketPageRequest.byPage());
    }

    /**
     * List explicit group permissions for project ({@code GET
     * /workspaces/{workspace}/projects/{project_key}/permissions-config/groups}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code projectKey} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketProjectGroupPermission> listExplicitGroupPermissionsForProject(
            final String workspace, final String projectKey, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_EXPLICIT_GROUP_PERMISSIONS_FOR_PROJ,
                Map.of(),
                request,
                PAGINATED_PROJECT_GROUP_PERMISSIONS_PAGE_SPEC,
                workspace,
                projectKey);
    }

    /**
     * Get explicit group permission for project ({@code GET
     * /workspaces/{workspace}/projects/{project_key}/permissions-config/groups/{group_slug}}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @param groupSlug the group slug
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code projectKey} or {@code groupSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketProjectGroupPermission> getExplicitGroupPermissionForProject(
            final String workspace, final String projectKey, final String groupSlug) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        requireNotBlank(groupSlug, PARAM_GROUPSLUG);
        return caller.find(
                get(GET_EXPLICIT_GROUP_PERMISSION_FOR_PROJEC, workspace, projectKey, groupSlug),
                BitbucketProjectGroupPermission.class);
    }

    /**
     * Update explicit group permission for project ({@code PUT
     * /workspaces/{workspace}/projects/{project_key}/permissions-config/groups/{group_slug}}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @param groupSlug the group slug
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code projectKey} or {@code groupSlug} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketProjectGroupPermission updateExplicitGroupPermissionForProject(
            final String workspace,
            final String projectKey,
            final String groupSlug,
            final BitbucketUpdateExplicitGroupPermissionForProjectPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        requireNotBlank(groupSlug, PARAM_GROUPSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_EXPLICIT_GROUP_PERMISSION_FOR_PROJEC, workspace, projectKey, groupSlug), payload),
                BitbucketProjectGroupPermission.class);
    }

    /**
     * Delete explicit group permission for project ({@code DELETE
     * /workspaces/{workspace}/projects/{project_key}/permissions-config/groups/{group_slug}}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @param groupSlug the group slug
     * @throws IllegalArgumentException if {@code workspace}, {@code projectKey} or {@code groupSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteExplicitGroupPermissionForProject(
            final String workspace, final String projectKey, final String groupSlug) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        requireNotBlank(groupSlug, PARAM_GROUPSLUG);
        caller.send(delete(GET_EXPLICIT_GROUP_PERMISSION_FOR_PROJEC, workspace, projectKey, groupSlug));
    }

    /**
     * List explicit user permissions for project ({@code GET
     * /workspaces/{workspace}/projects/{project_key}/permissions-config/users}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code projectKey} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketProjectUserPermission> listExplicitUserPermissionsForProject(
            final String workspace, final String projectKey) throws IOException {
        return listExplicitUserPermissionsForProject(workspace, projectKey, BitbucketPageRequest.byPage());
    }

    /**
     * List explicit user permissions for project ({@code GET
     * /workspaces/{workspace}/projects/{project_key}/permissions-config/users}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code projectKey} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketProjectUserPermission> listExplicitUserPermissionsForProject(
            final String workspace, final String projectKey, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_EXPLICIT_USER_PERMISSIONS_FOR_PROJE,
                Map.of(),
                request,
                PAGINATED_PROJECT_USER_PERMISSIONS_PAGE_SPEC,
                workspace,
                projectKey);
    }

    /**
     * Get explicit user permission for project ({@code GET
     * /workspaces/{workspace}/projects/{project_key}/permissions-config/users/{selected_user_id}}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @param selectedUserId the selected user id
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code projectKey} or {@code selectedUserId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketProjectUserPermission> getExplicitUserPermissionForProject(
            final String workspace, final String projectKey, final String selectedUserId) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        requireNotBlank(selectedUserId, PARAM_SELECTEDUSERID);
        return caller.find(
                get(GET_EXPLICIT_USER_PERMISSION_FOR_PROJECT, workspace, projectKey, selectedUserId),
                BitbucketProjectUserPermission.class);
    }

    /**
     * Update explicit user permission for project ({@code PUT
     * /workspaces/{workspace}/projects/{project_key}/permissions-config/users/{selected_user_id}}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @param selectedUserId the selected user id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code projectKey} or {@code selectedUserId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketProjectUserPermission updateExplicitUserPermissionForProject(
            final String workspace,
            final String projectKey,
            final String selectedUserId,
            final BitbucketUpdateExplicitUserPermissionForProjectPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        requireNotBlank(selectedUserId, PARAM_SELECTEDUSERID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(
                        put(GET_EXPLICIT_USER_PERMISSION_FOR_PROJECT, workspace, projectKey, selectedUserId), payload),
                BitbucketProjectUserPermission.class);
    }

    /**
     * Delete explicit user permission for project ({@code DELETE
     * /workspaces/{workspace}/projects/{project_key}/permissions-config/users/{selected_user_id}}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @param selectedUserId the selected user id
     * @throws IllegalArgumentException if {@code workspace}, {@code projectKey} or {@code selectedUserId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteExplicitUserPermissionForProject(
            final String workspace, final String projectKey, final String selectedUserId) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        requireNotBlank(selectedUserId, PARAM_SELECTEDUSERID);
        caller.send(delete(GET_EXPLICIT_USER_PERMISSION_FOR_PROJECT, workspace, projectKey, selectedUserId));
    }
}
