package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketListSpec;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketResourceApi;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketApiException;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;

public final class BitbucketDeploymentsApi extends BitbucketResourceApi {
    private static final String PARAM_ENVIRONMENTUUID = "environmentUuid";
    private static final String PARAM_KEYID = "keyId";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_PROJECTKEY = "projectKey";
    private static final String PARAM_REPOSLUG = "repoSlug";
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_WORKSPACE = "workspace";
    private static final PathTemplate LIST_REPOSITORY_DEPLOY_KEYS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/deploy-keys");
    private static final PathTemplate GET_REPOSITORY_DEPLOY_KEY =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/deploy-keys/{key_id}");
    private static final PathTemplate LIST_DEPLOYMENTS_FOR_REPOSITORY =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/deployments");
    private static final PathTemplate GET_DEPLOYMENT_FOR_REPOSITORY =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/deployments/{deployment_uuid}");
    private static final PathTemplate LIST_ENVIRONMENTS_FOR_REPOSITORY =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/environments");
    private static final PathTemplate GET_ENVIRONMENT_FOR_REPOSITORY =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/environments/{environment_uuid}");
    private static final PathTemplate UPDATE_ENVIRONMENT_FOR_REPOSITORY =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/environments/{environment_uuid}/changes");
    private static final PathTemplate LIST_PROJECT_DEPLOY_KEYS =
            PathTemplate.of("/workspaces/{workspace}/projects/{project_key}/deploy-keys");
    private static final PathTemplate GET_PROJECT_DEPLOY_KEY =
            PathTemplate.of("/workspaces/{workspace}/projects/{project_key}/deploy-keys/{key_id}");
    private static final BitbucketListSpec<BitbucketDeployKey> PAGINATED_DEPLOY_KEYS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedDeployKeys.class),
                    BitbucketPaginatedDeployKeys::values,
                    BitbucketPaginatedDeployKeys::next,
                    BitbucketPaginatedDeployKeys::size);
    private static final BitbucketListSpec<BitbucketDeployment> PAGINATED_DEPLOYMENTS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedDeployments.class),
                    BitbucketPaginatedDeployments::values,
                    BitbucketPaginatedDeployments::next,
                    BitbucketPaginatedDeployments::size);
    private static final BitbucketListSpec<BitbucketDeploymentEnvironment> PAGINATED_ENVIRONMENTS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedEnvironments.class),
                    BitbucketPaginatedEnvironments::values,
                    BitbucketPaginatedEnvironments::next,
                    BitbucketPaginatedEnvironments::size);
    private static final BitbucketListSpec<BitbucketProjectDeployKey> PAGINATED_PROJECT_DEPLOY_KEYS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedProjectDeployKeys.class),
                    BitbucketPaginatedProjectDeployKeys::values,
                    BitbucketPaginatedProjectDeployKeys::next,
                    BitbucketPaginatedProjectDeployKeys::size);

    public BitbucketDeploymentsApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * List repository deploy keys ({@code GET /repositories/{workspace}/{repo_slug}/deploy-keys}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketDeployKey> listRepositoryDeployKeys(final String workspace, final String repoSlug)
            throws IOException {
        return listRepositoryDeployKeys(workspace, repoSlug, BitbucketPageRequest.byPage());
    }

    /**
     * List repository deploy keys ({@code GET /repositories/{workspace}/{repo_slug}/deploy-keys}).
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
    public BitbucketPage<BitbucketDeployKey> listRepositoryDeployKeys(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPOSITORY_DEPLOY_KEYS, Map.of(), request, PAGINATED_DEPLOY_KEYS_PAGE_SPEC, workspace, repoSlug);
    }

    /**
     * Create repository deploy key ({@code POST /repositories/{workspace}/{repo_slug}/deploy-keys}).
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
    public BitbucketDeployKey createRepositoryDeployKey(
            final String workspace, final String repoSlug, final BitbucketCreateRepositoryDeployKeyPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_REPOSITORY_DEPLOY_KEYS, workspace, repoSlug), payload), BitbucketDeployKey.class);
    }

    /**
     * Get repository deploy key ({@code GET /repositories/{workspace}/{repo_slug}/deploy-keys/{key_id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param keyId the key id
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code keyId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketDeployKey> getRepositoryDeployKey(
            final String workspace, final String repoSlug, final String keyId) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(keyId, PARAM_KEYID);
        return caller.find(get(GET_REPOSITORY_DEPLOY_KEY, workspace, repoSlug, keyId), BitbucketDeployKey.class);
    }

    /**
     * Update repository deploy key ({@code PUT /repositories/{workspace}/{repo_slug}/deploy-keys/{key_id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param keyId the key id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code keyId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketDeployKey updateRepositoryDeployKey(
            final String workspace,
            final String repoSlug,
            final String keyId,
            final BitbucketUpdateRepositoryDeployKeyPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(keyId, PARAM_KEYID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_REPOSITORY_DEPLOY_KEY, workspace, repoSlug, keyId), payload),
                BitbucketDeployKey.class);
    }

    /**
     * Delete repository deploy key ({@code DELETE /repositories/{workspace}/{repo_slug}/deploy-keys/{key_id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param keyId the key id
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code keyId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteRepositoryDeployKey(final String workspace, final String repoSlug, final String keyId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(keyId, PARAM_KEYID);
        caller.send(delete(GET_REPOSITORY_DEPLOY_KEY, workspace, repoSlug, keyId));
    }

    /**
     * List deployments for repository ({@code GET /repositories/{workspace}/{repo_slug}/deployments}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketDeployment> listDeploymentsForRepository(
            final String workspace, final String repoSlug) throws IOException {
        return listDeploymentsForRepository(workspace, repoSlug, BitbucketPageRequest.byPage());
    }

    /**
     * List deployments for repository ({@code GET /repositories/{workspace}/{repo_slug}/deployments}).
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
    public BitbucketPage<BitbucketDeployment> listDeploymentsForRepository(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_DEPLOYMENTS_FOR_REPOSITORY,
                Map.of(),
                request,
                PAGINATED_DEPLOYMENTS_PAGE_SPEC,
                workspace,
                repoSlug);
    }

    /**
     * Get deployment for repository ({@code GET /repositories/{workspace}/{repo_slug}/deployments/{deployment_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param deploymentUuid the deployment uuid
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code deploymentUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketDeployment> getDeploymentForRepository(
            final String workspace, final String repoSlug, final String deploymentUuid) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(deploymentUuid, "deploymentUuid");
        return caller.find(
                get(GET_DEPLOYMENT_FOR_REPOSITORY, workspace, repoSlug, deploymentUuid), BitbucketDeployment.class);
    }

    /**
     * List environments for repository ({@code GET /repositories/{workspace}/{repo_slug}/environments}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketDeploymentEnvironment> listEnvironmentsForRepository(
            final String workspace, final String repoSlug) throws IOException {
        return listEnvironmentsForRepository(workspace, repoSlug, BitbucketPageRequest.byPage());
    }

    /**
     * List environments for repository ({@code GET /repositories/{workspace}/{repo_slug}/environments}).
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
    public BitbucketPage<BitbucketDeploymentEnvironment> listEnvironmentsForRepository(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ENVIRONMENTS_FOR_REPOSITORY,
                Map.of(),
                request,
                PAGINATED_ENVIRONMENTS_PAGE_SPEC,
                workspace,
                repoSlug);
    }

    /**
     * Create environment ({@code POST /repositories/{workspace}/{repo_slug}/environments}).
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
    public BitbucketDeploymentEnvironment createEnvironment(
            final String workspace, final String repoSlug, final BitbucketCreateEnvironmentPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_ENVIRONMENTS_FOR_REPOSITORY, workspace, repoSlug), payload),
                BitbucketDeploymentEnvironment.class);
    }

    /**
     * Get environment for repository ({@code GET
     * /repositories/{workspace}/{repo_slug}/environments/{environment_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param environmentUuid the environment uuid
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code environmentUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketDeploymentEnvironment> getEnvironmentForRepository(
            final String workspace, final String repoSlug, final String environmentUuid) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(environmentUuid, PARAM_ENVIRONMENTUUID);
        return caller.find(
                get(GET_ENVIRONMENT_FOR_REPOSITORY, workspace, repoSlug, environmentUuid),
                BitbucketDeploymentEnvironment.class);
    }

    /**
     * Delete environment for repository ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/environments/{environment_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param environmentUuid the environment uuid
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code environmentUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteEnvironmentForRepository(
            final String workspace, final String repoSlug, final String environmentUuid) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(environmentUuid, PARAM_ENVIRONMENTUUID);
        caller.send(delete(GET_ENVIRONMENT_FOR_REPOSITORY, workspace, repoSlug, environmentUuid));
    }

    /**
     * Update environment for repository ({@code POST
     * /repositories/{workspace}/{repo_slug}/environments/{environment_uuid}/changes}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param environmentUuid the environment uuid
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code environmentUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void updateEnvironmentForRepository(
            final String workspace, final String repoSlug, final String environmentUuid) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(environmentUuid, PARAM_ENVIRONMENTUUID);
        caller.send(post(UPDATE_ENVIRONMENT_FOR_REPOSITORY, workspace, repoSlug, environmentUuid));
    }

    /**
     * List project deploy keys ({@code GET /workspaces/{workspace}/projects/{project_key}/deploy-keys}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code projectKey} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketProjectDeployKey> listProjectDeployKeys(
            final String workspace, final String projectKey) throws IOException {
        return listProjectDeployKeys(workspace, projectKey, BitbucketPageRequest.byPage());
    }

    /**
     * List project deploy keys ({@code GET /workspaces/{workspace}/projects/{project_key}/deploy-keys}).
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
    public BitbucketPage<BitbucketProjectDeployKey> listProjectDeployKeys(
            final String workspace, final String projectKey, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_PROJECT_DEPLOY_KEYS,
                Map.of(),
                request,
                PAGINATED_PROJECT_DEPLOY_KEYS_PAGE_SPEC,
                workspace,
                projectKey);
    }

    /**
     * Create project deploy key ({@code POST /workspaces/{workspace}/projects/{project_key}/deploy-keys}).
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
    public BitbucketProjectDeployKey createProjectDeployKey(
            final String workspace, final String projectKey, final BitbucketCreateProjectDeployKeyPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_PROJECT_DEPLOY_KEYS, workspace, projectKey), payload),
                BitbucketProjectDeployKey.class);
    }

    /**
     * Get project deploy key ({@code GET /workspaces/{workspace}/projects/{project_key}/deploy-keys/{key_id}}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @param keyId the key id
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code projectKey} or {@code keyId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketProjectDeployKey> getProjectDeployKey(
            final String workspace, final String projectKey, final String keyId) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        requireNotBlank(keyId, PARAM_KEYID);
        return caller.find(get(GET_PROJECT_DEPLOY_KEY, workspace, projectKey, keyId), BitbucketProjectDeployKey.class);
    }

    /**
     * Delete project deploy key ({@code DELETE /workspaces/{workspace}/projects/{project_key}/deploy-keys/{key_id}}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @param keyId the key id
     * @throws IllegalArgumentException if {@code workspace}, {@code projectKey} or {@code keyId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteProjectDeployKey(final String workspace, final String projectKey, final String keyId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        requireNotBlank(keyId, PARAM_KEYID);
        caller.send(delete(GET_PROJECT_DEPLOY_KEY, workspace, projectKey, keyId));
    }
}
