package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketResourceApi;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class BitbucketBranchingModelApi extends BitbucketResourceApi {
    private static final String PARAM_PROJECTKEY = "projectKey";
    private static final String PARAM_REPOSLUG = "repoSlug";
    private static final String PARAM_WORKSPACE = "workspace";
    private static final PathTemplate GET_BRANCHING_MODEL_FOR_REPOSITORY =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/branching-model");
    private static final PathTemplate GET_BRANCHING_MODEL_CONFIG_FOR_REPOSITOR =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/branching-model/settings");
    private static final PathTemplate GET_EFFECTIVE_BRANCHING_MODEL_FOR_REPOSI =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/effective-branching-model");
    private static final PathTemplate GET_BRANCHING_MODEL_FOR_PROJECT =
            PathTemplate.of("/workspaces/{workspace}/projects/{project_key}/branching-model");
    private static final PathTemplate GET_BRANCHING_MODEL_CONFIG_FOR_PROJECT =
            PathTemplate.of("/workspaces/{workspace}/projects/{project_key}/branching-model/settings");

    public BitbucketBranchingModelApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * Get branching model for repository ({@code GET /repositories/{workspace}/{repo_slug}/branching-model}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketBranchingModel> getBranchingModelForRepository(
            final String workspace, final String repoSlug) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.find(get(GET_BRANCHING_MODEL_FOR_REPOSITORY, workspace, repoSlug), BitbucketBranchingModel.class);
    }

    /**
     * Get branching model config for repository ({@code GET
     * /repositories/{workspace}/{repo_slug}/branching-model/settings}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketBranchingModelSettings> getBranchingModelConfigForRepository(
            final String workspace, final String repoSlug) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.find(
                get(GET_BRANCHING_MODEL_CONFIG_FOR_REPOSITOR, workspace, repoSlug),
                BitbucketBranchingModelSettings.class);
    }

    /**
     * Update branching model config for repository ({@code PUT
     * /repositories/{workspace}/{repo_slug}/branching-model/settings}).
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
    public BitbucketBranchingModelSettings updateBranchingModelConfigForRepository(
            final String workspace,
            final String repoSlug,
            final BitbucketUpdateBranchingModelConfigForRepositoryPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_BRANCHING_MODEL_CONFIG_FOR_REPOSITOR, workspace, repoSlug), payload),
                BitbucketBranchingModelSettings.class);
    }

    /**
     * Get effective branching model for repository ({@code GET
     * /repositories/{workspace}/{repo_slug}/effective-branching-model}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketEffectiveRepoBranchingModel> getEffectiveBranchingModelForRepository(
            final String workspace, final String repoSlug) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.find(
                get(GET_EFFECTIVE_BRANCHING_MODEL_FOR_REPOSI, workspace, repoSlug),
                BitbucketEffectiveRepoBranchingModel.class);
    }

    /**
     * Get branching model for project ({@code GET /workspaces/{workspace}/projects/{project_key}/branching-model}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} or {@code projectKey} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketProjectBranchingModel> getBranchingModelForProject(
            final String workspace, final String projectKey) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        return caller.find(
                get(GET_BRANCHING_MODEL_FOR_PROJECT, workspace, projectKey), BitbucketProjectBranchingModel.class);
    }

    /**
     * Get branching model config for project ({@code GET
     * /workspaces/{workspace}/projects/{project_key}/branching-model/settings}).
     *
     * @param workspace the workspace
     * @param projectKey the project key
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} or {@code projectKey} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketBranchingModelSettings> getBranchingModelConfigForProject(
            final String workspace, final String projectKey) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        return caller.find(
                get(GET_BRANCHING_MODEL_CONFIG_FOR_PROJECT, workspace, projectKey),
                BitbucketBranchingModelSettings.class);
    }

    /**
     * Update branching model config for project ({@code PUT
     * /workspaces/{workspace}/projects/{project_key}/branching-model/settings}).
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
    public BitbucketBranchingModelSettings updateBranchingModelConfigForProject(
            final String workspace,
            final String projectKey,
            final BitbucketUpdateBranchingModelConfigForProjectPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(projectKey, PARAM_PROJECTKEY);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_BRANCHING_MODEL_CONFIG_FOR_PROJECT, workspace, projectKey), payload),
                BitbucketBranchingModelSettings.class);
    }
}
