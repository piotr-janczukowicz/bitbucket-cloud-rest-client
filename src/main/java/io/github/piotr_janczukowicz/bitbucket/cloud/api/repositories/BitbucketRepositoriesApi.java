package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketListSpec;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketResourceApi;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketApiException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedAccounts;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedRepositoryPermissions;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedWebhookSubscriptions;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepository;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepositoryPermission;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhookSubscription;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;

public final class BitbucketRepositoriesApi extends BitbucketResourceApi {
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_GROUPSLUG = "groupSlug";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPOSLUG = "repoSlug";
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_SELECTEDUSERID = "selectedUserId";
    private static final String PARAM_UID = "uid";
    private static final String PARAM_WORKSPACE = "workspace";
    private static final PathTemplate LIST_REPOSITORIES_IN_WORKSPACE = PathTemplate.of("/repositories/{workspace}");
    private static final PathTemplate GET_REPOSITORY = PathTemplate.of("/repositories/{workspace}/{repo_slug}");
    private static final PathTemplate LIST_REPOSITORY_FORKS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/forks");
    private static final PathTemplate LIST_REPOSITORY_HOOKS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/hooks");
    private static final PathTemplate GET_REPOSITORY_HOOK =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/hooks/{uid}");
    private static final PathTemplate GET_REPOSITORY_SETTINGS_INHERITANCE =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/override-settings");
    private static final PathTemplate LIST_EXPLICIT_GROUP_PERMISSIONS_FOR_REPO =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/permissions-config/groups");
    private static final PathTemplate GET_EXPLICIT_GROUP_PERMISSION_FOR_REPOSI =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/permissions-config/groups/{group_slug}");
    private static final PathTemplate LIST_EXPLICIT_USER_PERMISSIONS_FOR_REPOS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/permissions-config/users");
    private static final PathTemplate GET_EXPLICIT_USER_PERMISSION_FOR_REPOSIT =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/permissions-config/users/{selected_user_id}");
    private static final PathTemplate LIST_REPOSITORY_WATCHERS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/watchers");
    private static final PathTemplate LIST_REPOSITORY_PERMISSIONS_IN_WORKSPACE =
            PathTemplate.of("/user/workspaces/{workspace}/permissions/repositories");
    private static final BitbucketListSpec<BitbucketRepository> PAGINATED_REPOSITORIES_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedRepositories.class),
                    BitbucketPaginatedRepositories::values,
                    BitbucketPaginatedRepositories::next,
                    BitbucketPaginatedRepositories::size);
    private static final BitbucketListSpec<BitbucketWebhookSubscription> PAGINATED_WEBHOOK_SUBSCRIPTIONS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedWebhookSubscriptions.class),
                    BitbucketPaginatedWebhookSubscriptions::values,
                    BitbucketPaginatedWebhookSubscriptions::next,
                    w -> null);
    private static final BitbucketListSpec<BitbucketRepositoryGroupPermission>
            PAGINATED_REPOSITORY_GROUP_PERMISSIONS_PAGE_SPEC = BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedRepositoryGroupPermissions.class),
                    BitbucketPaginatedRepositoryGroupPermissions::values,
                    BitbucketPaginatedRepositoryGroupPermissions::next,
                    BitbucketPaginatedRepositoryGroupPermissions::size);
    private static final BitbucketListSpec<BitbucketRepositoryUserPermission>
            PAGINATED_REPOSITORY_USER_PERMISSIONS_PAGE_SPEC = BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedRepositoryUserPermissions.class),
                    BitbucketPaginatedRepositoryUserPermissions::values,
                    BitbucketPaginatedRepositoryUserPermissions::next,
                    BitbucketPaginatedRepositoryUserPermissions::size);
    private static final BitbucketListSpec<BitbucketAccount> PAGINATED_ACCOUNTS_PAGE_SPEC = BitbucketListSpec.cloud(
            JsonTypes.of(BitbucketPaginatedAccounts.class),
            BitbucketPaginatedAccounts::values,
            BitbucketPaginatedAccounts::next,
            BitbucketPaginatedAccounts::size);
    private static final BitbucketListSpec<BitbucketRepositoryPermission> PAGINATED_REPOSITORY_PERMISSIONS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedRepositoryPermissions.class),
                    BitbucketPaginatedRepositoryPermissions::values,
                    BitbucketPaginatedRepositoryPermissions::next,
                    BitbucketPaginatedRepositoryPermissions::size);

    public BitbucketRepositoriesApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * List repositories in workspace ({@code GET /repositories/{workspace}}).
     *
     * @param workspace the workspace
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketRepository> listRepositoriesInWorkspace(final String workspace) throws IOException {
        return listRepositoriesInWorkspace(
                workspace, BitbucketListRepositoriesInWorkspaceFilter.empty(), BitbucketPageRequest.byPage());
    }

    /**
     * List repositories in workspace ({@code GET /repositories/{workspace}}).
     *
     * @param workspace the workspace
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketRepository> listRepositoriesInWorkspace(
            final String workspace, final BitbucketPageRequest request) throws IOException {
        return listRepositoriesInWorkspace(workspace, BitbucketListRepositoriesInWorkspaceFilter.empty(), request);
    }

    /**
     * List repositories in workspace ({@code GET /repositories/{workspace}}).
     *
     * @param workspace the workspace
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketRepository> listRepositoriesInWorkspace(
            final String workspace, final BitbucketListRepositoriesInWorkspaceFilter filter) throws IOException {
        return listRepositoriesInWorkspace(workspace, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List repositories in workspace ({@code GET /repositories/{workspace}}).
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
    public BitbucketPage<BitbucketRepository> listRepositoriesInWorkspace(
            final String workspace,
            final BitbucketListRepositoriesInWorkspaceFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPOSITORIES_IN_WORKSPACE,
                filter.toQueryParameters(),
                request,
                PAGINATED_REPOSITORIES_PAGE_SPEC,
                workspace);
    }

    /**
     * Get repository ({@code GET /repositories/{workspace}/{repo_slug}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketRepository> getRepository(final String workspace, final String repoSlug)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.find(get(GET_REPOSITORY, workspace, repoSlug), BitbucketRepository.class);
    }

    /**
     * Create repository ({@code POST /repositories/{workspace}/{repo_slug}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketRepository createRepository(
            final String workspace, final String repoSlug, final BitbucketCreateRepositoryPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(GET_REPOSITORY, workspace, repoSlug), payload), BitbucketRepository.class);
    }

    /**
     * Create repository ({@code POST /repositories/{workspace}/{repo_slug}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketRepository createRepository(final String workspace, final String repoSlug) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.fetch(post(GET_REPOSITORY, workspace, repoSlug), BitbucketRepository.class);
    }

    /**
     * Update repository ({@code PUT /repositories/{workspace}/{repo_slug}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketRepository updateRepository(
            final String workspace, final String repoSlug, final BitbucketUpdateRepositoryPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(GET_REPOSITORY, workspace, repoSlug), payload), BitbucketRepository.class);
    }

    /**
     * Update repository ({@code PUT /repositories/{workspace}/{repo_slug}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketRepository updateRepository(final String workspace, final String repoSlug) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.fetch(put(GET_REPOSITORY, workspace, repoSlug), BitbucketRepository.class);
    }

    /**
     * Delete repository ({@code DELETE /repositories/{workspace}/{repo_slug}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteRepository(final String workspace, final String repoSlug) throws IOException {
        deleteRepository(workspace, repoSlug, BitbucketDeleteRepositoryFilter.empty());
    }

    /**
     * Delete repository ({@code DELETE /repositories/{workspace}/{repo_slug}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param filter the optional query parameters
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteRepository(
            final String workspace, final String repoSlug, final BitbucketDeleteRepositoryFilter filter)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(filter, PARAM_FILTER);
        caller.send(delete(GET_REPOSITORY, workspace, repoSlug).withQuery(filter.toQueryParameters()));
    }

    /**
     * List repository forks ({@code GET /repositories/{workspace}/{repo_slug}/forks}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketRepository> listRepositoryForks(final String workspace, final String repoSlug)
            throws IOException {
        return listRepositoryForks(
                workspace, repoSlug, BitbucketListRepositoryForksFilter.empty(), BitbucketPageRequest.byPage());
    }

    /**
     * List repository forks ({@code GET /repositories/{workspace}/{repo_slug}/forks}).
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
    public BitbucketPage<BitbucketRepository> listRepositoryForks(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        return listRepositoryForks(workspace, repoSlug, BitbucketListRepositoryForksFilter.empty(), request);
    }

    /**
     * List repository forks ({@code GET /repositories/{workspace}/{repo_slug}/forks}).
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
    public BitbucketPage<BitbucketRepository> listRepositoryForks(
            final String workspace, final String repoSlug, final BitbucketListRepositoryForksFilter filter)
            throws IOException {
        return listRepositoryForks(workspace, repoSlug, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List repository forks ({@code GET /repositories/{workspace}/{repo_slug}/forks}).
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
    public BitbucketPage<BitbucketRepository> listRepositoryForks(
            final String workspace,
            final String repoSlug,
            final BitbucketListRepositoryForksFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPOSITORY_FORKS,
                filter.toQueryParameters(),
                request,
                PAGINATED_REPOSITORIES_PAGE_SPEC,
                workspace,
                repoSlug);
    }

    /**
     * Create repository fork ({@code POST /repositories/{workspace}/{repo_slug}/forks}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketRepository createRepositoryFork(
            final String workspace, final String repoSlug, final BitbucketCreateRepositoryForkPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_REPOSITORY_FORKS, workspace, repoSlug), payload), BitbucketRepository.class);
    }

    /**
     * Create repository fork ({@code POST /repositories/{workspace}/{repo_slug}/forks}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketRepository createRepositoryFork(final String workspace, final String repoSlug) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.fetch(post(LIST_REPOSITORY_FORKS, workspace, repoSlug), BitbucketRepository.class);
    }

    /**
     * List repository hooks ({@code GET /repositories/{workspace}/{repo_slug}/hooks}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketWebhookSubscription> listRepositoryHooks(
            final String workspace, final String repoSlug) throws IOException {
        return listRepositoryHooks(workspace, repoSlug, BitbucketPageRequest.byPage());
    }

    /**
     * List repository hooks ({@code GET /repositories/{workspace}/{repo_slug}/hooks}).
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
    public BitbucketPage<BitbucketWebhookSubscription> listRepositoryHooks(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPOSITORY_HOOKS,
                Map.of(),
                request,
                PAGINATED_WEBHOOK_SUBSCRIPTIONS_PAGE_SPEC,
                workspace,
                repoSlug);
    }

    /**
     * Create repository hook ({@code POST /repositories/{workspace}/{repo_slug}/hooks}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketWebhookSubscription createRepositoryHook(
            final String workspace, final String repoSlug, final BitbucketCreateRepositoryHookPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_REPOSITORY_HOOKS, workspace, repoSlug), payload),
                BitbucketWebhookSubscription.class);
    }

    /**
     * Get repository hook ({@code GET /repositories/{workspace}/{repo_slug}/hooks/{uid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param uid the uid
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code uid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketWebhookSubscription> getRepositoryHook(
            final String workspace, final String repoSlug, final String uid) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(uid, PARAM_UID);
        return caller.find(get(GET_REPOSITORY_HOOK, workspace, repoSlug, uid), BitbucketWebhookSubscription.class);
    }

    /**
     * Update repository hook ({@code PUT /repositories/{workspace}/{repo_slug}/hooks/{uid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param uid the uid
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code uid} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketWebhookSubscription updateRepositoryHook(
            final String workspace,
            final String repoSlug,
            final String uid,
            final BitbucketUpdateRepositoryHookPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(uid, PARAM_UID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_REPOSITORY_HOOK, workspace, repoSlug, uid), payload),
                BitbucketWebhookSubscription.class);
    }

    /**
     * Delete repository hook ({@code DELETE /repositories/{workspace}/{repo_slug}/hooks/{uid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param uid the uid
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code uid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteRepositoryHook(final String workspace, final String repoSlug, final String uid)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(uid, PARAM_UID);
        caller.send(delete(GET_REPOSITORY_HOOK, workspace, repoSlug, uid));
    }

    /**
     * Get repository settings inheritance ({@code GET /repositories/{workspace}/{repo_slug}/override-settings}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketRepositoryInheritanceState> getRepositorySettingsInheritance(
            final String workspace, final String repoSlug) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.find(
                get(GET_REPOSITORY_SETTINGS_INHERITANCE, workspace, repoSlug),
                BitbucketRepositoryInheritanceState.class);
    }

    /**
     * Update repository settings inheritance ({@code PUT /repositories/{workspace}/{repo_slug}/override-settings}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param payload the request body
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void updateRepositorySettingsInheritance(
            final String workspace,
            final String repoSlug,
            final BitbucketUpdateRepositorySettingsInheritancePayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_REPOSITORY_SETTINGS_INHERITANCE, workspace, repoSlug), payload));
    }

    /**
     * List explicit group permissions for repository ({@code GET
     * /repositories/{workspace}/{repo_slug}/permissions-config/groups}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketRepositoryGroupPermission> listExplicitGroupPermissionsForRepository(
            final String workspace, final String repoSlug) throws IOException {
        return listExplicitGroupPermissionsForRepository(workspace, repoSlug, BitbucketPageRequest.byPage());
    }

    /**
     * List explicit group permissions for repository ({@code GET
     * /repositories/{workspace}/{repo_slug}/permissions-config/groups}).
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
    public BitbucketPage<BitbucketRepositoryGroupPermission> listExplicitGroupPermissionsForRepository(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_EXPLICIT_GROUP_PERMISSIONS_FOR_REPO,
                Map.of(),
                request,
                PAGINATED_REPOSITORY_GROUP_PERMISSIONS_PAGE_SPEC,
                workspace,
                repoSlug);
    }

    /**
     * Get explicit group permission for repository ({@code GET
     * /repositories/{workspace}/{repo_slug}/permissions-config/groups/{group_slug}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param groupSlug the group slug
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code groupSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketRepositoryGroupPermission> getExplicitGroupPermissionForRepository(
            final String workspace, final String repoSlug, final String groupSlug) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(groupSlug, PARAM_GROUPSLUG);
        return caller.find(
                get(GET_EXPLICIT_GROUP_PERMISSION_FOR_REPOSI, workspace, repoSlug, groupSlug),
                BitbucketRepositoryGroupPermission.class);
    }

    /**
     * Update explicit group permission for repository ({@code PUT
     * /repositories/{workspace}/{repo_slug}/permissions-config/groups/{group_slug}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param groupSlug the group slug
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code groupSlug} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketRepositoryGroupPermission updateExplicitGroupPermissionForRepository(
            final String workspace,
            final String repoSlug,
            final String groupSlug,
            final BitbucketUpdateExplicitGroupPermissionForRepositoryPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(groupSlug, PARAM_GROUPSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_EXPLICIT_GROUP_PERMISSION_FOR_REPOSI, workspace, repoSlug, groupSlug), payload),
                BitbucketRepositoryGroupPermission.class);
    }

    /**
     * Delete explicit group permission for repository ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/permissions-config/groups/{group_slug}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param groupSlug the group slug
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code groupSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteExplicitGroupPermissionForRepository(
            final String workspace, final String repoSlug, final String groupSlug) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(groupSlug, PARAM_GROUPSLUG);
        caller.send(delete(GET_EXPLICIT_GROUP_PERMISSION_FOR_REPOSI, workspace, repoSlug, groupSlug));
    }

    /**
     * List explicit user permissions for repository ({@code GET
     * /repositories/{workspace}/{repo_slug}/permissions-config/users}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketRepositoryUserPermission> listExplicitUserPermissionsForRepository(
            final String workspace, final String repoSlug) throws IOException {
        return listExplicitUserPermissionsForRepository(workspace, repoSlug, BitbucketPageRequest.byPage());
    }

    /**
     * List explicit user permissions for repository ({@code GET
     * /repositories/{workspace}/{repo_slug}/permissions-config/users}).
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
    public BitbucketPage<BitbucketRepositoryUserPermission> listExplicitUserPermissionsForRepository(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_EXPLICIT_USER_PERMISSIONS_FOR_REPOS,
                Map.of(),
                request,
                PAGINATED_REPOSITORY_USER_PERMISSIONS_PAGE_SPEC,
                workspace,
                repoSlug);
    }

    /**
     * Get explicit user permission for repository ({@code GET
     * /repositories/{workspace}/{repo_slug}/permissions-config/users/{selected_user_id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param selectedUserId the selected user id
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code selectedUserId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketRepositoryUserPermission> getExplicitUserPermissionForRepository(
            final String workspace, final String repoSlug, final String selectedUserId) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(selectedUserId, PARAM_SELECTEDUSERID);
        return caller.find(
                get(GET_EXPLICIT_USER_PERMISSION_FOR_REPOSIT, workspace, repoSlug, selectedUserId),
                BitbucketRepositoryUserPermission.class);
    }

    /**
     * Update explicit user permission for repository ({@code PUT
     * /repositories/{workspace}/{repo_slug}/permissions-config/users/{selected_user_id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param selectedUserId the selected user id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code selectedUserId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketRepositoryUserPermission updateExplicitUserPermissionForRepository(
            final String workspace,
            final String repoSlug,
            final String selectedUserId,
            final BitbucketUpdateExplicitUserPermissionForRepositoryPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(selectedUserId, PARAM_SELECTEDUSERID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(
                        put(GET_EXPLICIT_USER_PERMISSION_FOR_REPOSIT, workspace, repoSlug, selectedUserId), payload),
                BitbucketRepositoryUserPermission.class);
    }

    /**
     * Delete explicit user permission for repository ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/permissions-config/users/{selected_user_id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param selectedUserId the selected user id
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code selectedUserId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteExplicitUserPermissionForRepository(
            final String workspace, final String repoSlug, final String selectedUserId) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(selectedUserId, PARAM_SELECTEDUSERID);
        caller.send(delete(GET_EXPLICIT_USER_PERMISSION_FOR_REPOSIT, workspace, repoSlug, selectedUserId));
    }

    /**
     * List repository watchers ({@code GET /repositories/{workspace}/{repo_slug}/watchers}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketAccount> listRepositoryWatchers(final String workspace, final String repoSlug)
            throws IOException {
        return listRepositoryWatchers(workspace, repoSlug, BitbucketPageRequest.byPage());
    }

    /**
     * List repository watchers ({@code GET /repositories/{workspace}/{repo_slug}/watchers}).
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
    public BitbucketPage<BitbucketAccount> listRepositoryWatchers(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_REPOSITORY_WATCHERS, Map.of(), request, PAGINATED_ACCOUNTS_PAGE_SPEC, workspace, repoSlug);
    }

    /**
     * List repository permissions in workspace for user ({@code GET
     * /user/workspaces/{workspace}/permissions/repositories}).
     *
     * @param workspace the workspace
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketRepositoryPermission> listRepositoryPermissionsInWorkspaceForUser(
            final String workspace) throws IOException {
        return listRepositoryPermissionsInWorkspaceForUser(
                workspace,
                BitbucketListRepositoryPermissionsInWorkspaceForUserFilter.empty(),
                BitbucketPageRequest.byPage());
    }

    /**
     * List repository permissions in workspace for user ({@code GET
     * /user/workspaces/{workspace}/permissions/repositories}).
     *
     * @param workspace the workspace
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketRepositoryPermission> listRepositoryPermissionsInWorkspaceForUser(
            final String workspace, final BitbucketPageRequest request) throws IOException {
        return listRepositoryPermissionsInWorkspaceForUser(
                workspace, BitbucketListRepositoryPermissionsInWorkspaceForUserFilter.empty(), request);
    }

    /**
     * List repository permissions in workspace for user ({@code GET
     * /user/workspaces/{workspace}/permissions/repositories}).
     *
     * @param workspace the workspace
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketRepositoryPermission> listRepositoryPermissionsInWorkspaceForUser(
            final String workspace, final BitbucketListRepositoryPermissionsInWorkspaceForUserFilter filter)
            throws IOException {
        return listRepositoryPermissionsInWorkspaceForUser(workspace, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List repository permissions in workspace for user ({@code GET
     * /user/workspaces/{workspace}/permissions/repositories}).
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
    public BitbucketPage<BitbucketRepositoryPermission> listRepositoryPermissionsInWorkspaceForUser(
            final String workspace,
            final BitbucketListRepositoryPermissionsInWorkspaceForUserFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPOSITORY_PERMISSIONS_IN_WORKSPACE,
                filter.toQueryParameters(),
                request,
                PAGINATED_REPOSITORY_PERMISSIONS_PAGE_SPEC,
                workspace);
    }
}
