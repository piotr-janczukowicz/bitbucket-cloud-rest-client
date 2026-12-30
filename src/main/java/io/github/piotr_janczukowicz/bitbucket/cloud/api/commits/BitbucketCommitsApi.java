package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketListSpec;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketResourceApi;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketApiException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommit;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitComment;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketDiffStat;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketFileConflict;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedChangeset;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedDiffStats;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedFileConflicts;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketParticipant;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.http.HttpBody;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;

public final class BitbucketCommitsApi extends BitbucketResourceApi {
    private static final String PARAM_COMMIT = "commit";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_REPOSLUG = "repoSlug";
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_REVISION = "revision";
    private static final String PARAM_SPEC = "spec";
    private static final String PARAM_WORKSPACE = "workspace";
    private static final PathTemplate GET_COMMIT =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/commit/{commit}");
    private static final PathTemplate APPROVE_COMMIT =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/commit/{commit}/approve");
    private static final PathTemplate LIST_COMMIT_COMMENTS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/commit/{commit}/comments");
    private static final PathTemplate GET_COMMIT_COMMENT =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/commit/{commit}/comments/{comment_id}");
    private static final PathTemplate LIST_COMMITS = PathTemplate.of("/repositories/{workspace}/{repo_slug}/commits");
    private static final PathTemplate LIST_COMMITS_FOR_REVISION =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/commits/{revision}");
    private static final PathTemplate GET_DIFF_BETWEEN_COMMITS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/diff/{spec}");
    private static final PathTemplate LIST_DIFF_STATS_BETWEEN_COMMITS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/diffstat/{spec}");
    private static final PathTemplate LIST_FILE_CONFLICTS_BETWEEN_COMMITS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/file-conflicts/{spec}");
    private static final PathTemplate GET_MERGE_BASE_OF_COMMITS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/merge-base/{revspec}");
    private static final PathTemplate GET_PATCH_BETWEEN_COMMITS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/patch/{spec}");
    private static final BitbucketListSpec<BitbucketCommitComment> PAGINATED_COMMIT_COMMENTS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedCommitComments.class),
                    BitbucketPaginatedCommitComments::values,
                    BitbucketPaginatedCommitComments::next,
                    BitbucketPaginatedCommitComments::size);
    private static final BitbucketListSpec<BitbucketCommit> PAGINATED_CHANGESET_PAGE_SPEC = BitbucketListSpec.cloud(
            JsonTypes.of(BitbucketPaginatedChangeset.class),
            BitbucketPaginatedChangeset::values,
            BitbucketPaginatedChangeset::next,
            BitbucketPaginatedChangeset::size);
    private static final BitbucketListSpec<BitbucketDiffStat> PAGINATED_DIFF_STATS_PAGE_SPEC = BitbucketListSpec.cloud(
            JsonTypes.of(BitbucketPaginatedDiffStats.class),
            BitbucketPaginatedDiffStats::values,
            BitbucketPaginatedDiffStats::next,
            BitbucketPaginatedDiffStats::size);
    private static final BitbucketListSpec<BitbucketFileConflict> PAGINATED_FILE_CONFLICTS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedFileConflicts.class),
                    BitbucketPaginatedFileConflicts::values,
                    BitbucketPaginatedFileConflicts::next,
                    BitbucketPaginatedFileConflicts::size);

    public BitbucketCommitsApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * Get commit ({@code GET /repositories/{workspace}/{repo_slug}/commit/{commit}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code commit} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketCommit> getCommit(final String workspace, final String repoSlug, final String commit)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        return caller.find(get(GET_COMMIT, workspace, repoSlug, commit), BitbucketCommit.class);
    }

    /**
     * Approve commit ({@code POST /repositories/{workspace}/{repo_slug}/commit/{commit}/approve}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code commit} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketParticipant approveCommit(final String workspace, final String repoSlug, final String commit)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        return caller.fetch(post(APPROVE_COMMIT, workspace, repoSlug, commit), BitbucketParticipant.class);
    }

    /**
     * Unapprove commit ({@code DELETE /repositories/{workspace}/{repo_slug}/commit/{commit}/approve}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code commit} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void unapproveCommit(final String workspace, final String repoSlug, final String commit) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        caller.send(delete(APPROVE_COMMIT, workspace, repoSlug, commit));
    }

    /**
     * List commit comments ({@code GET /repositories/{workspace}/{repo_slug}/commit/{commit}/comments}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code commit} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketCommitComment> listCommitComments(
            final String workspace, final String repoSlug, final String commit) throws IOException {
        return listCommitComments(
                workspace, repoSlug, commit, BitbucketListCommitCommentsFilter.empty(), BitbucketPageRequest.byPage());
    }

    /**
     * List commit comments ({@code GET /repositories/{workspace}/{repo_slug}/commit/{commit}/comments}).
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
    public BitbucketPage<BitbucketCommitComment> listCommitComments(
            final String workspace, final String repoSlug, final String commit, final BitbucketPageRequest request)
            throws IOException {
        return listCommitComments(workspace, repoSlug, commit, BitbucketListCommitCommentsFilter.empty(), request);
    }

    /**
     * List commit comments ({@code GET /repositories/{workspace}/{repo_slug}/commit/{commit}/comments}).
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
    public BitbucketPage<BitbucketCommitComment> listCommitComments(
            final String workspace,
            final String repoSlug,
            final String commit,
            final BitbucketListCommitCommentsFilter filter)
            throws IOException {
        return listCommitComments(workspace, repoSlug, commit, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List commit comments ({@code GET /repositories/{workspace}/{repo_slug}/commit/{commit}/comments}).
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
    public BitbucketPage<BitbucketCommitComment> listCommitComments(
            final String workspace,
            final String repoSlug,
            final String commit,
            final BitbucketListCommitCommentsFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_COMMIT_COMMENTS,
                filter.toQueryParameters(),
                request,
                PAGINATED_COMMIT_COMMENTS_PAGE_SPEC,
                workspace,
                repoSlug,
                commit);
    }

    /**
     * Create commit comment ({@code POST /repositories/{workspace}/{repo_slug}/commit/{commit}/comments}).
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
    public BitbucketCommitComment createCommitComment(
            final String workspace,
            final String repoSlug,
            final String commit,
            final BitbucketCreateCommitCommentPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(LIST_COMMIT_COMMENTS, workspace, repoSlug, commit), payload),
                BitbucketCommitComment.class);
    }

    /**
     * Get commit comment ({@code GET /repositories/{workspace}/{repo_slug}/commit/{commit}/comments/{comment_id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param commentId the comment id
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code commit} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketCommitComment> getCommitComment(
            final String workspace, final String repoSlug, final String commit, final long commentId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        return caller.find(
                get(GET_COMMIT_COMMENT, workspace, repoSlug, commit, commentId), BitbucketCommitComment.class);
    }

    /**
     * Update commit comment ({@code PUT /repositories/{workspace}/{repo_slug}/commit/{commit}/comments/{comment_id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param commentId the comment id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code commit} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketCommitComment updateCommitComment(
            final String workspace,
            final String repoSlug,
            final String commit,
            final long commentId,
            final BitbucketUpdateCommitCommentPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_COMMIT_COMMENT, workspace, repoSlug, commit, commentId), payload),
                BitbucketCommitComment.class);
    }

    /**
     * Delete commit comment ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/commit/{commit}/comments/{comment_id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param commentId the comment id
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code commit} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteCommitComment(
            final String workspace, final String repoSlug, final String commit, final long commentId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        caller.send(delete(GET_COMMIT_COMMENT, workspace, repoSlug, commit, commentId));
    }

    /**
     * List commits ({@code GET /repositories/{workspace}/{repo_slug}/commits}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketCommit> listCommits(final String workspace, final String repoSlug)
            throws IOException {
        return listCommits(workspace, repoSlug, BitbucketListCommitsFilter.empty(), BitbucketPageRequest.byPage());
    }

    /**
     * List commits ({@code GET /repositories/{workspace}/{repo_slug}/commits}).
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
    public BitbucketPage<BitbucketCommit> listCommits(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        return listCommits(workspace, repoSlug, BitbucketListCommitsFilter.empty(), request);
    }

    /**
     * List commits ({@code GET /repositories/{workspace}/{repo_slug}/commits}).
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
    public BitbucketPage<BitbucketCommit> listCommits(
            final String workspace, final String repoSlug, final BitbucketListCommitsFilter filter) throws IOException {
        return listCommits(workspace, repoSlug, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List commits ({@code GET /repositories/{workspace}/{repo_slug}/commits}).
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
    public BitbucketPage<BitbucketCommit> listCommits(
            final String workspace,
            final String repoSlug,
            final BitbucketListCommitsFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return listValues(
                LIST_COMMITS, filter.toQueryValues(), request, PAGINATED_CHANGESET_PAGE_SPEC, workspace, repoSlug);
    }

    /**
     * List commits with include and exclude ({@code POST /repositories/{workspace}/{repo_slug}/commits}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param body the content to send, from bytes, a file or a stream
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code body} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPaginatedChangeset listCommitsWithIncludeAndExclude(
            final String workspace, final String repoSlug, final HttpBody body) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(body, "body");
        return caller.fetch(
                caller.binary(post(LIST_COMMITS, workspace, repoSlug), body, "application/x-www-form-urlencoded"),
                BitbucketPaginatedChangeset.class);
    }

    /**
     * List commits with include and exclude ({@code POST /repositories/{workspace}/{repo_slug}/commits}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPaginatedChangeset listCommitsWithIncludeAndExclude(final String workspace, final String repoSlug)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return caller.fetch(post(LIST_COMMITS, workspace, repoSlug), BitbucketPaginatedChangeset.class);
    }

    /**
     * List commits for revision ({@code GET /repositories/{workspace}/{repo_slug}/commits/{revision}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param revision the revision
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code revision} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketCommit> listCommitsForRevision(
            final String workspace, final String repoSlug, final String revision) throws IOException {
        return listCommitsForRevision(
                workspace,
                repoSlug,
                revision,
                BitbucketListCommitsForRevisionFilter.empty(),
                BitbucketPageRequest.byPage());
    }

    /**
     * List commits for revision ({@code GET /repositories/{workspace}/{repo_slug}/commits/{revision}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param revision the revision
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code revision} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketCommit> listCommitsForRevision(
            final String workspace, final String repoSlug, final String revision, final BitbucketPageRequest request)
            throws IOException {
        return listCommitsForRevision(
                workspace, repoSlug, revision, BitbucketListCommitsForRevisionFilter.empty(), request);
    }

    /**
     * List commits for revision ({@code GET /repositories/{workspace}/{repo_slug}/commits/{revision}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param revision the revision
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code revision} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketCommit> listCommitsForRevision(
            final String workspace,
            final String repoSlug,
            final String revision,
            final BitbucketListCommitsForRevisionFilter filter)
            throws IOException {
        return listCommitsForRevision(workspace, repoSlug, revision, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List commits for revision ({@code GET /repositories/{workspace}/{repo_slug}/commits/{revision}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param revision the revision
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code revision} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketCommit> listCommitsForRevision(
            final String workspace,
            final String repoSlug,
            final String revision,
            final BitbucketListCommitsForRevisionFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(revision, PARAM_REVISION);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return listValues(
                LIST_COMMITS_FOR_REVISION,
                filter.toQueryValues(),
                request,
                PAGINATED_CHANGESET_PAGE_SPEC,
                workspace,
                repoSlug,
                revision);
    }

    /**
     * List commits for revision with include and exclude ({@code POST
     * /repositories/{workspace}/{repo_slug}/commits/{revision}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param revision the revision
     * @param body the content to send, from bytes, a file or a stream
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code revision} is blank
     * @throws NullPointerException if {@code body} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPaginatedChangeset listCommitsForRevisionWithIncludeAndExclude(
            final String workspace, final String repoSlug, final String revision, final HttpBody body)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(revision, PARAM_REVISION);
        requireNonNull(body, "body");
        return caller.fetch(
                caller.binary(
                        post(LIST_COMMITS_FOR_REVISION, workspace, repoSlug, revision),
                        body,
                        "application/x-www-form-urlencoded"),
                BitbucketPaginatedChangeset.class);
    }

    /**
     * List commits for revision with include and exclude ({@code POST
     * /repositories/{workspace}/{repo_slug}/commits/{revision}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param revision the revision
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code revision} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPaginatedChangeset listCommitsForRevisionWithIncludeAndExclude(
            final String workspace, final String repoSlug, final String revision) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(revision, PARAM_REVISION);
        return caller.fetch(
                post(LIST_COMMITS_FOR_REVISION, workspace, repoSlug, revision), BitbucketPaginatedChangeset.class);
    }

    /**
     * Get diff between commits ({@code GET /repositories/{workspace}/{repo_slug}/diff/{spec}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param spec the spec
     * @return the text of the body
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code spec} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public String getDiffBetweenCommits(final String workspace, final String repoSlug, final String spec)
            throws IOException {
        return getDiffBetweenCommits(workspace, repoSlug, spec, BitbucketGetDiffBetweenCommitsFilter.empty());
    }

    /**
     * Get diff between commits ({@code GET /repositories/{workspace}/{repo_slug}/diff/{spec}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param spec the spec
     * @param filter the optional query parameters
     * @return the text of the body
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code spec} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public String getDiffBetweenCommits(
            final String workspace,
            final String repoSlug,
            final String spec,
            final BitbucketGetDiffBetweenCommitsFilter filter)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(spec, PARAM_SPEC);
        requireNonNull(filter, PARAM_FILTER);
        return fetchText(get(GET_DIFF_BETWEEN_COMMITS, workspace, repoSlug, spec)
                .withQueryValues(filter.toQueryValues())
                .withHeader("Accept", "text/plain, */*;q=0.1"));
    }

    /**
     * List diff stats between commits ({@code GET /repositories/{workspace}/{repo_slug}/diffstat/{spec}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param spec the spec
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code spec} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketDiffStat> listDiffStatsBetweenCommits(
            final String workspace, final String repoSlug, final String spec) throws IOException {
        return listDiffStatsBetweenCommits(
                workspace,
                repoSlug,
                spec,
                BitbucketListDiffStatsBetweenCommitsFilter.empty(),
                BitbucketPageRequest.byPage());
    }

    /**
     * List diff stats between commits ({@code GET /repositories/{workspace}/{repo_slug}/diffstat/{spec}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param spec the spec
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code spec} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketDiffStat> listDiffStatsBetweenCommits(
            final String workspace, final String repoSlug, final String spec, final BitbucketPageRequest request)
            throws IOException {
        return listDiffStatsBetweenCommits(
                workspace, repoSlug, spec, BitbucketListDiffStatsBetweenCommitsFilter.empty(), request);
    }

    /**
     * List diff stats between commits ({@code GET /repositories/{workspace}/{repo_slug}/diffstat/{spec}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param spec the spec
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code spec} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketDiffStat> listDiffStatsBetweenCommits(
            final String workspace,
            final String repoSlug,
            final String spec,
            final BitbucketListDiffStatsBetweenCommitsFilter filter)
            throws IOException {
        return listDiffStatsBetweenCommits(workspace, repoSlug, spec, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List diff stats between commits ({@code GET /repositories/{workspace}/{repo_slug}/diffstat/{spec}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param spec the spec
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code spec} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketDiffStat> listDiffStatsBetweenCommits(
            final String workspace,
            final String repoSlug,
            final String spec,
            final BitbucketListDiffStatsBetweenCommitsFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(spec, PARAM_SPEC);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return listValues(
                LIST_DIFF_STATS_BETWEEN_COMMITS,
                filter.toQueryValues(),
                request,
                PAGINATED_DIFF_STATS_PAGE_SPEC,
                workspace,
                repoSlug,
                spec);
    }

    /**
     * List file conflicts between commits ({@code GET /repositories/{workspace}/{repo_slug}/file-conflicts/{spec}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param spec the spec
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code spec} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketFileConflict> listFileConflictsBetweenCommits(
            final String workspace, final String repoSlug, final String spec) throws IOException {
        return listFileConflictsBetweenCommits(workspace, repoSlug, spec, BitbucketPageRequest.byPage());
    }

    /**
     * List file conflicts between commits ({@code GET /repositories/{workspace}/{repo_slug}/file-conflicts/{spec}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param spec the spec
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code spec} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketFileConflict> listFileConflictsBetweenCommits(
            final String workspace, final String repoSlug, final String spec, final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(spec, PARAM_SPEC);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_FILE_CONFLICTS_BETWEEN_COMMITS,
                Map.of(),
                request,
                PAGINATED_FILE_CONFLICTS_PAGE_SPEC,
                workspace,
                repoSlug,
                spec);
    }

    /**
     * Get merge base of commits ({@code GET /repositories/{workspace}/{repo_slug}/merge-base/{revspec}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param revspec the revspec
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code revspec} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketCommit> getMergeBaseOfCommits(
            final String workspace, final String repoSlug, final String revspec) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(revspec, "revspec");
        return caller.find(get(GET_MERGE_BASE_OF_COMMITS, workspace, repoSlug, revspec), BitbucketCommit.class);
    }

    /**
     * Get patch between commits ({@code GET /repositories/{workspace}/{repo_slug}/patch/{spec}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param spec the spec
     * @return the text of the body
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code spec} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public String getPatchBetweenCommits(final String workspace, final String repoSlug, final String spec)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(spec, PARAM_SPEC);
        return fetchText(get(GET_PATCH_BETWEEN_COMMITS, workspace, repoSlug, spec)
                .withHeader("Accept", "text/plain, */*;q=0.1"));
    }
}
