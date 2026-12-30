package io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketListSpec;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketResourceApi;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketApiException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketBranch;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRef;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketTag;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class BitbucketRefsApi extends BitbucketResourceApi {
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_NAME = "name";
    private static final String PARAM_REPOSLUG = "repoSlug";
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_WORKSPACE = "workspace";
    private static final PathTemplate LIST_REFS = PathTemplate.of("/repositories/{workspace}/{repo_slug}/refs");
    private static final PathTemplate LIST_BRANCHES =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/refs/branches");
    private static final PathTemplate GET_BRANCH =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/refs/branches/{name}");
    private static final PathTemplate LIST_TAGS = PathTemplate.of("/repositories/{workspace}/{repo_slug}/refs/tags");
    private static final PathTemplate GET_TAG =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/refs/tags/{name}");
    private static final BitbucketListSpec<BitbucketRef> PAGINATED_REFS_PAGE_SPEC = BitbucketListSpec.cloud(
            JsonTypes.of(BitbucketPaginatedRefs.class),
            BitbucketPaginatedRefs::values,
            BitbucketPaginatedRefs::next,
            BitbucketPaginatedRefs::size);
    private static final BitbucketListSpec<BitbucketBranch> PAGINATED_BRANCHES_PAGE_SPEC = BitbucketListSpec.cloud(
            JsonTypes.of(BitbucketPaginatedBranches.class),
            BitbucketPaginatedBranches::values,
            BitbucketPaginatedBranches::next,
            BitbucketPaginatedBranches::size);
    private static final BitbucketListSpec<BitbucketTag> PAGINATED_TAGS_PAGE_SPEC = BitbucketListSpec.cloud(
            JsonTypes.of(BitbucketPaginatedTags.class),
            BitbucketPaginatedTags::values,
            BitbucketPaginatedTags::next,
            BitbucketPaginatedTags::size);

    public BitbucketRefsApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * List refs ({@code GET /repositories/{workspace}/{repo_slug}/refs}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketRef> listRefs(final String workspace, final String repoSlug) throws IOException {
        return listRefs(workspace, repoSlug, BitbucketListRefsFilter.empty(), BitbucketPageRequest.byPage());
    }

    /**
     * List refs ({@code GET /repositories/{workspace}/{repo_slug}/refs}).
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
    public BitbucketPage<BitbucketRef> listRefs(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        return listRefs(workspace, repoSlug, BitbucketListRefsFilter.empty(), request);
    }

    /**
     * List refs ({@code GET /repositories/{workspace}/{repo_slug}/refs}).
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
    public BitbucketPage<BitbucketRef> listRefs(
            final String workspace, final String repoSlug, final BitbucketListRefsFilter filter) throws IOException {
        return listRefs(workspace, repoSlug, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List refs ({@code GET /repositories/{workspace}/{repo_slug}/refs}).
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
    public BitbucketPage<BitbucketRef> listRefs(
            final String workspace,
            final String repoSlug,
            final BitbucketListRefsFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_REFS, filter.toQueryParameters(), request, PAGINATED_REFS_PAGE_SPEC, workspace, repoSlug);
    }

    /**
     * List branches ({@code GET /repositories/{workspace}/{repo_slug}/refs/branches}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketBranch> listBranches(final String workspace, final String repoSlug)
            throws IOException {
        return listBranches(workspace, repoSlug, BitbucketListBranchesFilter.empty(), BitbucketPageRequest.byPage());
    }

    /**
     * List branches ({@code GET /repositories/{workspace}/{repo_slug}/refs/branches}).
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
    public BitbucketPage<BitbucketBranch> listBranches(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        return listBranches(workspace, repoSlug, BitbucketListBranchesFilter.empty(), request);
    }

    /**
     * List branches ({@code GET /repositories/{workspace}/{repo_slug}/refs/branches}).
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
    public BitbucketPage<BitbucketBranch> listBranches(
            final String workspace, final String repoSlug, final BitbucketListBranchesFilter filter)
            throws IOException {
        return listBranches(workspace, repoSlug, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List branches ({@code GET /repositories/{workspace}/{repo_slug}/refs/branches}).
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
    public BitbucketPage<BitbucketBranch> listBranches(
            final String workspace,
            final String repoSlug,
            final BitbucketListBranchesFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_BRANCHES, filter.toQueryParameters(), request, PAGINATED_BRANCHES_PAGE_SPEC, workspace, repoSlug);
    }

    /**
     * Create branch ({@code POST /repositories/{workspace}/{repo_slug}/refs/branches}).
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
    public BitbucketBranch createBranch(
            final String workspace, final String repoSlug, final BitbucketCreateBranchPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_BRANCHES, workspace, repoSlug), payload), BitbucketBranch.class);
    }

    /**
     * Get branch ({@code GET /repositories/{workspace}/{repo_slug}/refs/branches/{name}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param name the name
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketBranch> getBranch(final String workspace, final String repoSlug, final String name)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(name, PARAM_NAME);
        return caller.find(get(GET_BRANCH, workspace, repoSlug, name), BitbucketBranch.class);
    }

    /**
     * Delete branch ({@code DELETE /repositories/{workspace}/{repo_slug}/refs/branches/{name}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param name the name
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteBranch(final String workspace, final String repoSlug, final String name) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(name, PARAM_NAME);
        caller.send(delete(GET_BRANCH, workspace, repoSlug, name));
    }

    /**
     * List tags ({@code GET /repositories/{workspace}/{repo_slug}/refs/tags}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketTag> listTags(final String workspace, final String repoSlug) throws IOException {
        return listTags(workspace, repoSlug, BitbucketListTagsFilter.empty(), BitbucketPageRequest.byPage());
    }

    /**
     * List tags ({@code GET /repositories/{workspace}/{repo_slug}/refs/tags}).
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
    public BitbucketPage<BitbucketTag> listTags(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        return listTags(workspace, repoSlug, BitbucketListTagsFilter.empty(), request);
    }

    /**
     * List tags ({@code GET /repositories/{workspace}/{repo_slug}/refs/tags}).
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
    public BitbucketPage<BitbucketTag> listTags(
            final String workspace, final String repoSlug, final BitbucketListTagsFilter filter) throws IOException {
        return listTags(workspace, repoSlug, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List tags ({@code GET /repositories/{workspace}/{repo_slug}/refs/tags}).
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
    public BitbucketPage<BitbucketTag> listTags(
            final String workspace,
            final String repoSlug,
            final BitbucketListTagsFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_TAGS, filter.toQueryParameters(), request, PAGINATED_TAGS_PAGE_SPEC, workspace, repoSlug);
    }

    /**
     * Create tag ({@code POST /repositories/{workspace}/{repo_slug}/refs/tags}).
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
    public BitbucketTag createTag(
            final String workspace, final String repoSlug, final BitbucketCreateTagPayload payload) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_TAGS, workspace, repoSlug), payload), BitbucketTag.class);
    }

    /**
     * Get tag ({@code GET /repositories/{workspace}/{repo_slug}/refs/tags/{name}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param name the name
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketTag> getTag(final String workspace, final String repoSlug, final String name)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(name, PARAM_NAME);
        return caller.find(get(GET_TAG, workspace, repoSlug, name), BitbucketTag.class);
    }

    /**
     * Delete tag ({@code DELETE /repositories/{workspace}/{repo_slug}/refs/tags/{name}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param name the name
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteTag(final String workspace, final String repoSlug, final String name) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(name, PARAM_NAME);
        caller.send(delete(GET_TAG, workspace, repoSlug, name));
    }
}
