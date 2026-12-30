package io.github.piotr_janczukowicz.bitbucket.cloud.api.commitstatuses;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketListSpec;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketResourceApi;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketApiException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitStatus;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedCommitStatuses;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class BitbucketCommitStatusesApi extends BitbucketResourceApi {
    private static final String PARAM_COMMIT = "commit";
    private static final String PARAM_KEY = "key";
    private static final String PARAM_REPOSLUG = "repoSlug";
    private static final String PARAM_WORKSPACE = "workspace";
    private static final PathTemplate LIST_COMMIT_STATUSES_FOR_COMMIT =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/commit/{commit}/statuses");
    private static final PathTemplate CREATE_BUILD_STATUS_FOR_COMMIT =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/commit/{commit}/statuses/build");
    private static final PathTemplate GET_BUILD_STATUS_FOR_COMMIT =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/commit/{commit}/statuses/build/{key}");
    private static final BitbucketListSpec<BitbucketCommitStatus> PAGINATED_COMMIT_STATUSES_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedCommitStatuses.class),
                    BitbucketPaginatedCommitStatuses::values,
                    BitbucketPaginatedCommitStatuses::next,
                    BitbucketPaginatedCommitStatuses::size);

    public BitbucketCommitStatusesApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * List commit statuses for commit ({@code GET /repositories/{workspace}/{repo_slug}/commit/{commit}/statuses}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code commit} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketCommitStatus> listCommitStatusesForCommit(
            final String workspace, final String repoSlug, final String commit) throws IOException {
        return listCommitStatusesForCommit(
                workspace,
                repoSlug,
                commit,
                BitbucketListCommitStatusesForCommitFilter.empty(),
                BitbucketPageRequest.byPage());
    }

    /**
     * List commit statuses for commit ({@code GET /repositories/{workspace}/{repo_slug}/commit/{commit}/statuses}).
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
    public BitbucketPage<BitbucketCommitStatus> listCommitStatusesForCommit(
            final String workspace, final String repoSlug, final String commit, final BitbucketPageRequest request)
            throws IOException {
        return listCommitStatusesForCommit(
                workspace, repoSlug, commit, BitbucketListCommitStatusesForCommitFilter.empty(), request);
    }

    /**
     * List commit statuses for commit ({@code GET /repositories/{workspace}/{repo_slug}/commit/{commit}/statuses}).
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
    public BitbucketPage<BitbucketCommitStatus> listCommitStatusesForCommit(
            final String workspace,
            final String repoSlug,
            final String commit,
            final BitbucketListCommitStatusesForCommitFilter filter)
            throws IOException {
        return listCommitStatusesForCommit(workspace, repoSlug, commit, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List commit statuses for commit ({@code GET /repositories/{workspace}/{repo_slug}/commit/{commit}/statuses}).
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
    public BitbucketPage<BitbucketCommitStatus> listCommitStatusesForCommit(
            final String workspace,
            final String repoSlug,
            final String commit,
            final BitbucketListCommitStatusesForCommitFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(
                LIST_COMMIT_STATUSES_FOR_COMMIT,
                filter.toQueryParameters(),
                request,
                PAGINATED_COMMIT_STATUSES_PAGE_SPEC,
                workspace,
                repoSlug,
                commit);
    }

    /**
     * Create build status for commit ({@code POST
     * /repositories/{workspace}/{repo_slug}/commit/{commit}/statuses/build}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code commit} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketCommitStatus createBuildStatusForCommit(
            final String workspace,
            final String repoSlug,
            final String commit,
            final BitbucketCreateBuildStatusForCommitPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(CREATE_BUILD_STATUS_FOR_COMMIT, workspace, repoSlug, commit), payload),
                BitbucketCommitStatus.class);
    }

    /**
     * Create build status for commit ({@code POST
     * /repositories/{workspace}/{repo_slug}/commit/{commit}/statuses/build}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code commit} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketCommitStatus createBuildStatusForCommit(
            final String workspace, final String repoSlug, final String commit) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        return caller.fetch(
                post(CREATE_BUILD_STATUS_FOR_COMMIT, workspace, repoSlug, commit), BitbucketCommitStatus.class);
    }

    /**
     * Get build status for commit ({@code GET
     * /repositories/{workspace}/{repo_slug}/commit/{commit}/statuses/build/{key}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param key the key
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit} or {@code key} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketCommitStatus> getBuildStatusForCommit(
            final String workspace, final String repoSlug, final String commit, final String key) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNotBlank(key, PARAM_KEY);
        return caller.find(
                get(GET_BUILD_STATUS_FOR_COMMIT, workspace, repoSlug, commit, key), BitbucketCommitStatus.class);
    }

    /**
     * Update build status for commit ({@code PUT
     * /repositories/{workspace}/{repo_slug}/commit/{commit}/statuses/build/{key}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param key the key
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit} or {@code key} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketCommitStatus updateBuildStatusForCommit(
            final String workspace,
            final String repoSlug,
            final String commit,
            final String key,
            final BitbucketUpdateBuildStatusForCommitPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNotBlank(key, PARAM_KEY);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_BUILD_STATUS_FOR_COMMIT, workspace, repoSlug, commit, key), payload),
                BitbucketCommitStatus.class);
    }

    /**
     * Update build status for commit ({@code PUT
     * /repositories/{workspace}/{repo_slug}/commit/{commit}/statuses/build/{key}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param key the key
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit} or {@code key} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketCommitStatus updateBuildStatusForCommit(
            final String workspace, final String repoSlug, final String commit, final String key) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNotBlank(key, PARAM_KEY);
        return caller.fetch(
                put(GET_BUILD_STATUS_FOR_COMMIT, workspace, repoSlug, commit, key), BitbucketCommitStatus.class);
    }
}
