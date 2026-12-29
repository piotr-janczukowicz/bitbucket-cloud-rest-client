package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketListSpec;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketResourceApi;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketApiException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommentResolution;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommit;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitStatus;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketDefaultReviewerAndType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedAccounts;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedChangeset;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedCommitStatuses;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedDefaultReviewerAndType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedPullRequests;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketParticipant;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestComment;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.nio.file.Path;
import java.util.Map;
import java.util.Optional;

public final class BitbucketPullRequestsApi extends BitbucketResourceApi {
    private static final String ACCEPT_ANY = "*/*";
    private static final String PARAM_ACCEPT = "Accept";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_OUT = "out";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPOSLUG = "repoSlug";
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_TARGET = "target";
    private static final String PARAM_TARGETUSERNAME = "targetUsername";
    private static final String PARAM_WORKSPACE = "workspace";
    private static final PathTemplate LIST_PULL_REQUESTS_FOR_COMMIT =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/commit/{commit}/pullrequests");
    private static final PathTemplate LIST_DEFAULT_REVIEWERS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/default-reviewers");
    private static final PathTemplate GET_DEFAULT_REVIEWER =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/default-reviewers/{target_username}");
    private static final PathTemplate LIST_EFFECTIVE_DEFAULT_REVIEWERS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/effective-default-reviewers");
    private static final PathTemplate LIST_REPOSITORY_PULL_REQUESTS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pullrequests");
    private static final PathTemplate LIST_REPOSITORY_PULL_REQUEST_ACTIVITY_LO =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pullrequests/activity");
    private static final PathTemplate GET_PULL_REQUEST =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}");
    private static final PathTemplate LIST_ACTIVITY_LOG_FOR_PULL_REQUEST =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/activity");
    private static final PathTemplate APPROVE_PULL_REQUEST =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/approve");
    private static final PathTemplate LIST_PULL_REQUEST_COMMENTS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/comments");
    private static final PathTemplate GET_PULL_REQUEST_COMMENT = PathTemplate.of(
            "/repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/comments/{comment_id}");
    private static final PathTemplate RESOLVE_COMMENT_THREAD = PathTemplate.of(
            "/repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/comments/{comment_id}/resolve");
    private static final PathTemplate LIST_COMMITS_ON_PULL_REQUEST =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/commits");
    private static final PathTemplate GET_FILE_CONFLICTS_FOR_PULL_REQUEST =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/conflicts");
    private static final PathTemplate DECLINE_PULL_REQUEST =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/decline");
    private static final PathTemplate GET_PULL_REQUEST_DIFF =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/diff");
    private static final PathTemplate GET_DIFF_STAT_FOR_PULL_REQUEST =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/diffstat");
    private static final PathTemplate MERGE_PULL_REQUEST =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/merge");
    private static final PathTemplate GET_MERGE_TASK_STATUS_FOR_PULL_REQUEST = PathTemplate.of(
            "/repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/merge/task-status/{task_id}");
    private static final PathTemplate LIST_PULL_REQUEST_MERGEABILITY_CHECKS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/mergeability/checks");
    private static final PathTemplate GET_PATCH_FOR_PULL_REQUEST =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/patch");
    private static final PathTemplate CREATE_PULL_REQUEST_CHANGE_REQUEST =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/request-changes");
    private static final PathTemplate LIST_COMMIT_STATUSES_FOR_PULL_REQUEST =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/statuses");
    private static final PathTemplate LIST_PULL_REQUEST_TASKS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/tasks");
    private static final PathTemplate GET_PULL_REQUEST_TASK =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/tasks/{task_id}");
    private static final BitbucketListSpec<BitbucketPullRequest> PAGINATED_PULL_REQUESTS_PAGE_MAX_50_SPEC =
            BitbucketListSpec.cloud(
                            JsonTypes.of(BitbucketPaginatedPullRequests.class),
                            BitbucketPaginatedPullRequests::values,
                            BitbucketPaginatedPullRequests::next,
                            BitbucketPaginatedPullRequests::size)
                    .withMaxPerPage(50);
    private static final BitbucketListSpec<BitbucketAccount> PAGINATED_ACCOUNTS_PAGE_SPEC = BitbucketListSpec.cloud(
            JsonTypes.of(BitbucketPaginatedAccounts.class),
            BitbucketPaginatedAccounts::values,
            BitbucketPaginatedAccounts::next,
            BitbucketPaginatedAccounts::size);
    private static final BitbucketListSpec<BitbucketDefaultReviewerAndType>
            PAGINATED_DEFAULT_REVIEWER_AND_TYPE_PAGE_SPEC = BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedDefaultReviewerAndType.class),
                    BitbucketPaginatedDefaultReviewerAndType::values,
                    BitbucketPaginatedDefaultReviewerAndType::next,
                    BitbucketPaginatedDefaultReviewerAndType::size);
    private static final BitbucketListSpec<BitbucketPullRequestActivity>
            LIST_REPOSITORY_PULL_REQUEST_ACTIVITY_LOG_RESPONSE_PAGE_MAX_50_SPEC = BitbucketListSpec.cloud(
                            JsonTypes.of(BitbucketListRepositoryPullRequestActivityLogResponse.class),
                            BitbucketListRepositoryPullRequestActivityLogResponse::values,
                            BitbucketListRepositoryPullRequestActivityLogResponse::next,
                            w -> null)
                    .withMaxPerPage(50);
    private static final BitbucketListSpec<BitbucketPullRequestActivity>
            LIST_ACTIVITY_LOG_FOR_PULL_REQUEST_RESPONSE_PAGE_MAX_50_SPEC = BitbucketListSpec.cloud(
                            JsonTypes.of(BitbucketListActivityLogForPullRequestResponse.class),
                            BitbucketListActivityLogForPullRequestResponse::values,
                            BitbucketListActivityLogForPullRequestResponse::next,
                            w -> null)
                    .withMaxPerPage(50);
    private static final BitbucketListSpec<BitbucketPullRequestComment> PAGINATED_PULL_REQUEST_COMMENTS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedPullRequestComments.class),
                    BitbucketPaginatedPullRequestComments::values,
                    BitbucketPaginatedPullRequestComments::next,
                    BitbucketPaginatedPullRequestComments::size);
    private static final BitbucketListSpec<BitbucketCommit> PAGINATED_CHANGESET_PAGE_SPEC = BitbucketListSpec.cloud(
            JsonTypes.of(BitbucketPaginatedChangeset.class),
            BitbucketPaginatedChangeset::values,
            BitbucketPaginatedChangeset::next,
            BitbucketPaginatedChangeset::size);
    private static final BitbucketListSpec<BitbucketCommitStatus> PAGINATED_COMMIT_STATUSES_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedCommitStatuses.class),
                    BitbucketPaginatedCommitStatuses::values,
                    BitbucketPaginatedCommitStatuses::next,
                    BitbucketPaginatedCommitStatuses::size);
    private static final BitbucketListSpec<BitbucketPullRequestCommentTask> PAGINATED_TASKS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedTasks.class),
                    BitbucketPaginatedTasks::values,
                    BitbucketPaginatedTasks::next,
                    BitbucketPaginatedTasks::size);

    public BitbucketPullRequestsApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * List pull requests for commit ({@code GET /repositories/{workspace}/{repo_slug}/commit/{commit}/pullrequests}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code commit} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPullRequest> listPullRequestsForCommit(
            final String workspace, final String repoSlug, final String commit) throws IOException {
        return listPullRequestsForCommit(
                workspace,
                repoSlug,
                commit,
                BitbucketListPullRequestsForCommitFilter.empty(),
                BitbucketPageRequest.byPage());
    }

    /**
     * List pull requests for commit ({@code GET /repositories/{workspace}/{repo_slug}/commit/{commit}/pullrequests}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code commit} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPullRequest> listPullRequestsForCommit(
            final String workspace, final String repoSlug, final String commit, final BitbucketPageRequest request)
            throws IOException {
        return listPullRequestsForCommit(
                workspace, repoSlug, commit, BitbucketListPullRequestsForCommitFilter.empty(), request);
    }

    /**
     * List pull requests for commit ({@code GET /repositories/{workspace}/{repo_slug}/commit/{commit}/pullrequests}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code commit} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPullRequest> listPullRequestsForCommit(
            final String workspace,
            final String repoSlug,
            final String commit,
            final BitbucketListPullRequestsForCommitFilter filter)
            throws IOException {
        return listPullRequestsForCommit(workspace, repoSlug, commit, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List pull requests for commit ({@code GET /repositories/{workspace}/{repo_slug}/commit/{commit}/pullrequests}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code commit} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPullRequest> listPullRequestsForCommit(
            final String workspace,
            final String repoSlug,
            final String commit,
            final BitbucketListPullRequestsForCommitFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, "commit");
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_PULL_REQUESTS_FOR_COMMIT,
                filter.toQueryParameters(),
                request,
                PAGINATED_PULL_REQUESTS_PAGE_MAX_50_SPEC,
                workspace,
                repoSlug,
                commit);
    }

    /**
     * List default reviewers ({@code GET /repositories/{workspace}/{repo_slug}/default-reviewers}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketAccount> listDefaultReviewers(final String workspace, final String repoSlug)
            throws IOException {
        return listDefaultReviewers(workspace, repoSlug, BitbucketPageRequest.byPage());
    }

    /**
     * List default reviewers ({@code GET /repositories/{workspace}/{repo_slug}/default-reviewers}).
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
    public BitbucketPage<BitbucketAccount> listDefaultReviewers(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_DEFAULT_REVIEWERS, Map.of(), request, PAGINATED_ACCOUNTS_PAGE_SPEC, workspace, repoSlug);
    }

    /**
     * Get default reviewer ({@code GET /repositories/{workspace}/{repo_slug}/default-reviewers/{target_username}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param targetUsername the target username
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code targetUsername} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketAccount> getDefaultReviewer(
            final String workspace, final String repoSlug, final String targetUsername) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(targetUsername, PARAM_TARGETUSERNAME);
        return caller.find(get(GET_DEFAULT_REVIEWER, workspace, repoSlug, targetUsername), BitbucketAccount.class);
    }

    /**
     * Add default reviewer ({@code PUT /repositories/{workspace}/{repo_slug}/default-reviewers/{target_username}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param targetUsername the target username
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code targetUsername} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketAccount addDefaultReviewer(
            final String workspace, final String repoSlug, final String targetUsername) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(targetUsername, PARAM_TARGETUSERNAME);
        return caller.fetch(put(GET_DEFAULT_REVIEWER, workspace, repoSlug, targetUsername), BitbucketAccount.class);
    }

    /**
     * Delete default reviewer ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/default-reviewers/{target_username}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param targetUsername the target username
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code targetUsername} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteDefaultReviewer(final String workspace, final String repoSlug, final String targetUsername)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(targetUsername, PARAM_TARGETUSERNAME);
        caller.send(delete(GET_DEFAULT_REVIEWER, workspace, repoSlug, targetUsername));
    }

    /**
     * List effective default reviewers ({@code GET /repositories/{workspace}/{repo_slug}/effective-default-reviewers}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketDefaultReviewerAndType> listEffectiveDefaultReviewers(
            final String workspace, final String repoSlug) throws IOException {
        return listEffectiveDefaultReviewers(workspace, repoSlug, BitbucketPageRequest.byPage());
    }

    /**
     * List effective default reviewers ({@code GET /repositories/{workspace}/{repo_slug}/effective-default-reviewers}).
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
    public BitbucketPage<BitbucketDefaultReviewerAndType> listEffectiveDefaultReviewers(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_EFFECTIVE_DEFAULT_REVIEWERS,
                Map.of(),
                request,
                PAGINATED_DEFAULT_REVIEWER_AND_TYPE_PAGE_SPEC,
                workspace,
                repoSlug);
    }

    /**
     * List repository pull requests ({@code GET /repositories/{workspace}/{repo_slug}/pullrequests}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPullRequest> listRepositoryPullRequests(final String workspace, final String repoSlug)
            throws IOException {
        return listRepositoryPullRequests(
                workspace, repoSlug, BitbucketListRepositoryPullRequestsFilter.empty(), BitbucketPageRequest.byPage());
    }

    /**
     * List repository pull requests ({@code GET /repositories/{workspace}/{repo_slug}/pullrequests}).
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
    public BitbucketPage<BitbucketPullRequest> listRepositoryPullRequests(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        return listRepositoryPullRequests(
                workspace, repoSlug, BitbucketListRepositoryPullRequestsFilter.empty(), request);
    }

    /**
     * List repository pull requests ({@code GET /repositories/{workspace}/{repo_slug}/pullrequests}).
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
    public BitbucketPage<BitbucketPullRequest> listRepositoryPullRequests(
            final String workspace, final String repoSlug, final BitbucketListRepositoryPullRequestsFilter filter)
            throws IOException {
        return listRepositoryPullRequests(workspace, repoSlug, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List repository pull requests ({@code GET /repositories/{workspace}/{repo_slug}/pullrequests}).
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
    public BitbucketPage<BitbucketPullRequest> listRepositoryPullRequests(
            final String workspace,
            final String repoSlug,
            final BitbucketListRepositoryPullRequestsFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return listValues(
                LIST_REPOSITORY_PULL_REQUESTS,
                filter.toQueryValues(),
                request,
                PAGINATED_PULL_REQUESTS_PAGE_MAX_50_SPEC,
                workspace,
                repoSlug);
    }

    /**
     * Create pull request ({@code POST /repositories/{workspace}/{repo_slug}/pullrequests}).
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
    public BitbucketPullRequest createPullRequest(
            final String workspace, final String repoSlug, final BitbucketCreatePullRequestPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_REPOSITORY_PULL_REQUESTS, workspace, repoSlug), payload),
                BitbucketPullRequest.class);
    }

    /**
     * Create pull request ({@code POST /repositories/{workspace}/{repo_slug}/pullrequests}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPullRequest createPullRequest(final String workspace, final String repoSlug) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.fetch(post(LIST_REPOSITORY_PULL_REQUESTS, workspace, repoSlug), BitbucketPullRequest.class);
    }

    /**
     * List repository pull request activity log ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/activity}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPullRequestActivity> listRepositoryPullRequestActivityLog(
            final String workspace, final String repoSlug) throws IOException {
        return listRepositoryPullRequestActivityLog(workspace, repoSlug, BitbucketPageRequest.byPage());
    }

    /**
     * List repository pull request activity log ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/activity}).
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
    public BitbucketPage<BitbucketPullRequestActivity> listRepositoryPullRequestActivityLog(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPOSITORY_PULL_REQUEST_ACTIVITY_LO,
                Map.of(),
                request,
                LIST_REPOSITORY_PULL_REQUEST_ACTIVITY_LOG_RESPONSE_PAGE_MAX_50_SPEC,
                workspace,
                repoSlug);
    }

    /**
     * Get pull request ({@code GET /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketPullRequest> getPullRequest(
            final String workspace, final String repoSlug, final long pullRequestId) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.find(get(GET_PULL_REQUEST, workspace, repoSlug, pullRequestId), BitbucketPullRequest.class);
    }

    /**
     * Update pull request ({@code PUT /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPullRequest updatePullRequest(
            final String workspace,
            final String repoSlug,
            final long pullRequestId,
            final BitbucketUpdatePullRequestPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_PULL_REQUEST, workspace, repoSlug, pullRequestId), payload),
                BitbucketPullRequest.class);
    }

    /**
     * Update pull request ({@code PUT /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPullRequest updatePullRequest(
            final String workspace, final String repoSlug, final long pullRequestId) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.fetch(put(GET_PULL_REQUEST, workspace, repoSlug, pullRequestId), BitbucketPullRequest.class);
    }

    /**
     * List activity log for pull request ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/activity}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPullRequestActivity> listActivityLogForPullRequest(
            final String workspace, final String repoSlug, final long pullRequestId) throws IOException {
        return listActivityLogForPullRequest(workspace, repoSlug, pullRequestId, BitbucketPageRequest.byPage());
    }

    /**
     * List activity log for pull request ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/activity}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPullRequestActivity> listActivityLogForPullRequest(
            final String workspace, final String repoSlug, final long pullRequestId, final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ACTIVITY_LOG_FOR_PULL_REQUEST,
                Map.of(),
                request,
                LIST_ACTIVITY_LOG_FOR_PULL_REQUEST_RESPONSE_PAGE_MAX_50_SPEC,
                workspace,
                repoSlug,
                pullRequestId);
    }

    /**
     * Approve pull request ({@code POST /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/approve}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketParticipant approvePullRequest(
            final String workspace, final String repoSlug, final long pullRequestId) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.fetch(post(APPROVE_PULL_REQUEST, workspace, repoSlug, pullRequestId), BitbucketParticipant.class);
    }

    /**
     * Unapprove pull request ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/approve}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void unapprovePullRequest(final String workspace, final String repoSlug, final long pullRequestId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        caller.send(delete(APPROVE_PULL_REQUEST, workspace, repoSlug, pullRequestId));
    }

    /**
     * List pull request comments ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/comments}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPullRequestComment> listPullRequestComments(
            final String workspace, final String repoSlug, final long pullRequestId) throws IOException {
        return listPullRequestComments(
                workspace,
                repoSlug,
                pullRequestId,
                BitbucketListPullRequestCommentsFilter.empty(),
                BitbucketPageRequest.byPage());
    }

    /**
     * List pull request comments ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/comments}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPullRequestComment> listPullRequestComments(
            final String workspace, final String repoSlug, final long pullRequestId, final BitbucketPageRequest request)
            throws IOException {
        return listPullRequestComments(
                workspace, repoSlug, pullRequestId, BitbucketListPullRequestCommentsFilter.empty(), request);
    }

    /**
     * List pull request comments ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/comments}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPullRequestComment> listPullRequestComments(
            final String workspace,
            final String repoSlug,
            final long pullRequestId,
            final BitbucketListPullRequestCommentsFilter filter)
            throws IOException {
        return listPullRequestComments(workspace, repoSlug, pullRequestId, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List pull request comments ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/comments}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPullRequestComment> listPullRequestComments(
            final String workspace,
            final String repoSlug,
            final long pullRequestId,
            final BitbucketListPullRequestCommentsFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_PULL_REQUEST_COMMENTS,
                filter.toQueryParameters(),
                request,
                PAGINATED_PULL_REQUEST_COMMENTS_PAGE_SPEC,
                workspace,
                repoSlug,
                pullRequestId);
    }

    /**
     * Create pull request comment ({@code POST
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/comments}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPullRequestComment createPullRequestComment(
            final String workspace,
            final String repoSlug,
            final long pullRequestId,
            final BitbucketCreatePullRequestCommentPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_PULL_REQUEST_COMMENTS, workspace, repoSlug, pullRequestId), payload),
                BitbucketPullRequestComment.class);
    }

    /**
     * Get pull request comment ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/comments/{comment_id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param commentId the comment id
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketPullRequestComment> getPullRequestComment(
            final String workspace, final String repoSlug, final long pullRequestId, final long commentId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.find(
                get(GET_PULL_REQUEST_COMMENT, workspace, repoSlug, pullRequestId, commentId),
                BitbucketPullRequestComment.class);
    }

    /**
     * Update pull request comment ({@code PUT
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/comments/{comment_id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param commentId the comment id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPullRequestComment updatePullRequestComment(
            final String workspace,
            final String repoSlug,
            final long pullRequestId,
            final long commentId,
            final BitbucketUpdatePullRequestCommentPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_PULL_REQUEST_COMMENT, workspace, repoSlug, pullRequestId, commentId), payload),
                BitbucketPullRequestComment.class);
    }

    /**
     * Delete pull request comment ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/comments/{comment_id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param commentId the comment id
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deletePullRequestComment(
            final String workspace, final String repoSlug, final long pullRequestId, final long commentId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        caller.send(delete(GET_PULL_REQUEST_COMMENT, workspace, repoSlug, pullRequestId, commentId));
    }

    /**
     * Resolve comment thread ({@code POST
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/comments/{comment_id}/resolve}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param commentId the comment id
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketCommentResolution resolveCommentThread(
            final String workspace, final String repoSlug, final long pullRequestId, final long commentId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.fetch(
                post(RESOLVE_COMMENT_THREAD, workspace, repoSlug, pullRequestId, commentId),
                BitbucketCommentResolution.class);
    }

    /**
     * Reopen comment thread ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/comments/{comment_id}/resolve}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param commentId the comment id
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void reopenCommentThread(
            final String workspace, final String repoSlug, final long pullRequestId, final long commentId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        caller.send(delete(RESOLVE_COMMENT_THREAD, workspace, repoSlug, pullRequestId, commentId));
    }

    /**
     * List commits on pull request ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/commits}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketCommit> listCommitsOnPullRequest(
            final String workspace, final String repoSlug, final long pullRequestId) throws IOException {
        return listCommitsOnPullRequest(workspace, repoSlug, pullRequestId, BitbucketPageRequest.byPage());
    }

    /**
     * List commits on pull request ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/commits}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketCommit> listCommitsOnPullRequest(
            final String workspace, final String repoSlug, final long pullRequestId, final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_COMMITS_ON_PULL_REQUEST,
                Map.of(),
                request,
                PAGINATED_CHANGESET_PAGE_SPEC,
                workspace,
                repoSlug,
                pullRequestId);
    }

    /**
     * Get file conflicts for pull request ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/conflicts}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @return the location Bitbucket redirects to
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public URI getFileConflictsForPullRequest(final String workspace, final String repoSlug, final long pullRequestId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.location(get(GET_FILE_CONFLICTS_FOR_PULL_REQUEST, workspace, repoSlug, pullRequestId));
    }

    /**
     * Get file conflicts for pull request ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/conflicts}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public long getFileConflictsForPullRequest(
            final String workspace, final String repoSlug, final long pullRequestId, final OutputStream out)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(out, PARAM_OUT);
        return caller.download(
                get(GET_FILE_CONFLICTS_FOR_PULL_REQUEST, workspace, repoSlug, pullRequestId)
                        .withHeader(PARAM_ACCEPT, ACCEPT_ANY),
                out);
    }

    /**
     * Get file conflicts for pull request ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/conflicts}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Path getFileConflictsForPullRequest(
            final String workspace, final String repoSlug, final long pullRequestId, final Path target)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(target, PARAM_TARGET);
        return caller.download(
                get(GET_FILE_CONFLICTS_FOR_PULL_REQUEST, workspace, repoSlug, pullRequestId)
                        .withHeader(PARAM_ACCEPT, ACCEPT_ANY),
                target);
    }

    /**
     * Decline pull request ({@code POST /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/decline}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPullRequest declinePullRequest(
            final String workspace, final String repoSlug, final long pullRequestId) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.fetch(post(DECLINE_PULL_REQUEST, workspace, repoSlug, pullRequestId), BitbucketPullRequest.class);
    }

    /**
     * Get pull request diff ({@code GET /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/diff}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @return the location Bitbucket redirects to
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public URI getPullRequestDiff(final String workspace, final String repoSlug, final long pullRequestId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.location(get(GET_PULL_REQUEST_DIFF, workspace, repoSlug, pullRequestId));
    }

    /**
     * Get pull request diff ({@code GET /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/diff}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public long getPullRequestDiff(
            final String workspace, final String repoSlug, final long pullRequestId, final OutputStream out)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(out, PARAM_OUT);
        return caller.download(
                get(GET_PULL_REQUEST_DIFF, workspace, repoSlug, pullRequestId).withHeader(PARAM_ACCEPT, ACCEPT_ANY),
                out);
    }

    /**
     * Get pull request diff ({@code GET /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/diff}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Path getPullRequestDiff(
            final String workspace, final String repoSlug, final long pullRequestId, final Path target)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(target, PARAM_TARGET);
        return caller.download(
                get(GET_PULL_REQUEST_DIFF, workspace, repoSlug, pullRequestId).withHeader(PARAM_ACCEPT, ACCEPT_ANY),
                target);
    }

    /**
     * Get diff stat for pull request ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/diffstat}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @return the location Bitbucket redirects to
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public URI getDiffStatForPullRequest(final String workspace, final String repoSlug, final long pullRequestId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.location(get(GET_DIFF_STAT_FOR_PULL_REQUEST, workspace, repoSlug, pullRequestId));
    }

    /**
     * Get diff stat for pull request ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/diffstat}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public long getDiffStatForPullRequest(
            final String workspace, final String repoSlug, final long pullRequestId, final OutputStream out)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(out, PARAM_OUT);
        return caller.download(
                get(GET_DIFF_STAT_FOR_PULL_REQUEST, workspace, repoSlug, pullRequestId)
                        .withHeader(PARAM_ACCEPT, ACCEPT_ANY),
                out);
    }

    /**
     * Get diff stat for pull request ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/diffstat}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Path getDiffStatForPullRequest(
            final String workspace, final String repoSlug, final long pullRequestId, final Path target)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(target, PARAM_TARGET);
        return caller.download(
                get(GET_DIFF_STAT_FOR_PULL_REQUEST, workspace, repoSlug, pullRequestId)
                        .withHeader(PARAM_ACCEPT, ACCEPT_ANY),
                target);
    }

    /**
     * Merge pull request ({@code POST /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/merge}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param payload the request body
     * @return the resource, or empty when Bitbucket answers with no body
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketPullRequest> mergePullRequest(
            final String workspace,
            final String repoSlug,
            final long pullRequestId,
            final BitbucketMergePullRequestPayload payload)
            throws IOException {
        return mergePullRequest(workspace, repoSlug, pullRequestId, payload, BitbucketMergePullRequestFilter.empty());
    }

    /**
     * Merge pull request ({@code POST /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/merge}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param payload the request body
     * @param filter the optional query parameters
     * @return the resource, or empty when Bitbucket answers with no body
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code payload} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketPullRequest> mergePullRequest(
            final String workspace,
            final String repoSlug,
            final long pullRequestId,
            final BitbucketMergePullRequestPayload payload,
            final BitbucketMergePullRequestFilter filter)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetchOptional(
                caller.json(
                        post(MERGE_PULL_REQUEST, workspace, repoSlug, pullRequestId)
                                .withQuery(filter.toQueryParameters()),
                        payload),
                BitbucketPullRequest.class);
    }

    /**
     * Merge pull request ({@code POST /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/merge}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @return the resource, or empty when Bitbucket answers with no body
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketPullRequest> mergePullRequest(
            final String workspace, final String repoSlug, final long pullRequestId) throws IOException {
        return mergePullRequest(workspace, repoSlug, pullRequestId, BitbucketMergePullRequestFilter.empty());
    }

    /**
     * Merge pull request ({@code POST /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/merge}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param filter the optional query parameters
     * @return the resource, or empty when Bitbucket answers with no body
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketPullRequest> mergePullRequest(
            final String workspace,
            final String repoSlug,
            final long pullRequestId,
            final BitbucketMergePullRequestFilter filter)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetchOptional(
                post(MERGE_PULL_REQUEST, workspace, repoSlug, pullRequestId).withQuery(filter.toQueryParameters()),
                BitbucketPullRequest.class);
    }

    /**
     * Get merge task status for pull request ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/merge/task-status/{task_id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param taskId the task id
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code taskId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketGetMergeTaskStatusForPullRequestResponse> getMergeTaskStatusForPullRequest(
            final String workspace, final String repoSlug, final long pullRequestId, final String taskId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(taskId, "taskId");
        return caller.find(
                get(GET_MERGE_TASK_STATUS_FOR_PULL_REQUEST, workspace, repoSlug, pullRequestId, taskId),
                BitbucketGetMergeTaskStatusForPullRequestResponse.class);
    }

    /**
     * List pull request mergeability checks ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/mergeability/checks}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketPullRequestMergeabilityChecks> listPullRequestMergeabilityChecks(
            final String workspace, final String repoSlug, final long pullRequestId) throws IOException {
        return listPullRequestMergeabilityChecks(
                workspace, repoSlug, pullRequestId, BitbucketListPullRequestMergeabilityChecksFilter.empty());
    }

    /**
     * List pull request mergeability checks ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/mergeability/checks}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param filter the optional query parameters
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketPullRequestMergeabilityChecks> listPullRequestMergeabilityChecks(
            final String workspace,
            final String repoSlug,
            final long pullRequestId,
            final BitbucketListPullRequestMergeabilityChecksFilter filter)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(filter, PARAM_FILTER);
        return caller.find(
                get(LIST_PULL_REQUEST_MERGEABILITY_CHECKS, workspace, repoSlug, pullRequestId)
                        .withQuery(filter.toQueryParameters()),
                BitbucketPullRequestMergeabilityChecks.class);
    }

    /**
     * Get patch for pull request ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/patch}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @return the location Bitbucket redirects to
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public URI getPatchForPullRequest(final String workspace, final String repoSlug, final long pullRequestId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.location(get(GET_PATCH_FOR_PULL_REQUEST, workspace, repoSlug, pullRequestId));
    }

    /**
     * Get patch for pull request ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/patch}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public long getPatchForPullRequest(
            final String workspace, final String repoSlug, final long pullRequestId, final OutputStream out)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(out, PARAM_OUT);
        return caller.download(
                get(GET_PATCH_FOR_PULL_REQUEST, workspace, repoSlug, pullRequestId)
                        .withHeader(PARAM_ACCEPT, ACCEPT_ANY),
                out);
    }

    /**
     * Get patch for pull request ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/patch}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Path getPatchForPullRequest(
            final String workspace, final String repoSlug, final long pullRequestId, final Path target)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(target, PARAM_TARGET);
        return caller.download(
                get(GET_PATCH_FOR_PULL_REQUEST, workspace, repoSlug, pullRequestId)
                        .withHeader(PARAM_ACCEPT, ACCEPT_ANY),
                target);
    }

    /**
     * Create pull request change request ({@code POST
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/request-changes}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketParticipant createPullRequestChangeRequest(
            final String workspace, final String repoSlug, final long pullRequestId) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.fetch(
                post(CREATE_PULL_REQUEST_CHANGE_REQUEST, workspace, repoSlug, pullRequestId),
                BitbucketParticipant.class);
    }

    /**
     * Delete pull request change request ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/request-changes}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deletePullRequestChangeRequest(final String workspace, final String repoSlug, final long pullRequestId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        caller.send(delete(CREATE_PULL_REQUEST_CHANGE_REQUEST, workspace, repoSlug, pullRequestId));
    }

    /**
     * List commit statuses for pull request ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/statuses}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketCommitStatus> listCommitStatusesForPullRequest(
            final String workspace, final String repoSlug, final long pullRequestId) throws IOException {
        return listCommitStatusesForPullRequest(
                workspace,
                repoSlug,
                pullRequestId,
                BitbucketListCommitStatusesForPullRequestFilter.empty(),
                BitbucketPageRequest.byPage());
    }

    /**
     * List commit statuses for pull request ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/statuses}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketCommitStatus> listCommitStatusesForPullRequest(
            final String workspace, final String repoSlug, final long pullRequestId, final BitbucketPageRequest request)
            throws IOException {
        return listCommitStatusesForPullRequest(
                workspace, repoSlug, pullRequestId, BitbucketListCommitStatusesForPullRequestFilter.empty(), request);
    }

    /**
     * List commit statuses for pull request ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/statuses}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketCommitStatus> listCommitStatusesForPullRequest(
            final String workspace,
            final String repoSlug,
            final long pullRequestId,
            final BitbucketListCommitStatusesForPullRequestFilter filter)
            throws IOException {
        return listCommitStatusesForPullRequest(
                workspace, repoSlug, pullRequestId, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List commit statuses for pull request ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/statuses}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketCommitStatus> listCommitStatusesForPullRequest(
            final String workspace,
            final String repoSlug,
            final long pullRequestId,
            final BitbucketListCommitStatusesForPullRequestFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_COMMIT_STATUSES_FOR_PULL_REQUEST,
                filter.toQueryParameters(),
                request,
                PAGINATED_COMMIT_STATUSES_PAGE_SPEC,
                workspace,
                repoSlug,
                pullRequestId);
    }

    /**
     * List pull request tasks ({@code GET /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/tasks}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPullRequestCommentTask> listPullRequestTasks(
            final String workspace, final String repoSlug, final long pullRequestId) throws IOException {
        return listPullRequestTasks(
                workspace,
                repoSlug,
                pullRequestId,
                BitbucketListPullRequestTasksFilter.empty(),
                BitbucketPageRequest.byPage());
    }

    /**
     * List pull request tasks ({@code GET /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/tasks}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPullRequestCommentTask> listPullRequestTasks(
            final String workspace, final String repoSlug, final long pullRequestId, final BitbucketPageRequest request)
            throws IOException {
        return listPullRequestTasks(
                workspace, repoSlug, pullRequestId, BitbucketListPullRequestTasksFilter.empty(), request);
    }

    /**
     * List pull request tasks ({@code GET /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/tasks}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPullRequestCommentTask> listPullRequestTasks(
            final String workspace,
            final String repoSlug,
            final long pullRequestId,
            final BitbucketListPullRequestTasksFilter filter)
            throws IOException {
        return listPullRequestTasks(workspace, repoSlug, pullRequestId, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List pull request tasks ({@code GET /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/tasks}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketPullRequestCommentTask> listPullRequestTasks(
            final String workspace,
            final String repoSlug,
            final long pullRequestId,
            final BitbucketListPullRequestTasksFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_PULL_REQUEST_TASKS,
                filter.toQueryParameters(),
                request,
                PAGINATED_TASKS_PAGE_SPEC,
                workspace,
                repoSlug,
                pullRequestId);
    }

    /**
     * Create pull request task ({@code POST
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/tasks}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPullRequestCommentTask createPullRequestTask(
            final String workspace,
            final String repoSlug,
            final long pullRequestId,
            final BitbucketCreatePullRequestTaskPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_PULL_REQUEST_TASKS, workspace, repoSlug, pullRequestId), payload),
                BitbucketPullRequestCommentTask.class);
    }

    /**
     * Get pull request task ({@code GET
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/tasks/{task_id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param taskId the task id
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketPullRequestCommentTask> getPullRequestTask(
            final String workspace, final String repoSlug, final long pullRequestId, final long taskId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.find(
                get(GET_PULL_REQUEST_TASK, workspace, repoSlug, pullRequestId, taskId),
                BitbucketPullRequestCommentTask.class);
    }

    /**
     * Update pull request task ({@code PUT
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/tasks/{task_id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param taskId the task id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPullRequestCommentTask updatePullRequestTask(
            final String workspace,
            final String repoSlug,
            final long pullRequestId,
            final long taskId,
            final BitbucketUpdatePullRequestTaskPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_PULL_REQUEST_TASK, workspace, repoSlug, pullRequestId, taskId), payload),
                BitbucketPullRequestCommentTask.class);
    }

    /**
     * Delete pull request task ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/pullrequests/{pull_request_id}/tasks/{task_id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param pullRequestId the pull request id
     * @param taskId the task id
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deletePullRequestTask(
            final String workspace, final String repoSlug, final long pullRequestId, final long taskId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        caller.send(delete(GET_PULL_REQUEST_TASK, workspace, repoSlug, pullRequestId, taskId));
    }
}
