package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketListSpec;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketResourceApi;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketApiException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedAccounts;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippet;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetComment;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetCommit;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.nio.file.Path;
import java.util.Map;
import java.util.Optional;

public final class BitbucketSnippetsApi extends BitbucketResourceApi {
    private static final String PARAM_ACCEPT = "Accept";
    private static final String PARAM_ENCODEDID = "encodedId";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_FORM = "form";
    private static final String PARAM_NODEID = "nodeId";
    private static final String PARAM_PATH = "path";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_REVISION = "revision";
    private static final String PARAM_WORKSPACE = "workspace";
    private static final PathTemplate CREATE_SNIPPET = PathTemplate.of("/snippets");
    private static final PathTemplate LIST_SNIPPETS_IN_WORKSPACE = PathTemplate.of("/snippets/{workspace}");
    private static final PathTemplate GET_SNIPPET = PathTemplate.of("/snippets/{workspace}/{encoded_id}");
    private static final PathTemplate LIST_SNIPPET_COMMENTS =
            PathTemplate.of("/snippets/{workspace}/{encoded_id}/comments");
    private static final PathTemplate GET_SNIPPET_COMMENT =
            PathTemplate.of("/snippets/{workspace}/{encoded_id}/comments/{comment_id}");
    private static final PathTemplate LIST_SNIPPET_CHANGES =
            PathTemplate.of("/snippets/{workspace}/{encoded_id}/commits");
    private static final PathTemplate GET_PREVIOUS_SNIPPET_CHANGE =
            PathTemplate.of("/snippets/{workspace}/{encoded_id}/commits/{revision}");
    private static final PathTemplate GET_SNIPPET_RAW_FILE_AT_HEAD =
            PathTemplate.of("/snippets/{workspace}/{encoded_id}/files/{+path}");
    private static final PathTemplate IS_WATCHING_SNIPPET = PathTemplate.of("/snippets/{workspace}/{encoded_id}/watch");
    private static final PathTemplate LIST_USERS_WATCHING_SNIPPET =
            PathTemplate.of("/snippets/{workspace}/{encoded_id}/watchers");
    private static final PathTemplate GET_PREVIOUS_REVISION_OF_SNIPPET =
            PathTemplate.of("/snippets/{workspace}/{encoded_id}/{node_id}");
    private static final PathTemplate GET_SNIPPET_RAW_FILE_AT_REVISION =
            PathTemplate.of("/snippets/{workspace}/{encoded_id}/{node_id}/files/{+path}");
    private static final PathTemplate GET_SNIPPET_CHANGES_BETWEEN_VERSIONS =
            PathTemplate.of("/snippets/{workspace}/{encoded_id}/{revision}/diff");
    private static final PathTemplate GET_SNIPPET_PATCH_BETWEEN_VERSIONS =
            PathTemplate.of("/snippets/{workspace}/{encoded_id}/{revision}/patch");
    private static final BitbucketListSpec<BitbucketSnippet> PAGINATED_SNIPPETS_PAGE_SPEC = BitbucketListSpec.cloud(
            JsonTypes.of(BitbucketPaginatedSnippets.class),
            BitbucketPaginatedSnippets::values,
            BitbucketPaginatedSnippets::next,
            BitbucketPaginatedSnippets::size);
    private static final BitbucketListSpec<BitbucketSnippetComment> PAGINATED_SNIPPET_COMMENTS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedSnippetComments.class),
                    BitbucketPaginatedSnippetComments::values,
                    BitbucketPaginatedSnippetComments::next,
                    BitbucketPaginatedSnippetComments::size);
    private static final BitbucketListSpec<BitbucketSnippetCommit> PAGINATED_SNIPPET_COMMITS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedSnippetCommits.class),
                    BitbucketPaginatedSnippetCommits::values,
                    BitbucketPaginatedSnippetCommits::next,
                    BitbucketPaginatedSnippetCommits::size);
    private static final BitbucketListSpec<BitbucketAccount> PAGINATED_ACCOUNTS_PAGE_SPEC = BitbucketListSpec.cloud(
            JsonTypes.of(BitbucketPaginatedAccounts.class),
            BitbucketPaginatedAccounts::values,
            BitbucketPaginatedAccounts::next,
            BitbucketPaginatedAccounts::size);

    public BitbucketSnippetsApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * Create snippet ({@code POST /snippets}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketSnippet createSnippet(final BitbucketCreateSnippetPayload payload) throws IOException {
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(CREATE_SNIPPET), payload), BitbucketSnippet.class);
    }

    /**
     * Create snippet ({@code POST /snippets}).
     *
     * @param form the form to send
     * @return the resource
     * @throws NullPointerException if {@code form} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketSnippet createSnippet(final MultipartFormData form) throws IOException {
        requireNonNull(form, PARAM_FORM);
        return caller.fetch(caller.multipart(post(CREATE_SNIPPET), form), BitbucketSnippet.class);
    }

    /**
     * List snippets in workspace ({@code GET /snippets/{workspace}}).
     *
     * @param workspace the workspace
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketSnippet> listSnippetsInWorkspace(final String workspace) throws IOException {
        return listSnippetsInWorkspace(
                workspace, BitbucketListSnippetsInWorkspaceFilter.empty(), BitbucketPageRequest.byPage());
    }

    /**
     * List snippets in workspace ({@code GET /snippets/{workspace}}).
     *
     * @param workspace the workspace
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketSnippet> listSnippetsInWorkspace(
            final String workspace, final BitbucketPageRequest request) throws IOException {
        return listSnippetsInWorkspace(workspace, BitbucketListSnippetsInWorkspaceFilter.empty(), request);
    }

    /**
     * List snippets in workspace ({@code GET /snippets/{workspace}}).
     *
     * @param workspace the workspace
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketSnippet> listSnippetsInWorkspace(
            final String workspace, final BitbucketListSnippetsInWorkspaceFilter filter) throws IOException {
        return listSnippetsInWorkspace(workspace, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List snippets in workspace ({@code GET /snippets/{workspace}}).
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
    public BitbucketPage<BitbucketSnippet> listSnippetsInWorkspace(
            final String workspace,
            final BitbucketListSnippetsInWorkspaceFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_SNIPPETS_IN_WORKSPACE,
                filter.toQueryParameters(),
                request,
                PAGINATED_SNIPPETS_PAGE_SPEC,
                workspace);
    }

    /**
     * Create snippet for workspace ({@code POST /snippets/{workspace}}).
     *
     * @param workspace the workspace
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketSnippet createSnippetForWorkspace(
            final String workspace, final BitbucketCreateSnippetForWorkspacePayload payload) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST_SNIPPETS_IN_WORKSPACE, workspace), payload), BitbucketSnippet.class);
    }

    /**
     * Create snippet for workspace ({@code POST /snippets/{workspace}}).
     *
     * @param workspace the workspace
     * @param form the form to send
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} is blank
     * @throws NullPointerException if {@code form} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketSnippet createSnippetForWorkspace(final String workspace, final MultipartFormData form)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNonNull(form, PARAM_FORM);
        return caller.fetch(
                caller.multipart(post(LIST_SNIPPETS_IN_WORKSPACE, workspace), form), BitbucketSnippet.class);
    }

    /**
     * Get snippet ({@code GET /snippets/{workspace}/{encoded_id}}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} or {@code encodedId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketSnippet> getSnippet(final String workspace, final String encodedId) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        return caller.find(get(GET_SNIPPET, workspace, encodedId), BitbucketSnippet.class);
    }

    /**
     * Update snippet ({@code PUT /snippets/{workspace}/{encoded_id}}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code encodedId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketSnippet updateSnippet(
            final String workspace, final String encodedId, final BitbucketUpdateSnippetPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(GET_SNIPPET, workspace, encodedId), payload), BitbucketSnippet.class);
    }

    /**
     * Update snippet ({@code PUT /snippets/{workspace}/{encoded_id}}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param form the form to send
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code encodedId} is blank
     * @throws NullPointerException if {@code form} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketSnippet updateSnippet(final String workspace, final String encodedId, final MultipartFormData form)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        requireNonNull(form, PARAM_FORM);
        return caller.fetch(caller.multipart(put(GET_SNIPPET, workspace, encodedId), form), BitbucketSnippet.class);
    }

    /**
     * Update snippet ({@code PUT /snippets/{workspace}/{encoded_id}}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code encodedId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketSnippet updateSnippet(final String workspace, final String encodedId) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        return caller.fetch(put(GET_SNIPPET, workspace, encodedId), BitbucketSnippet.class);
    }

    /**
     * Delete snippet ({@code DELETE /snippets/{workspace}/{encoded_id}}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @throws IllegalArgumentException if {@code workspace} or {@code encodedId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteSnippet(final String workspace, final String encodedId) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        caller.send(delete(GET_SNIPPET, workspace, encodedId));
    }

    /**
     * List snippet comments ({@code GET /snippets/{workspace}/{encoded_id}/comments}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code encodedId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketSnippetComment> listSnippetComments(final String workspace, final String encodedId)
            throws IOException {
        return listSnippetComments(
                workspace, encodedId, BitbucketListSnippetCommentsFilter.empty(), BitbucketPageRequest.byPage());
    }

    /**
     * List snippet comments ({@code GET /snippets/{workspace}/{encoded_id}/comments}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code encodedId} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketSnippetComment> listSnippetComments(
            final String workspace, final String encodedId, final BitbucketPageRequest request) throws IOException {
        return listSnippetComments(workspace, encodedId, BitbucketListSnippetCommentsFilter.empty(), request);
    }

    /**
     * List snippet comments ({@code GET /snippets/{workspace}/{encoded_id}/comments}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code encodedId} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketSnippetComment> listSnippetComments(
            final String workspace, final String encodedId, final BitbucketListSnippetCommentsFilter filter)
            throws IOException {
        return listSnippetComments(workspace, encodedId, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List snippet comments ({@code GET /snippets/{workspace}/{encoded_id}/comments}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code encodedId} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketSnippetComment> listSnippetComments(
            final String workspace,
            final String encodedId,
            final BitbucketListSnippetCommentsFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_SNIPPET_COMMENTS,
                filter.toQueryParameters(),
                request,
                PAGINATED_SNIPPET_COMMENTS_PAGE_SPEC,
                workspace,
                encodedId);
    }

    /**
     * Create snippet comment ({@code POST /snippets/{workspace}/{encoded_id}/comments}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code encodedId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketSnippetComment createSnippetComment(
            final String workspace, final String encodedId, final BitbucketCreateSnippetCommentPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_SNIPPET_COMMENTS, workspace, encodedId), payload), BitbucketSnippetComment.class);
    }

    /**
     * Get snippet comment ({@code GET /snippets/{workspace}/{encoded_id}/comments/{comment_id}}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param commentId the comment id
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace} or {@code encodedId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketSnippetComment> getSnippetComment(
            final String workspace, final String encodedId, final long commentId) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        return caller.find(get(GET_SNIPPET_COMMENT, workspace, encodedId, commentId), BitbucketSnippetComment.class);
    }

    /**
     * Update snippet comment ({@code PUT /snippets/{workspace}/{encoded_id}/comments/{comment_id}}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param commentId the comment id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace} or {@code encodedId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketSnippetComment updateSnippetComment(
            final String workspace,
            final String encodedId,
            final long commentId,
            final BitbucketUpdateSnippetCommentPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_SNIPPET_COMMENT, workspace, encodedId, commentId), payload),
                BitbucketSnippetComment.class);
    }

    /**
     * Delete snippet comment ({@code DELETE /snippets/{workspace}/{encoded_id}/comments/{comment_id}}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param commentId the comment id
     * @throws IllegalArgumentException if {@code workspace} or {@code encodedId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteSnippetComment(final String workspace, final String encodedId, final long commentId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        caller.send(delete(GET_SNIPPET_COMMENT, workspace, encodedId, commentId));
    }

    /**
     * List snippet changes ({@code GET /snippets/{workspace}/{encoded_id}/commits}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code encodedId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketSnippetCommit> listSnippetChanges(final String workspace, final String encodedId)
            throws IOException {
        return listSnippetChanges(workspace, encodedId, BitbucketPageRequest.byPage());
    }

    /**
     * List snippet changes ({@code GET /snippets/{workspace}/{encoded_id}/commits}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code encodedId} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketSnippetCommit> listSnippetChanges(
            final String workspace, final String encodedId, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_SNIPPET_CHANGES, Map.of(), request, PAGINATED_SNIPPET_COMMITS_PAGE_SPEC, workspace, encodedId);
    }

    /**
     * Get previous snippet change ({@code GET /snippets/{workspace}/{encoded_id}/commits/{revision}}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param revision the revision
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code encodedId} or {@code revision} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketSnippetCommit> getPreviousSnippetChange(
            final String workspace, final String encodedId, final String revision) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        requireNotBlank(revision, PARAM_REVISION);
        return caller.find(
                get(GET_PREVIOUS_SNIPPET_CHANGE, workspace, encodedId, revision), BitbucketSnippetCommit.class);
    }

    /**
     * Get snippet raw file at head ({@code GET /snippets/{workspace}/{encoded_id}/files/{path}}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param path the path
     * @return the location Bitbucket redirects to
     * @throws IllegalArgumentException if {@code workspace}, {@code encodedId} or {@code path} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public URI getSnippetRawFileAtHead(final String workspace, final String encodedId, final String path)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        requireNotBlank(path, PARAM_PATH);
        return caller.location(get(GET_SNIPPET_RAW_FILE_AT_HEAD, workspace, encodedId, path));
    }

    /**
     * Get snippet raw file at head ({@code GET /snippets/{workspace}/{encoded_id}/files/{path}}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param path the path
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code workspace}, {@code encodedId} or {@code path} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public long getSnippetRawFileAtHead(
            final String workspace, final String encodedId, final String path, final OutputStream out)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        requireNotBlank(path, PARAM_PATH);
        requireNonNull(out, "out");
        return caller.download(
                get(GET_SNIPPET_RAW_FILE_AT_HEAD, workspace, encodedId, path).withHeader(PARAM_ACCEPT, "*/*"), out);
    }

    /**
     * Get snippet raw file at head ({@code GET /snippets/{workspace}/{encoded_id}/files/{path}}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param path the path
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code workspace}, {@code encodedId} or {@code path} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Path getSnippetRawFileAtHead(
            final String workspace, final String encodedId, final String path, final Path target) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        requireNotBlank(path, PARAM_PATH);
        requireNonNull(target, "target");
        return caller.download(
                get(GET_SNIPPET_RAW_FILE_AT_HEAD, workspace, encodedId, path).withHeader(PARAM_ACCEPT, "*/*"), target);
    }

    /**
     * Is watching snippet ({@code GET /snippets/{workspace}/{encoded_id}/watch}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @return whether the resource exists
     * @throws IllegalArgumentException if {@code workspace} or {@code encodedId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public boolean isWatchingSnippet(final String workspace, final String encodedId) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        return caller.exists(get(IS_WATCHING_SNIPPET, workspace, encodedId));
    }

    /**
     * Watch snippet ({@code PUT /snippets/{workspace}/{encoded_id}/watch}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @throws IllegalArgumentException if {@code workspace} or {@code encodedId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void watchSnippet(final String workspace, final String encodedId) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        caller.send(put(IS_WATCHING_SNIPPET, workspace, encodedId));
    }

    /**
     * Stop watching snippet ({@code DELETE /snippets/{workspace}/{encoded_id}/watch}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @throws IllegalArgumentException if {@code workspace} or {@code encodedId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void stopWatchingSnippet(final String workspace, final String encodedId) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        caller.send(delete(IS_WATCHING_SNIPPET, workspace, encodedId));
    }

    /**
     * List users watching snippet ({@code GET /snippets/{workspace}/{encoded_id}/watchers}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code encodedId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public BitbucketPage<BitbucketAccount> listUsersWatchingSnippet(final String workspace, final String encodedId)
            throws IOException {
        return listUsersWatchingSnippet(workspace, encodedId, BitbucketPageRequest.byPage());
    }

    /**
     * List users watching snippet ({@code GET /snippets/{workspace}/{encoded_id}/watchers}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code encodedId} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated
    public BitbucketPage<BitbucketAccount> listUsersWatchingSnippet(
            final String workspace, final String encodedId, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_USERS_WATCHING_SNIPPET, Map.of(), request, PAGINATED_ACCOUNTS_PAGE_SPEC, workspace, encodedId);
    }

    /**
     * Get previous revision of snippet ({@code GET /snippets/{workspace}/{encoded_id}/{node_id}}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param nodeId the node id
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code encodedId} or {@code nodeId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketSnippet> getPreviousRevisionOfSnippet(
            final String workspace, final String encodedId, final String nodeId) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        requireNotBlank(nodeId, PARAM_NODEID);
        return caller.find(get(GET_PREVIOUS_REVISION_OF_SNIPPET, workspace, encodedId, nodeId), BitbucketSnippet.class);
    }

    /**
     * Update previous revision of snippet ({@code PUT /snippets/{workspace}/{encoded_id}/{node_id}}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param nodeId the node id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code encodedId} or {@code nodeId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketSnippet updatePreviousRevisionOfSnippet(
            final String workspace,
            final String encodedId,
            final String nodeId,
            final BitbucketUpdatePreviousRevisionOfSnippetPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        requireNotBlank(nodeId, PARAM_NODEID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_PREVIOUS_REVISION_OF_SNIPPET, workspace, encodedId, nodeId), payload),
                BitbucketSnippet.class);
    }

    /**
     * Update previous revision of snippet ({@code PUT /snippets/{workspace}/{encoded_id}/{node_id}}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param nodeId the node id
     * @param form the form to send
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code encodedId} or {@code nodeId} is blank
     * @throws NullPointerException if {@code form} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketSnippet updatePreviousRevisionOfSnippet(
            final String workspace, final String encodedId, final String nodeId, final MultipartFormData form)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        requireNotBlank(nodeId, PARAM_NODEID);
        requireNonNull(form, PARAM_FORM);
        return caller.fetch(
                caller.multipart(put(GET_PREVIOUS_REVISION_OF_SNIPPET, workspace, encodedId, nodeId), form),
                BitbucketSnippet.class);
    }

    /**
     * Update previous revision of snippet ({@code PUT /snippets/{workspace}/{encoded_id}/{node_id}}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param nodeId the node id
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code encodedId} or {@code nodeId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketSnippet updatePreviousRevisionOfSnippet(
            final String workspace, final String encodedId, final String nodeId) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        requireNotBlank(nodeId, PARAM_NODEID);
        return caller.fetch(
                put(GET_PREVIOUS_REVISION_OF_SNIPPET, workspace, encodedId, nodeId), BitbucketSnippet.class);
    }

    /**
     * Delete previous revision of snippet ({@code DELETE /snippets/{workspace}/{encoded_id}/{node_id}}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param nodeId the node id
     * @throws IllegalArgumentException if {@code workspace}, {@code encodedId} or {@code nodeId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deletePreviousRevisionOfSnippet(final String workspace, final String encodedId, final String nodeId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        requireNotBlank(nodeId, PARAM_NODEID);
        caller.send(delete(GET_PREVIOUS_REVISION_OF_SNIPPET, workspace, encodedId, nodeId));
    }

    /**
     * Get snippet raw file at revision ({@code GET /snippets/{workspace}/{encoded_id}/{node_id}/files/{path}}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param nodeId the node id
     * @param path the path
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code workspace}, {@code encodedId}, {@code nodeId} or {@code path} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public long getSnippetRawFileAtRevision(
            final String workspace,
            final String encodedId,
            final String nodeId,
            final String path,
            final OutputStream out)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        requireNotBlank(nodeId, PARAM_NODEID);
        requireNotBlank(path, PARAM_PATH);
        requireNonNull(out, "out");
        return caller.download(
                get(GET_SNIPPET_RAW_FILE_AT_REVISION, workspace, encodedId, nodeId, path)
                        .withHeader(PARAM_ACCEPT, "application/octet-stream, */*;q=0.1"),
                out);
    }

    /**
     * Get snippet raw file at revision ({@code GET /snippets/{workspace}/{encoded_id}/{node_id}/files/{path}}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param nodeId the node id
     * @param path the path
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code workspace}, {@code encodedId}, {@code nodeId} or {@code path} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Path getSnippetRawFileAtRevision(
            final String workspace, final String encodedId, final String nodeId, final String path, final Path target)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        requireNotBlank(nodeId, PARAM_NODEID);
        requireNotBlank(path, PARAM_PATH);
        requireNonNull(target, "target");
        return caller.download(
                get(GET_SNIPPET_RAW_FILE_AT_REVISION, workspace, encodedId, nodeId, path)
                        .withHeader(PARAM_ACCEPT, "application/octet-stream, */*;q=0.1"),
                target);
    }

    /**
     * Get snippet changes between versions ({@code GET /snippets/{workspace}/{encoded_id}/{revision}/diff}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param revision the revision
     * @return the text of the body
     * @throws IllegalArgumentException if {@code workspace}, {@code encodedId} or {@code revision} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public String getSnippetChangesBetweenVersions(
            final String workspace, final String encodedId, final String revision) throws IOException {
        return getSnippetChangesBetweenVersions(
                workspace, encodedId, revision, BitbucketGetSnippetChangesBetweenVersionsFilter.empty());
    }

    /**
     * Get snippet changes between versions ({@code GET /snippets/{workspace}/{encoded_id}/{revision}/diff}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param revision the revision
     * @param filter the optional query parameters
     * @return the text of the body
     * @throws IllegalArgumentException if {@code workspace}, {@code encodedId} or {@code revision} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public String getSnippetChangesBetweenVersions(
            final String workspace,
            final String encodedId,
            final String revision,
            final BitbucketGetSnippetChangesBetweenVersionsFilter filter)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        requireNotBlank(revision, PARAM_REVISION);
        requireNonNull(filter, PARAM_FILTER);
        return fetchText(get(GET_SNIPPET_CHANGES_BETWEEN_VERSIONS, workspace, encodedId, revision)
                .withQuery(filter.toQueryParameters())
                .withHeader(PARAM_ACCEPT, "text/plain, */*;q=0.1"));
    }

    /**
     * Get snippet patch between versions ({@code GET /snippets/{workspace}/{encoded_id}/{revision}/patch}).
     *
     * @param workspace the workspace
     * @param encodedId the encoded id
     * @param revision the revision
     * @return the text of the body
     * @throws IllegalArgumentException if {@code workspace}, {@code encodedId} or {@code revision} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public String getSnippetPatchBetweenVersions(final String workspace, final String encodedId, final String revision)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(encodedId, PARAM_ENCODEDID);
        requireNotBlank(revision, PARAM_REVISION);
        return fetchText(get(GET_SNIPPET_PATCH_BETWEEN_VERSIONS, workspace, encodedId, revision)
                .withHeader(PARAM_ACCEPT, "text/plain, */*;q=0.1"));
    }
}
