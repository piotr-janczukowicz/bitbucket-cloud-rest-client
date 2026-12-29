package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketListSpec;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketResourceApi;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketApiException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipeline;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineVariable;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;

public final class BitbucketPipelinesApi extends BitbucketResourceApi {
    private static final String PARAM_ACCEPT = "Accept";
    private static final String ACCEPT_APPLICATION_JSON = "application/json, */*;q=0.1";
    private static final String PARAM_ENVIRONMENTUUID = "environmentUuid";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_KNOWNHOSTUUID = "knownHostUuid";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_PIPELINEUUID = "pipelineUuid";
    private static final String PARAM_REPOSLUG = "repoSlug";
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_RUNNERUUID = "runnerUuid";
    private static final String PARAM_SCHEDULEUUID = "scheduleUuid";
    private static final String PARAM_SELECTEDUSER = "selectedUser";
    private static final String PARAM_STEPUUID = "stepUuid";
    private static final String PARAM_USERNAME = "username";
    private static final String PARAM_VARIABLEUUID = "variableUuid";
    private static final String PARAM_WORKSPACE = "workspace";
    private static final PathTemplate LIST_DEPLOYMENT_VARIABLES = PathTemplate.of(
            "/repositories/{workspace}/{repo_slug}/deployments_config/environments/{environment_uuid}/variables");
    private static final PathTemplate UPDATE_DEPLOYMENT_VARIABLE = PathTemplate.of(
            "/repositories/{workspace}/{repo_slug}/deployments_config/environments/{environment_uuid}/variables/{variable_uuid}");
    private static final PathTemplate LIST_PIPELINES_FOR_REPOSITORY =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pipelines");
    private static final PathTemplate LIST_REPOSITORY_PIPELINE_CACHES =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pipelines-config/caches");
    private static final PathTemplate DELETE_REPOSITORY_PIPELINE_CACHE =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pipelines-config/caches/{cache_uuid}");
    private static final PathTemplate GET_REPOSITORY_PIPELINE_CACHE_CONTENT_UR =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pipelines-config/caches/{cache_uuid}/content-uri");
    private static final PathTemplate LIST_REPOSITORY_RUNNERS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pipelines-config/runners");
    private static final PathTemplate GET_REPOSITORY_RUNNER =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pipelines-config/runners/{runner_uuid}");
    private static final PathTemplate GET_PIPELINE_FOR_REPOSITORY =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}");
    private static final PathTemplate LIST_PIPELINE_STEPS_FOR_REPOSITORY =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}/steps");
    private static final PathTemplate GET_PIPELINE_STEP_FOR_REPOSITORY =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}/steps/{step_uuid}");
    private static final PathTemplate GET_PIPELINE_STEP_LOG_FOR_REPOSITORY =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}/steps/{step_uuid}/log");
    private static final PathTemplate GET_PIPELINE_CONTAINER_LOG = PathTemplate.of(
            "/repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}/steps/{step_uuid}/logs/{log_uuid}");
    private static final PathTemplate START_PIPELINE_STEP_FOR_REPOSITORY =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}/steps/{step_uuid}/start");
    private static final PathTemplate GET_PIPELINE_TEST_REPORTS = PathTemplate.of(
            "/repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}/steps/{step_uuid}/test_reports");
    private static final PathTemplate GET_PIPELINE_TEST_REPORT_TEST_CASES = PathTemplate.of(
            "/repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}/steps/{step_uuid}/test_reports/test_cases");
    private static final PathTemplate GET_PIPELINE_TEST_REPORT_TEST_CASE_REASO = PathTemplate.of(
            "/repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}/steps/{step_uuid}/test_reports/test_cases/{test_case_uuid}/test_case_reasons");
    private static final PathTemplate STOP_PIPELINE =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}/stopPipeline");
    private static final PathTemplate GET_REPOSITORY_PIPELINE_CONFIG =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pipelines_config");
    private static final PathTemplate UPDATE_REPOSITORY_BUILD_NUMBER =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pipelines_config/build_number");
    private static final PathTemplate LIST_REPOSITORY_PIPELINE_SCHEDULES =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pipelines_config/schedules");
    private static final PathTemplate GET_REPOSITORY_PIPELINE_SCHEDULE =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pipelines_config/schedules/{schedule_uuid}");
    private static final PathTemplate LIST_REPOSITORY_PIPELINE_SCHEDULE_EXECUT = PathTemplate.of(
            "/repositories/{workspace}/{repo_slug}/pipelines_config/schedules/{schedule_uuid}/executions");
    private static final PathTemplate GET_REPOSITORY_PIPELINE_SSH_KEY_PAIR =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pipelines_config/ssh/key_pair");
    private static final PathTemplate LIST_REPOSITORY_PIPELINE_KNOWN_HOSTS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pipelines_config/ssh/known_hosts");
    private static final PathTemplate GET_REPOSITORY_PIPELINE_KNOWN_HOST =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pipelines_config/ssh/known_hosts/{known_host_uuid}");
    private static final PathTemplate LIST_REPOSITORY_PIPELINE_VARIABLES =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pipelines_config/variables");
    private static final PathTemplate GET_REPOSITORY_PIPELINE_VARIABLE =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pipelines_config/variables/{variable_uuid}");
    private static final PathTemplate LIST_PIPELINE_VARIABLES_FOR_TEAM =
            PathTemplate.of("/teams/{username}/pipelines_config/variables");
    private static final PathTemplate GET_PIPELINE_VARIABLE_FOR_TEAM =
            PathTemplate.of("/teams/{username}/pipelines_config/variables/{variable_uuid}");
    private static final PathTemplate LIST_PIPELINE_VARIABLES_FOR_USER =
            PathTemplate.of("/users/{selected_user}/pipelines_config/variables");
    private static final PathTemplate GET_PIPELINE_VARIABLE_FOR_USER =
            PathTemplate.of("/users/{selected_user}/pipelines_config/variables/{variable_uuid}");
    private static final PathTemplate GET_OIDC_CONFIGURATION =
            PathTemplate.of("/workspaces/{workspace}/pipelines-config/identity/oidc/.well-known/openid-configuration");
    private static final PathTemplate GET_OIDC_KEYS =
            PathTemplate.of("/workspaces/{workspace}/pipelines-config/identity/oidc/keys.json");
    private static final PathTemplate LIST_WORKSPACE_RUNNERS =
            PathTemplate.of("/workspaces/{workspace}/pipelines-config/runners");
    private static final PathTemplate GET_WORKSPACE_RUNNER =
            PathTemplate.of("/workspaces/{workspace}/pipelines-config/runners/{runner_uuid}");
    private static final PathTemplate LIST_PIPELINE_VARIABLES_FOR_WORKSPACE =
            PathTemplate.of("/workspaces/{workspace}/pipelines-config/variables");
    private static final PathTemplate GET_PIPELINE_VARIABLE_FOR_WORKSPACE =
            PathTemplate.of("/workspaces/{workspace}/pipelines-config/variables/{variable_uuid}");
    private static final BitbucketListSpec<BitbucketDeploymentVariable> PAGINATED_DEPLOYMENT_VARIABLES_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedDeploymentVariables.class),
                    BitbucketPaginatedDeploymentVariables::values,
                    BitbucketPaginatedDeploymentVariables::next,
                    BitbucketPaginatedDeploymentVariables::size);
    private static final BitbucketListSpec<BitbucketPipeline> PAGINATED_PIPELINES_PAGE_SPEC = BitbucketListSpec.cloud(
            JsonTypes.of(BitbucketPaginatedPipelines.class),
            BitbucketPaginatedPipelines::values,
            BitbucketPaginatedPipelines::next,
            BitbucketPaginatedPipelines::size);
    private static final BitbucketListSpec<BitbucketPipelineCache> PAGINATED_PIPELINE_CACHES_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedPipelineCaches.class),
                    BitbucketPaginatedPipelineCaches::values,
                    BitbucketPaginatedPipelineCaches::next,
                    BitbucketPaginatedPipelineCaches::size);
    private static final BitbucketListSpec<BitbucketPipelineRunner> PAGINATED_PIPELINE_RUNNERS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedPipelineRunners.class),
                    BitbucketPaginatedPipelineRunners::values,
                    BitbucketPaginatedPipelineRunners::next,
                    BitbucketPaginatedPipelineRunners::size);
    private static final BitbucketListSpec<BitbucketPipelineStep> PAGINATED_PIPELINE_STEPS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedPipelineSteps.class),
                    BitbucketPaginatedPipelineSteps::values,
                    BitbucketPaginatedPipelineSteps::next,
                    BitbucketPaginatedPipelineSteps::size);
    private static final BitbucketListSpec<BitbucketPipelineSchedule> PAGINATED_PIPELINE_SCHEDULES_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedPipelineSchedules.class),
                    BitbucketPaginatedPipelineSchedules::values,
                    BitbucketPaginatedPipelineSchedules::next,
                    BitbucketPaginatedPipelineSchedules::size);
    private static final BitbucketListSpec<BitbucketPipelineScheduleExecution>
            PAGINATED_PIPELINE_SCHEDULE_EXECUTIONS_PAGE_SPEC = BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedPipelineScheduleExecutions.class),
                    BitbucketPaginatedPipelineScheduleExecutions::values,
                    BitbucketPaginatedPipelineScheduleExecutions::next,
                    BitbucketPaginatedPipelineScheduleExecutions::size);
    private static final BitbucketListSpec<BitbucketPipelineKnownHost> PAGINATED_PIPELINE_KNOWN_HOSTS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedPipelineKnownHosts.class),
                    BitbucketPaginatedPipelineKnownHosts::values,
                    BitbucketPaginatedPipelineKnownHosts::next,
                    BitbucketPaginatedPipelineKnownHosts::size);
    private static final BitbucketListSpec<BitbucketPipelineVariable> PAGINATED_PIPELINE_VARIABLES_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedPipelineVariables.class),
                    BitbucketPaginatedPipelineVariables::values,
                    BitbucketPaginatedPipelineVariables::next,
                    BitbucketPaginatedPipelineVariables::size);

    public BitbucketPipelinesApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * List deployment variables ({@code GET
     * /repositories/{workspace}/{repo_slug}/deployments_config/environments/{environment_uuid}/variables}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param environmentUuid the environment uuid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code environmentUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketDeploymentVariable> listDeploymentVariables(
            final String workspace, final String repoSlug, final String environmentUuid) throws IOException {
        return listDeploymentVariables(workspace, repoSlug, environmentUuid, BitbucketPageRequest.byPage());
    }

    /**
     * List deployment variables ({@code GET
     * /repositories/{workspace}/{repo_slug}/deployments_config/environments/{environment_uuid}/variables}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param environmentUuid the environment uuid
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code environmentUuid} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketDeploymentVariable> listDeploymentVariables(
            final String workspace,
            final String repoSlug,
            final String environmentUuid,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(environmentUuid, PARAM_ENVIRONMENTUUID);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_DEPLOYMENT_VARIABLES,
                Map.of(),
                request,
                PAGINATED_DEPLOYMENT_VARIABLES_PAGE_SPEC,
                workspace,
                repoSlug,
                environmentUuid);
    }

    /**
     * Create deployment variable ({@code POST
     * /repositories/{workspace}/{repo_slug}/deployments_config/environments/{environment_uuid}/variables}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param environmentUuid the environment uuid
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code environmentUuid} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketDeploymentVariable createDeploymentVariable(
            final String workspace,
            final String repoSlug,
            final String environmentUuid,
            final BitbucketCreateDeploymentVariablePayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(environmentUuid, PARAM_ENVIRONMENTUUID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_DEPLOYMENT_VARIABLES, workspace, repoSlug, environmentUuid), payload),
                BitbucketDeploymentVariable.class);
    }

    /**
     * Update deployment variable ({@code PUT
     * /repositories/{workspace}/{repo_slug}/deployments_config/environments/{environment_uuid}/variables/{variable_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param environmentUuid the environment uuid
     * @param variableUuid the variable uuid
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code environmentUuid} or
     *     {@code variableUuid} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketDeploymentVariable updateDeploymentVariable(
            final String workspace,
            final String repoSlug,
            final String environmentUuid,
            final String variableUuid,
            final BitbucketUpdateDeploymentVariablePayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(environmentUuid, PARAM_ENVIRONMENTUUID);
        requireNotBlank(variableUuid, PARAM_VARIABLEUUID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(
                        put(UPDATE_DEPLOYMENT_VARIABLE, workspace, repoSlug, environmentUuid, variableUuid), payload),
                BitbucketDeploymentVariable.class);
    }

    /**
     * Delete deployment variable ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/deployments_config/environments/{environment_uuid}/variables/{variable_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param environmentUuid the environment uuid
     * @param variableUuid the variable uuid
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code environmentUuid} or
     *     {@code variableUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteDeploymentVariable(
            final String workspace, final String repoSlug, final String environmentUuid, final String variableUuid)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(environmentUuid, PARAM_ENVIRONMENTUUID);
        requireNotBlank(variableUuid, PARAM_VARIABLEUUID);
        caller.send(delete(UPDATE_DEPLOYMENT_VARIABLE, workspace, repoSlug, environmentUuid, variableUuid));
    }

    /**
     * List pipelines for repository ({@code GET /repositories/{workspace}/{repo_slug}/pipelines}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPipeline> listPipelinesForRepository(final String workspace, final String repoSlug)
            throws IOException {
        return listPipelinesForRepository(
                workspace, repoSlug, BitbucketListPipelinesForRepositoryFilter.empty(), BitbucketPageRequest.byPage());
    }

    /**
     * List pipelines for repository ({@code GET /repositories/{workspace}/{repo_slug}/pipelines}).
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
    public BitbucketPage<BitbucketPipeline> listPipelinesForRepository(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        return listPipelinesForRepository(
                workspace, repoSlug, BitbucketListPipelinesForRepositoryFilter.empty(), request);
    }

    /**
     * List pipelines for repository ({@code GET /repositories/{workspace}/{repo_slug}/pipelines}).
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
    public BitbucketPage<BitbucketPipeline> listPipelinesForRepository(
            final String workspace, final String repoSlug, final BitbucketListPipelinesForRepositoryFilter filter)
            throws IOException {
        return listPipelinesForRepository(workspace, repoSlug, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List pipelines for repository ({@code GET /repositories/{workspace}/{repo_slug}/pipelines}).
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
    public BitbucketPage<BitbucketPipeline> listPipelinesForRepository(
            final String workspace,
            final String repoSlug,
            final BitbucketListPipelinesForRepositoryFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_PIPELINES_FOR_REPOSITORY,
                filter.toQueryParameters(),
                request,
                PAGINATED_PIPELINES_PAGE_SPEC,
                workspace,
                repoSlug);
    }

    /**
     * Create pipeline for repository ({@code POST /repositories/{workspace}/{repo_slug}/pipelines}).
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
    public BitbucketPipeline createPipelineForRepository(
            final String workspace, final String repoSlug, final BitbucketCreatePipelineForRepositoryPayload payload)
            throws IOException {
        return createPipelineForRepository(
                workspace, repoSlug, payload, BitbucketCreatePipelineForRepositoryFilter.empty());
    }

    /**
     * Create pipeline for repository ({@code POST /repositories/{workspace}/{repo_slug}/pipelines}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param payload the request body
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code payload} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPipeline createPipelineForRepository(
            final String workspace,
            final String repoSlug,
            final BitbucketCreatePipelineForRepositoryPayload payload,
            final BitbucketCreatePipelineForRepositoryFilter filter)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                caller.json(
                        post(LIST_PIPELINES_FOR_REPOSITORY, workspace, repoSlug).withQuery(filter.toQueryParameters()),
                        payload),
                BitbucketPipeline.class);
    }

    /**
     * List repository pipeline caches ({@code GET /repositories/{workspace}/{repo_slug}/pipelines-config/caches}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPipelineCache> listRepositoryPipelineCaches(
            final String workspace, final String repoSlug) throws IOException {
        return listRepositoryPipelineCaches(workspace, repoSlug, BitbucketPageRequest.byPage());
    }

    /**
     * List repository pipeline caches ({@code GET /repositories/{workspace}/{repo_slug}/pipelines-config/caches}).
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
    public BitbucketPage<BitbucketPipelineCache> listRepositoryPipelineCaches(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPOSITORY_PIPELINE_CACHES,
                Map.of(),
                request,
                PAGINATED_PIPELINE_CACHES_PAGE_SPEC,
                workspace,
                repoSlug);
    }

    /**
     * Delete repository pipeline caches ({@code DELETE /repositories/{workspace}/{repo_slug}/pipelines-config/caches}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param filter the query parameters
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteRepositoryPipelineCaches(
            final String workspace, final String repoSlug, final BitbucketDeleteRepositoryPipelineCachesFilter filter)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(filter, PARAM_FILTER);
        caller.send(delete(LIST_REPOSITORY_PIPELINE_CACHES, workspace, repoSlug).withQuery(filter.toQueryParameters()));
    }

    /**
     * Delete repository pipeline cache ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/pipelines-config/caches/{cache_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param cacheUuid the cache uuid
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code cacheUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteRepositoryPipelineCache(final String workspace, final String repoSlug, final String cacheUuid)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(cacheUuid, "cacheUuid");
        caller.send(delete(DELETE_REPOSITORY_PIPELINE_CACHE, workspace, repoSlug, cacheUuid));
    }

    /**
     * Get repository pipeline cache content uri ({@code GET
     * /repositories/{workspace}/{repo_slug}/pipelines-config/caches/{cache_uuid}/content-uri}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param cacheUuid the cache uuid
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code cacheUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketPipelineCacheContentUri> getRepositoryPipelineCacheContentUri(
            final String workspace, final String repoSlug, final String cacheUuid) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(cacheUuid, "cacheUuid");
        return caller.find(
                get(GET_REPOSITORY_PIPELINE_CACHE_CONTENT_UR, workspace, repoSlug, cacheUuid),
                BitbucketPipelineCacheContentUri.class);
    }

    /**
     * List repository runners ({@code GET /repositories/{workspace}/{repo_slug}/pipelines-config/runners}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPipelineRunner> listRepositoryRunners(final String workspace, final String repoSlug)
            throws IOException {
        return listRepositoryRunners(workspace, repoSlug, BitbucketPageRequest.byPage());
    }

    /**
     * List repository runners ({@code GET /repositories/{workspace}/{repo_slug}/pipelines-config/runners}).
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
    public BitbucketPage<BitbucketPipelineRunner> listRepositoryRunners(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPOSITORY_RUNNERS, Map.of(), request, PAGINATED_PIPELINE_RUNNERS_PAGE_SPEC, workspace, repoSlug);
    }

    /**
     * Create repository runner ({@code POST /repositories/{workspace}/{repo_slug}/pipelines-config/runners}).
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
    public BitbucketPipelineRunner createRepositoryRunner(
            final String workspace, final String repoSlug, final BitbucketCreateRepositoryRunnerPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_REPOSITORY_RUNNERS, workspace, repoSlug), payload),
                BitbucketPipelineRunner.class);
    }

    /**
     * Get repository runner ({@code GET /repositories/{workspace}/{repo_slug}/pipelines-config/runners/{runner_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param runnerUuid the runner uuid
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code runnerUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketPipelineRunner> getRepositoryRunner(
            final String workspace, final String repoSlug, final String runnerUuid) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(runnerUuid, PARAM_RUNNERUUID);
        return caller.find(get(GET_REPOSITORY_RUNNER, workspace, repoSlug, runnerUuid), BitbucketPipelineRunner.class);
    }

    /**
     * Update repository runner ({@code PUT
     * /repositories/{workspace}/{repo_slug}/pipelines-config/runners/{runner_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param runnerUuid the runner uuid
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code runnerUuid} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPipelineRunner updateRepositoryRunner(
            final String workspace,
            final String repoSlug,
            final String runnerUuid,
            final BitbucketUpdateRepositoryRunnerPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(runnerUuid, PARAM_RUNNERUUID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_REPOSITORY_RUNNER, workspace, repoSlug, runnerUuid), payload),
                BitbucketPipelineRunner.class);
    }

    /**
     * Delete repository runner ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/pipelines-config/runners/{runner_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param runnerUuid the runner uuid
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code runnerUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteRepositoryRunner(final String workspace, final String repoSlug, final String runnerUuid)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(runnerUuid, PARAM_RUNNERUUID);
        caller.send(delete(GET_REPOSITORY_RUNNER, workspace, repoSlug, runnerUuid));
    }

    /**
     * Get pipeline for repository ({@code GET /repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pipelineUuid the pipeline uuid
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code pipelineUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketPipeline> getPipelineForRepository(
            final String workspace, final String repoSlug, final String pipelineUuid) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(pipelineUuid, PARAM_PIPELINEUUID);
        return caller.find(
                get(GET_PIPELINE_FOR_REPOSITORY, workspace, repoSlug, pipelineUuid), BitbucketPipeline.class);
    }

    /**
     * List pipeline steps for repository ({@code GET
     * /repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}/steps}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pipelineUuid the pipeline uuid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code pipelineUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPipelineStep> listPipelineStepsForRepository(
            final String workspace, final String repoSlug, final String pipelineUuid) throws IOException {
        return listPipelineStepsForRepository(workspace, repoSlug, pipelineUuid, BitbucketPageRequest.byPage());
    }

    /**
     * List pipeline steps for repository ({@code GET
     * /repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}/steps}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pipelineUuid the pipeline uuid
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code pipelineUuid} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPipelineStep> listPipelineStepsForRepository(
            final String workspace,
            final String repoSlug,
            final String pipelineUuid,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(pipelineUuid, PARAM_PIPELINEUUID);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_PIPELINE_STEPS_FOR_REPOSITORY,
                Map.of(),
                request,
                PAGINATED_PIPELINE_STEPS_PAGE_SPEC,
                workspace,
                repoSlug,
                pipelineUuid);
    }

    /**
     * Get pipeline step for repository ({@code GET
     * /repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}/steps/{step_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pipelineUuid the pipeline uuid
     * @param stepUuid the step uuid
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code pipelineUuid} or {@code stepUuid}
     *     is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketPipelineStep> getPipelineStepForRepository(
            final String workspace, final String repoSlug, final String pipelineUuid, final String stepUuid)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(pipelineUuid, PARAM_PIPELINEUUID);
        requireNotBlank(stepUuid, PARAM_STEPUUID);
        return caller.find(
                get(GET_PIPELINE_STEP_FOR_REPOSITORY, workspace, repoSlug, pipelineUuid, stepUuid),
                BitbucketPipelineStep.class);
    }

    /**
     * Get pipeline step log for repository ({@code GET
     * /repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}/steps/{step_uuid}/log}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pipelineUuid the pipeline uuid
     * @param stepUuid the step uuid
     * @return the text of the body
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code pipelineUuid} or {@code stepUuid}
     *     is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public String getPipelineStepLogForRepository(
            final String workspace, final String repoSlug, final String pipelineUuid, final String stepUuid)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(pipelineUuid, PARAM_PIPELINEUUID);
        requireNotBlank(stepUuid, PARAM_STEPUUID);
        return fetchText(get(GET_PIPELINE_STEP_LOG_FOR_REPOSITORY, workspace, repoSlug, pipelineUuid, stepUuid)
                .withHeader(PARAM_ACCEPT, "text/plain, */*;q=0.1"));
    }

    /**
     * Get pipeline container log ({@code GET
     * /repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}/steps/{step_uuid}/logs/{log_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pipelineUuid the pipeline uuid
     * @param stepUuid the step uuid
     * @param logUuid the log uuid
     * @return the text of the body
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code pipelineUuid}, {@code stepUuid}
     *     or {@code logUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public String getPipelineContainerLog(
            final String workspace,
            final String repoSlug,
            final String pipelineUuid,
            final String stepUuid,
            final String logUuid)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(pipelineUuid, PARAM_PIPELINEUUID);
        requireNotBlank(stepUuid, PARAM_STEPUUID);
        requireNotBlank(logUuid, "logUuid");
        return fetchText(get(GET_PIPELINE_CONTAINER_LOG, workspace, repoSlug, pipelineUuid, stepUuid, logUuid)
                .withHeader(PARAM_ACCEPT, "text/plain, */*;q=0.1"));
    }

    /**
     * Start pipeline step for repository ({@code POST
     * /repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}/steps/{step_uuid}/start}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pipelineUuid the pipeline uuid
     * @param stepUuid the step uuid
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code pipelineUuid} or {@code stepUuid}
     *     is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void startPipelineStepForRepository(
            final String workspace, final String repoSlug, final String pipelineUuid, final String stepUuid)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(pipelineUuid, PARAM_PIPELINEUUID);
        requireNotBlank(stepUuid, PARAM_STEPUUID);
        caller.send(post(START_PIPELINE_STEP_FOR_REPOSITORY, workspace, repoSlug, pipelineUuid, stepUuid));
    }

    /**
     * Get pipeline test reports ({@code GET
     * /repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}/steps/{step_uuid}/test_reports}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pipelineUuid the pipeline uuid
     * @param stepUuid the step uuid
     * @return the text of the body
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code pipelineUuid} or {@code stepUuid}
     *     is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public String getPipelineTestReports(
            final String workspace, final String repoSlug, final String pipelineUuid, final String stepUuid)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(pipelineUuid, PARAM_PIPELINEUUID);
        requireNotBlank(stepUuid, PARAM_STEPUUID);
        return fetchText(get(GET_PIPELINE_TEST_REPORTS, workspace, repoSlug, pipelineUuid, stepUuid)
                .withHeader(PARAM_ACCEPT, ACCEPT_APPLICATION_JSON));
    }

    /**
     * Get pipeline test report test cases ({@code GET
     * /repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}/steps/{step_uuid}/test_reports/test_cases}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pipelineUuid the pipeline uuid
     * @param stepUuid the step uuid
     * @return the text of the body
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code pipelineUuid} or {@code stepUuid}
     *     is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public String getPipelineTestReportTestCases(
            final String workspace, final String repoSlug, final String pipelineUuid, final String stepUuid)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(pipelineUuid, PARAM_PIPELINEUUID);
        requireNotBlank(stepUuid, PARAM_STEPUUID);
        return fetchText(get(GET_PIPELINE_TEST_REPORT_TEST_CASES, workspace, repoSlug, pipelineUuid, stepUuid)
                .withHeader(PARAM_ACCEPT, ACCEPT_APPLICATION_JSON));
    }

    /**
     * Get pipeline test report test case reasons ({@code GET
     * /repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}/steps/{step_uuid}/test_reports/test_cases/{test_case_uuid}/test_case_reasons}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pipelineUuid the pipeline uuid
     * @param stepUuid the step uuid
     * @param testCaseUuid the test case uuid
     * @return the text of the body
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code pipelineUuid}, {@code stepUuid}
     *     or {@code testCaseUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public String getPipelineTestReportTestCaseReasons(
            final String workspace,
            final String repoSlug,
            final String pipelineUuid,
            final String stepUuid,
            final String testCaseUuid)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(pipelineUuid, PARAM_PIPELINEUUID);
        requireNotBlank(stepUuid, PARAM_STEPUUID);
        requireNotBlank(testCaseUuid, "testCaseUuid");
        return fetchText(
                get(GET_PIPELINE_TEST_REPORT_TEST_CASE_REASO, workspace, repoSlug, pipelineUuid, stepUuid, testCaseUuid)
                        .withHeader(PARAM_ACCEPT, ACCEPT_APPLICATION_JSON));
    }

    /**
     * Stop pipeline ({@code POST /repositories/{workspace}/{repo_slug}/pipelines/{pipeline_uuid}/stopPipeline}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pipelineUuid the pipeline uuid
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code pipelineUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void stopPipeline(final String workspace, final String repoSlug, final String pipelineUuid)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(pipelineUuid, PARAM_PIPELINEUUID);
        caller.send(post(STOP_PIPELINE, workspace, repoSlug, pipelineUuid));
    }

    /**
     * Get repository pipeline config ({@code GET /repositories/{workspace}/{repo_slug}/pipelines_config}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketPipelinesConfig> getRepositoryPipelineConfig(final String workspace, final String repoSlug)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.find(get(GET_REPOSITORY_PIPELINE_CONFIG, workspace, repoSlug), BitbucketPipelinesConfig.class);
    }

    /**
     * Update repository pipeline config ({@code PUT /repositories/{workspace}/{repo_slug}/pipelines_config}).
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
    public BitbucketPipelinesConfig updateRepositoryPipelineConfig(
            final String workspace, final String repoSlug, final BitbucketUpdateRepositoryPipelineConfigPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_REPOSITORY_PIPELINE_CONFIG, workspace, repoSlug), payload),
                BitbucketPipelinesConfig.class);
    }

    /**
     * Update repository build number ({@code PUT /repositories/{workspace}/{repo_slug}/pipelines_config/build_number}).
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
    public BitbucketPipelineBuildNumber updateRepositoryBuildNumber(
            final String workspace, final String repoSlug, final BitbucketUpdateRepositoryBuildNumberPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(UPDATE_REPOSITORY_BUILD_NUMBER, workspace, repoSlug), payload),
                BitbucketPipelineBuildNumber.class);
    }

    /**
     * List repository pipeline schedules ({@code GET
     * /repositories/{workspace}/{repo_slug}/pipelines_config/schedules}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPipelineSchedule> listRepositoryPipelineSchedules(
            final String workspace, final String repoSlug) throws IOException {
        return listRepositoryPipelineSchedules(workspace, repoSlug, BitbucketPageRequest.byPage());
    }

    /**
     * List repository pipeline schedules ({@code GET
     * /repositories/{workspace}/{repo_slug}/pipelines_config/schedules}).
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
    public BitbucketPage<BitbucketPipelineSchedule> listRepositoryPipelineSchedules(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPOSITORY_PIPELINE_SCHEDULES,
                Map.of(),
                request,
                PAGINATED_PIPELINE_SCHEDULES_PAGE_SPEC,
                workspace,
                repoSlug);
    }

    /**
     * Create repository pipeline schedule ({@code POST
     * /repositories/{workspace}/{repo_slug}/pipelines_config/schedules}).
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
    public BitbucketPipelineSchedule createRepositoryPipelineSchedule(
            final String workspace,
            final String repoSlug,
            final BitbucketCreateRepositoryPipelineSchedulePayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_REPOSITORY_PIPELINE_SCHEDULES, workspace, repoSlug), payload),
                BitbucketPipelineSchedule.class);
    }

    /**
     * Get repository pipeline schedule ({@code GET
     * /repositories/{workspace}/{repo_slug}/pipelines_config/schedules/{schedule_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param scheduleUuid the schedule uuid
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code scheduleUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketPipelineSchedule> getRepositoryPipelineSchedule(
            final String workspace, final String repoSlug, final String scheduleUuid) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(scheduleUuid, PARAM_SCHEDULEUUID);
        return caller.find(
                get(GET_REPOSITORY_PIPELINE_SCHEDULE, workspace, repoSlug, scheduleUuid),
                BitbucketPipelineSchedule.class);
    }

    /**
     * Update repository pipeline schedule ({@code PUT
     * /repositories/{workspace}/{repo_slug}/pipelines_config/schedules/{schedule_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param scheduleUuid the schedule uuid
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code scheduleUuid} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPipelineSchedule updateRepositoryPipelineSchedule(
            final String workspace,
            final String repoSlug,
            final String scheduleUuid,
            final BitbucketUpdateRepositoryPipelineSchedulePayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(scheduleUuid, PARAM_SCHEDULEUUID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_REPOSITORY_PIPELINE_SCHEDULE, workspace, repoSlug, scheduleUuid), payload),
                BitbucketPipelineSchedule.class);
    }

    /**
     * Delete repository pipeline schedule ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/pipelines_config/schedules/{schedule_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param scheduleUuid the schedule uuid
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code scheduleUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteRepositoryPipelineSchedule(
            final String workspace, final String repoSlug, final String scheduleUuid) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(scheduleUuid, PARAM_SCHEDULEUUID);
        caller.send(delete(GET_REPOSITORY_PIPELINE_SCHEDULE, workspace, repoSlug, scheduleUuid));
    }

    /**
     * List repository pipeline schedule executions ({@code GET
     * /repositories/{workspace}/{repo_slug}/pipelines_config/schedules/{schedule_uuid}/executions}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param scheduleUuid the schedule uuid
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code scheduleUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPipelineScheduleExecution> listRepositoryPipelineScheduleExecutions(
            final String workspace, final String repoSlug, final String scheduleUuid) throws IOException {
        return listRepositoryPipelineScheduleExecutions(
                workspace, repoSlug, scheduleUuid, BitbucketPageRequest.byPage());
    }

    /**
     * List repository pipeline schedule executions ({@code GET
     * /repositories/{workspace}/{repo_slug}/pipelines_config/schedules/{schedule_uuid}/executions}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param scheduleUuid the schedule uuid
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code scheduleUuid} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPipelineScheduleExecution> listRepositoryPipelineScheduleExecutions(
            final String workspace,
            final String repoSlug,
            final String scheduleUuid,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(scheduleUuid, PARAM_SCHEDULEUUID);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPOSITORY_PIPELINE_SCHEDULE_EXECUT,
                Map.of(),
                request,
                PAGINATED_PIPELINE_SCHEDULE_EXECUTIONS_PAGE_SPEC,
                workspace,
                repoSlug,
                scheduleUuid);
    }

    /**
     * Get repository pipeline ssh key pair ({@code GET
     * /repositories/{workspace}/{repo_slug}/pipelines_config/ssh/key_pair}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketPipelineSshKeyPair> getRepositoryPipelineSshKeyPair(
            final String workspace, final String repoSlug) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.find(
                get(GET_REPOSITORY_PIPELINE_SSH_KEY_PAIR, workspace, repoSlug), BitbucketPipelineSshKeyPair.class);
    }

    /**
     * Update repository pipeline key pair ({@code PUT
     * /repositories/{workspace}/{repo_slug}/pipelines_config/ssh/key_pair}).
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
    public BitbucketPipelineSshKeyPair updateRepositoryPipelineKeyPair(
            final String workspace,
            final String repoSlug,
            final BitbucketUpdateRepositoryPipelineKeyPairPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_REPOSITORY_PIPELINE_SSH_KEY_PAIR, workspace, repoSlug), payload),
                BitbucketPipelineSshKeyPair.class);
    }

    /**
     * Delete repository pipeline key pair ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/pipelines_config/ssh/key_pair}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteRepositoryPipelineKeyPair(final String workspace, final String repoSlug) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        caller.send(delete(GET_REPOSITORY_PIPELINE_SSH_KEY_PAIR, workspace, repoSlug));
    }

    /**
     * List repository pipeline known hosts ({@code GET
     * /repositories/{workspace}/{repo_slug}/pipelines_config/ssh/known_hosts}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPipelineKnownHost> listRepositoryPipelineKnownHosts(
            final String workspace, final String repoSlug) throws IOException {
        return listRepositoryPipelineKnownHosts(workspace, repoSlug, BitbucketPageRequest.byPage());
    }

    /**
     * List repository pipeline known hosts ({@code GET
     * /repositories/{workspace}/{repo_slug}/pipelines_config/ssh/known_hosts}).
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
    public BitbucketPage<BitbucketPipelineKnownHost> listRepositoryPipelineKnownHosts(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPOSITORY_PIPELINE_KNOWN_HOSTS,
                Map.of(),
                request,
                PAGINATED_PIPELINE_KNOWN_HOSTS_PAGE_SPEC,
                workspace,
                repoSlug);
    }

    /**
     * Create repository pipeline known host ({@code POST
     * /repositories/{workspace}/{repo_slug}/pipelines_config/ssh/known_hosts}).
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
    public BitbucketPipelineKnownHost createRepositoryPipelineKnownHost(
            final String workspace,
            final String repoSlug,
            final BitbucketCreateRepositoryPipelineKnownHostPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_REPOSITORY_PIPELINE_KNOWN_HOSTS, workspace, repoSlug), payload),
                BitbucketPipelineKnownHost.class);
    }

    /**
     * Get repository pipeline known host ({@code GET
     * /repositories/{workspace}/{repo_slug}/pipelines_config/ssh/known_hosts/{known_host_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param knownHostUuid the known host uuid
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code knownHostUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketPipelineKnownHost> getRepositoryPipelineKnownHost(
            final String workspace, final String repoSlug, final String knownHostUuid) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(knownHostUuid, PARAM_KNOWNHOSTUUID);
        return caller.find(
                get(GET_REPOSITORY_PIPELINE_KNOWN_HOST, workspace, repoSlug, knownHostUuid),
                BitbucketPipelineKnownHost.class);
    }

    /**
     * Update repository pipeline known host ({@code PUT
     * /repositories/{workspace}/{repo_slug}/pipelines_config/ssh/known_hosts/{known_host_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param knownHostUuid the known host uuid
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code knownHostUuid} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPipelineKnownHost updateRepositoryPipelineKnownHost(
            final String workspace,
            final String repoSlug,
            final String knownHostUuid,
            final BitbucketUpdateRepositoryPipelineKnownHostPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(knownHostUuid, PARAM_KNOWNHOSTUUID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_REPOSITORY_PIPELINE_KNOWN_HOST, workspace, repoSlug, knownHostUuid), payload),
                BitbucketPipelineKnownHost.class);
    }

    /**
     * Delete repository pipeline known host ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/pipelines_config/ssh/known_hosts/{known_host_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param knownHostUuid the known host uuid
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code knownHostUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteRepositoryPipelineKnownHost(
            final String workspace, final String repoSlug, final String knownHostUuid) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(knownHostUuid, PARAM_KNOWNHOSTUUID);
        caller.send(delete(GET_REPOSITORY_PIPELINE_KNOWN_HOST, workspace, repoSlug, knownHostUuid));
    }

    /**
     * List repository pipeline variables ({@code GET
     * /repositories/{workspace}/{repo_slug}/pipelines_config/variables}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPipelineVariable> listRepositoryPipelineVariables(
            final String workspace, final String repoSlug) throws IOException {
        return listRepositoryPipelineVariables(workspace, repoSlug, BitbucketPageRequest.byPage());
    }

    /**
     * List repository pipeline variables ({@code GET
     * /repositories/{workspace}/{repo_slug}/pipelines_config/variables}).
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
    public BitbucketPage<BitbucketPipelineVariable> listRepositoryPipelineVariables(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPOSITORY_PIPELINE_VARIABLES,
                Map.of(),
                request,
                PAGINATED_PIPELINE_VARIABLES_PAGE_SPEC,
                workspace,
                repoSlug);
    }

    /**
     * Create repository pipeline variable ({@code POST
     * /repositories/{workspace}/{repo_slug}/pipelines_config/variables}).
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
    public BitbucketPipelineVariable createRepositoryPipelineVariable(
            final String workspace,
            final String repoSlug,
            final BitbucketCreateRepositoryPipelineVariablePayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_REPOSITORY_PIPELINE_VARIABLES, workspace, repoSlug), payload),
                BitbucketPipelineVariable.class);
    }

    /**
     * Get repository pipeline variable ({@code GET
     * /repositories/{workspace}/{repo_slug}/pipelines_config/variables/{variable_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param variableUuid the variable uuid
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code variableUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketPipelineVariable> getRepositoryPipelineVariable(
            final String workspace, final String repoSlug, final String variableUuid) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(variableUuid, PARAM_VARIABLEUUID);
        return caller.find(
                get(GET_REPOSITORY_PIPELINE_VARIABLE, workspace, repoSlug, variableUuid),
                BitbucketPipelineVariable.class);
    }

    /**
     * Update repository pipeline variable ({@code PUT
     * /repositories/{workspace}/{repo_slug}/pipelines_config/variables/{variable_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param variableUuid the variable uuid
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code variableUuid} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPipelineVariable updateRepositoryPipelineVariable(
            final String workspace,
            final String repoSlug,
            final String variableUuid,
            final BitbucketUpdateRepositoryPipelineVariablePayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(variableUuid, PARAM_VARIABLEUUID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_REPOSITORY_PIPELINE_VARIABLE, workspace, repoSlug, variableUuid), payload),
                BitbucketPipelineVariable.class);
    }

    /**
     * Delete repository pipeline variable ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/pipelines_config/variables/{variable_uuid}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param variableUuid the variable uuid
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code variableUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteRepositoryPipelineVariable(
            final String workspace, final String repoSlug, final String variableUuid) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(variableUuid, PARAM_VARIABLEUUID);
        caller.send(delete(GET_REPOSITORY_PIPELINE_VARIABLE, workspace, repoSlug, variableUuid));
    }

    /**
     * List pipeline variables for team ({@code GET /teams/{username}/pipelines_config/variables}).
     *
     * @param username the username
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public BitbucketPage<BitbucketPipelineVariable> listPipelineVariablesForTeam(final String username)
            throws IOException {
        return listPipelineVariablesForTeam(username, BitbucketPageRequest.byPage());
    }

    /**
     * List pipeline variables for team ({@code GET /teams/{username}/pipelines_config/variables}).
     *
     * @param username the username
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public BitbucketPage<BitbucketPipelineVariable> listPipelineVariablesForTeam(
            final String username, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_PIPELINE_VARIABLES_FOR_TEAM, Map.of(), request, PAGINATED_PIPELINE_VARIABLES_PAGE_SPEC, username);
    }

    /**
     * Create pipeline variable for team ({@code POST /teams/{username}/pipelines_config/variables}).
     *
     * @param username the username
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public BitbucketPipelineVariable createPipelineVariableForTeam(
            final String username, final BitbucketCreatePipelineVariableForTeamPayload payload) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_PIPELINE_VARIABLES_FOR_TEAM, username), payload),
                BitbucketPipelineVariable.class);
    }

    /**
     * Create pipeline variable for team ({@code POST /teams/{username}/pipelines_config/variables}).
     *
     * @param username the username
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public BitbucketPipelineVariable createPipelineVariableForTeam(final String username) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        return caller.fetch(post(LIST_PIPELINE_VARIABLES_FOR_TEAM, username), BitbucketPipelineVariable.class);
    }

    /**
     * Get pipeline variable for team ({@code GET /teams/{username}/pipelines_config/variables/{variable_uuid}}).
     *
     * @param username the username
     * @param variableUuid the variable uuid
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code username} or {@code variableUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public Optional<BitbucketPipelineVariable> getPipelineVariableForTeam(
            final String username, final String variableUuid) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNotBlank(variableUuid, PARAM_VARIABLEUUID);
        return caller.find(
                get(GET_PIPELINE_VARIABLE_FOR_TEAM, username, variableUuid), BitbucketPipelineVariable.class);
    }

    /**
     * Update pipeline variable for team ({@code PUT /teams/{username}/pipelines_config/variables/{variable_uuid}}).
     *
     * @param username the username
     * @param variableUuid the variable uuid
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code username} or {@code variableUuid} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public BitbucketPipelineVariable updatePipelineVariableForTeam(
            final String username,
            final String variableUuid,
            final BitbucketUpdatePipelineVariableForTeamPayload payload)
            throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNotBlank(variableUuid, PARAM_VARIABLEUUID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_PIPELINE_VARIABLE_FOR_TEAM, username, variableUuid), payload),
                BitbucketPipelineVariable.class);
    }

    /**
     * Delete pipeline variable for team ({@code DELETE /teams/{username}/pipelines_config/variables/{variable_uuid}}).
     *
     * @param username the username
     * @param variableUuid the variable uuid
     * @throws IllegalArgumentException if {@code username} or {@code variableUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public void deletePipelineVariableForTeam(final String username, final String variableUuid) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNotBlank(variableUuid, PARAM_VARIABLEUUID);
        caller.send(delete(GET_PIPELINE_VARIABLE_FOR_TEAM, username, variableUuid));
    }

    /**
     * List pipeline variables for user ({@code GET /users/{selected_user}/pipelines_config/variables}).
     *
     * @param selectedUser the selected user
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code selectedUser} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public BitbucketPage<BitbucketPipelineVariable> listPipelineVariablesForUser(final String selectedUser)
            throws IOException {
        return listPipelineVariablesForUser(selectedUser, BitbucketPageRequest.byPage());
    }

    /**
     * List pipeline variables for user ({@code GET /users/{selected_user}/pipelines_config/variables}).
     *
     * @param selectedUser the selected user
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code selectedUser} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public BitbucketPage<BitbucketPipelineVariable> listPipelineVariablesForUser(
            final String selectedUser, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_PIPELINE_VARIABLES_FOR_USER,
                Map.of(),
                request,
                PAGINATED_PIPELINE_VARIABLES_PAGE_SPEC,
                selectedUser);
    }

    /**
     * Create pipeline variable for user ({@code POST /users/{selected_user}/pipelines_config/variables}).
     *
     * @param selectedUser the selected user
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code selectedUser} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public BitbucketPipelineVariable createPipelineVariableForUser(
            final String selectedUser, final BitbucketCreatePipelineVariableForUserPayload payload) throws IOException {
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_PIPELINE_VARIABLES_FOR_USER, selectedUser), payload),
                BitbucketPipelineVariable.class);
    }

    /**
     * Create pipeline variable for user ({@code POST /users/{selected_user}/pipelines_config/variables}).
     *
     * @param selectedUser the selected user
     * @return the resource
     * @throws IllegalArgumentException if {@code selectedUser} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public BitbucketPipelineVariable createPipelineVariableForUser(final String selectedUser) throws IOException {
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        return caller.fetch(post(LIST_PIPELINE_VARIABLES_FOR_USER, selectedUser), BitbucketPipelineVariable.class);
    }

    /**
     * Get pipeline variable for user ({@code GET /users/{selected_user}/pipelines_config/variables/{variable_uuid}}).
     *
     * @param selectedUser the selected user
     * @param variableUuid the variable uuid
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code selectedUser} or {@code variableUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public Optional<BitbucketPipelineVariable> getPipelineVariableForUser(
            final String selectedUser, final String variableUuid) throws IOException {
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        requireNotBlank(variableUuid, PARAM_VARIABLEUUID);
        return caller.find(
                get(GET_PIPELINE_VARIABLE_FOR_USER, selectedUser, variableUuid), BitbucketPipelineVariable.class);
    }

    /**
     * Update pipeline variable for user ({@code PUT
     * /users/{selected_user}/pipelines_config/variables/{variable_uuid}}).
     *
     * @param selectedUser the selected user
     * @param variableUuid the variable uuid
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code selectedUser} or {@code variableUuid} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public BitbucketPipelineVariable updatePipelineVariableForUser(
            final String selectedUser,
            final String variableUuid,
            final BitbucketUpdatePipelineVariableForUserPayload payload)
            throws IOException {
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        requireNotBlank(variableUuid, PARAM_VARIABLEUUID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_PIPELINE_VARIABLE_FOR_USER, selectedUser, variableUuid), payload),
                BitbucketPipelineVariable.class);
    }

    /**
     * Delete pipeline variable for user ({@code DELETE
     * /users/{selected_user}/pipelines_config/variables/{variable_uuid}}).
     *
     * @param selectedUser the selected user
     * @param variableUuid the variable uuid
     * @throws IllegalArgumentException if {@code selectedUser} or {@code variableUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public void deletePipelineVariableForUser(final String selectedUser, final String variableUuid) throws IOException {
        requireNotBlank(selectedUser, PARAM_SELECTEDUSER);
        requireNotBlank(variableUuid, PARAM_VARIABLEUUID);
        caller.send(delete(GET_PIPELINE_VARIABLE_FOR_USER, selectedUser, variableUuid));
    }

    /**
     * Get oidc configuration ({@code GET
     * /workspaces/{workspace}/pipelines-config/identity/oidc/.well-known/openid-configuration}).
     *
     * @param workspace the workspace
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketGetOidcConfigurationResponse> getOidcConfiguration(final String workspace)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        return caller.find(get(GET_OIDC_CONFIGURATION, workspace), BitbucketGetOidcConfigurationResponse.class);
    }

    /**
     * Get oidc keys ({@code GET /workspaces/{workspace}/pipelines-config/identity/oidc/keys.json}).
     *
     * @param workspace the workspace
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketGetOidcKeysResponse> getOidcKeys(final String workspace) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        return caller.find(get(GET_OIDC_KEYS, workspace), BitbucketGetOidcKeysResponse.class);
    }

    /**
     * List workspace runners ({@code GET /workspaces/{workspace}/pipelines-config/runners}).
     *
     * @param workspace the workspace
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPipelineRunner> listWorkspaceRunners(final String workspace) throws IOException {
        return listWorkspaceRunners(workspace, BitbucketPageRequest.byPage());
    }

    /**
     * List workspace runners ({@code GET /workspaces/{workspace}/pipelines-config/runners}).
     *
     * @param workspace the workspace
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPipelineRunner> listWorkspaceRunners(
            final String workspace, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_WORKSPACE_RUNNERS, Map.of(), request, PAGINATED_PIPELINE_RUNNERS_PAGE_SPEC, workspace);
    }

    /**
     * Create workspace runner ({@code POST /workspaces/{workspace}/pipelines-config/runners}).
     *
     * @param workspace the workspace
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPipelineRunner createWorkspaceRunner(
            final String workspace, final BitbucketCreateWorkspaceRunnerPayload payload) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_WORKSPACE_RUNNERS, workspace), payload), BitbucketPipelineRunner.class);
    }

    /**
     * Get workspace runner ({@code GET /workspaces/{workspace}/pipelines-config/runners/{runner_uuid}}).
     *
     * @param workspace the workspace
     * @param runnerUuid the runner uuid
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} or {@code runnerUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketPipelineRunner> getWorkspaceRunner(final String workspace, final String runnerUuid)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(runnerUuid, PARAM_RUNNERUUID);
        return caller.find(get(GET_WORKSPACE_RUNNER, workspace, runnerUuid), BitbucketPipelineRunner.class);
    }

    /**
     * Update workspace runner ({@code PUT /workspaces/{workspace}/pipelines-config/runners/{runner_uuid}}).
     *
     * @param workspace the workspace
     * @param runnerUuid the runner uuid
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code runnerUuid} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPipelineRunner updateWorkspaceRunner(
            final String workspace, final String runnerUuid, final BitbucketUpdateWorkspaceRunnerPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(runnerUuid, PARAM_RUNNERUUID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_WORKSPACE_RUNNER, workspace, runnerUuid), payload), BitbucketPipelineRunner.class);
    }

    /**
     * Delete workspace runner ({@code DELETE /workspaces/{workspace}/pipelines-config/runners/{runner_uuid}}).
     *
     * @param workspace the workspace
     * @param runnerUuid the runner uuid
     * @throws IllegalArgumentException if {@code workspace} or {@code runnerUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteWorkspaceRunner(final String workspace, final String runnerUuid) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(runnerUuid, PARAM_RUNNERUUID);
        caller.send(delete(GET_WORKSPACE_RUNNER, workspace, runnerUuid));
    }

    /**
     * List pipeline variables for workspace ({@code GET /workspaces/{workspace}/pipelines-config/variables}).
     *
     * @param workspace the workspace
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPipelineVariable> listPipelineVariablesForWorkspace(final String workspace)
            throws IOException {
        return listPipelineVariablesForWorkspace(workspace, BitbucketPageRequest.byPage());
    }

    /**
     * List pipeline variables for workspace ({@code GET /workspaces/{workspace}/pipelines-config/variables}).
     *
     * @param workspace the workspace
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPipelineVariable> listPipelineVariablesForWorkspace(
            final String workspace, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_PIPELINE_VARIABLES_FOR_WORKSPACE,
                Map.of(),
                request,
                PAGINATED_PIPELINE_VARIABLES_PAGE_SPEC,
                workspace);
    }

    /**
     * Create pipeline variable for workspace ({@code POST /workspaces/{workspace}/pipelines-config/variables}).
     *
     * @param workspace the workspace
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPipelineVariable createPipelineVariableForWorkspace(
            final String workspace, final BitbucketCreatePipelineVariableForWorkspacePayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_PIPELINE_VARIABLES_FOR_WORKSPACE, workspace), payload),
                BitbucketPipelineVariable.class);
    }

    /**
     * Create pipeline variable for workspace ({@code POST /workspaces/{workspace}/pipelines-config/variables}).
     *
     * @param workspace the workspace
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPipelineVariable createPipelineVariableForWorkspace(final String workspace) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        return caller.fetch(post(LIST_PIPELINE_VARIABLES_FOR_WORKSPACE, workspace), BitbucketPipelineVariable.class);
    }

    /**
     * Get pipeline variable for workspace ({@code GET
     * /workspaces/{workspace}/pipelines-config/variables/{variable_uuid}}).
     *
     * @param workspace the workspace
     * @param variableUuid the variable uuid
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} or {@code variableUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketPipelineVariable> getPipelineVariableForWorkspace(
            final String workspace, final String variableUuid) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(variableUuid, PARAM_VARIABLEUUID);
        return caller.find(
                get(GET_PIPELINE_VARIABLE_FOR_WORKSPACE, workspace, variableUuid), BitbucketPipelineVariable.class);
    }

    /**
     * Update pipeline variable for workspace ({@code PUT
     * /workspaces/{workspace}/pipelines-config/variables/{variable_uuid}}).
     *
     * @param workspace the workspace
     * @param variableUuid the variable uuid
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code variableUuid} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPipelineVariable updatePipelineVariableForWorkspace(
            final String workspace,
            final String variableUuid,
            final BitbucketUpdatePipelineVariableForWorkspacePayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(variableUuid, PARAM_VARIABLEUUID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_PIPELINE_VARIABLE_FOR_WORKSPACE, workspace, variableUuid), payload),
                BitbucketPipelineVariable.class);
    }

    /**
     * Delete pipeline variable for workspace ({@code DELETE
     * /workspaces/{workspace}/pipelines-config/variables/{variable_uuid}}).
     *
     * @param workspace the workspace
     * @param variableUuid the variable uuid
     * @throws IllegalArgumentException if {@code workspace} or {@code variableUuid} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deletePipelineVariableForWorkspace(final String workspace, final String variableUuid)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(variableUuid, PARAM_VARIABLEUUID);
        caller.send(delete(GET_PIPELINE_VARIABLE_FOR_WORKSPACE, workspace, variableUuid));
    }
}
