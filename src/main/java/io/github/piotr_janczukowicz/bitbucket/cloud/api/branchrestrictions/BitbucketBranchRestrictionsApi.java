package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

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
import java.util.Optional;

public final class BitbucketBranchRestrictionsApi extends BitbucketResourceApi {
    private static final String PARAM_ID = "id";
    private static final String PARAM_REPOSLUG = "repoSlug";
    private static final String PARAM_WORKSPACE = "workspace";
    private static final PathTemplate LIST_BRANCH_RESTRICTIONS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/branch-restrictions");
    private static final PathTemplate GET_BRANCH_RESTRICTION_RULE =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/branch-restrictions/{id}");
    private static final BitbucketListSpec<BitbucketBranchRestriction> PAGINATED_BRANCH_RESTRICTIONS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedBranchRestrictions.class),
                    BitbucketPaginatedBranchRestrictions::values,
                    BitbucketPaginatedBranchRestrictions::next,
                    BitbucketPaginatedBranchRestrictions::size);

    public BitbucketBranchRestrictionsApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * List branch restrictions ({@code GET /repositories/{workspace}/{repo_slug}/branch-restrictions}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketBranchRestriction> listBranchRestrictions(
            final String workspace, final String repoSlug) throws IOException {
        return listBranchRestrictions(
                workspace, repoSlug, BitbucketListBranchRestrictionsFilter.empty(), BitbucketPageRequest.byPage());
    }

    /**
     * List branch restrictions ({@code GET /repositories/{workspace}/{repo_slug}/branch-restrictions}).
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
    public BitbucketPage<BitbucketBranchRestriction> listBranchRestrictions(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        return listBranchRestrictions(workspace, repoSlug, BitbucketListBranchRestrictionsFilter.empty(), request);
    }

    /**
     * List branch restrictions ({@code GET /repositories/{workspace}/{repo_slug}/branch-restrictions}).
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
    public BitbucketPage<BitbucketBranchRestriction> listBranchRestrictions(
            final String workspace, final String repoSlug, final BitbucketListBranchRestrictionsFilter filter)
            throws IOException {
        return listBranchRestrictions(workspace, repoSlug, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List branch restrictions ({@code GET /repositories/{workspace}/{repo_slug}/branch-restrictions}).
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
    public BitbucketPage<BitbucketBranchRestriction> listBranchRestrictions(
            final String workspace,
            final String repoSlug,
            final BitbucketListBranchRestrictionsFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(
                LIST_BRANCH_RESTRICTIONS,
                filter.toQueryParameters(),
                request,
                PAGINATED_BRANCH_RESTRICTIONS_PAGE_SPEC,
                workspace,
                repoSlug);
    }

    /**
     * Create branch restriction rule ({@code POST /repositories/{workspace}/{repo_slug}/branch-restrictions}).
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
    public BitbucketBranchRestriction createBranchRestrictionRule(
            final String workspace, final String repoSlug, final BitbucketCreateBranchRestrictionRulePayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(LIST_BRANCH_RESTRICTIONS, workspace, repoSlug), payload),
                BitbucketBranchRestriction.class);
    }

    /**
     * Get branch restriction rule ({@code GET /repositories/{workspace}/{repo_slug}/branch-restrictions/{id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param id the id
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code id} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketBranchRestriction> getBranchRestrictionRule(
            final String workspace, final String repoSlug, final String id) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(id, PARAM_ID);
        return caller.find(get(GET_BRANCH_RESTRICTION_RULE, workspace, repoSlug, id), BitbucketBranchRestriction.class);
    }

    /**
     * Update branch restriction rule ({@code PUT /repositories/{workspace}/{repo_slug}/branch-restrictions/{id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketBranchRestriction updateBranchRestrictionRule(
            final String workspace,
            final String repoSlug,
            final String id,
            final BitbucketUpdateBranchRestrictionRulePayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_BRANCH_RESTRICTION_RULE, workspace, repoSlug, id), payload),
                BitbucketBranchRestriction.class);
    }

    /**
     * Delete branch restriction rule ({@code DELETE /repositories/{workspace}/{repo_slug}/branch-restrictions/{id}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param id the id
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code id} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteBranchRestrictionRule(final String workspace, final String repoSlug, final String id)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(id, PARAM_ID);
        caller.send(delete(GET_BRANCH_RESTRICTION_RULE, workspace, repoSlug, id));
    }
}
