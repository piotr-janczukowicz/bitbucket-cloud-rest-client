package io.github.piotr_janczukowicz.bitbucket.cloud.api.source;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketListSpec;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketResourceApi;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketApiException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitFile;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.http.HttpMethod;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.http.client.HttpCall;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.util.Map;

public final class BitbucketSourceApi extends BitbucketResourceApi {
    private static final String PARAM_COMMIT = "commit";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_REPOSLUG = "repoSlug";
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_WORKSPACE = "workspace";
    private static final PathTemplate LIST_FILE_HISTORY =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/filehistory/{commit}/{+path}");
    private static final PathTemplate LIST_ROOT_DIRECTORY_OF_MAIN_BRANCH =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/src");
    private static final PathTemplate LIST_DIRECTORY_CONTENTS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/src/{commit}/{+path}");
    private static final PathTemplate LIST_DIRECTORY_CONTENTS_2 =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/src/{commit}");
    private static final PathTemplate GET_RAW_CONTENT =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/src/{commit}/{+file_path}");
    private static final BitbucketListSpec<BitbucketCommitFile> PAGINATED_FILES_PAGE_SPEC = BitbucketListSpec.cloud(
            JsonTypes.of(BitbucketPaginatedFiles.class),
            BitbucketPaginatedFiles::values,
            BitbucketPaginatedFiles::next,
            BitbucketPaginatedFiles::size);
    private static final BitbucketListSpec<BitbucketTreeEntry> PAGINATED_TREE_ENTRIES_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedTreeEntries.class),
                    BitbucketPaginatedTreeEntries::values,
                    BitbucketPaginatedTreeEntries::next,
                    BitbucketPaginatedTreeEntries::size);

    public BitbucketSourceApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * List file history ({@code GET /repositories/{workspace}/{repo_slug}/filehistory/{commit}/{path}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param path the path
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit} or {@code path} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketCommitFile> listFileHistory(
            final String workspace, final String repoSlug, final String commit, final String path) throws IOException {
        return listFileHistory(
                workspace,
                repoSlug,
                commit,
                path,
                BitbucketListFileHistoryFilter.empty(),
                BitbucketPageRequest.byPage());
    }

    /**
     * List file history ({@code GET /repositories/{workspace}/{repo_slug}/filehistory/{commit}/{path}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param path the path
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit} or {@code path} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketCommitFile> listFileHistory(
            final String workspace,
            final String repoSlug,
            final String commit,
            final String path,
            final BitbucketPageRequest request)
            throws IOException {
        return listFileHistory(workspace, repoSlug, commit, path, BitbucketListFileHistoryFilter.empty(), request);
    }

    /**
     * List file history ({@code GET /repositories/{workspace}/{repo_slug}/filehistory/{commit}/{path}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param path the path
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit} or {@code path} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketCommitFile> listFileHistory(
            final String workspace,
            final String repoSlug,
            final String commit,
            final String path,
            final BitbucketListFileHistoryFilter filter)
            throws IOException {
        return listFileHistory(workspace, repoSlug, commit, path, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List file history ({@code GET /repositories/{workspace}/{repo_slug}/filehistory/{commit}/{path}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param path the path
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit} or {@code path} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketCommitFile> listFileHistory(
            final String workspace,
            final String repoSlug,
            final String commit,
            final String path,
            final BitbucketListFileHistoryFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNotBlank(path, "path");
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_FILE_HISTORY,
                filter.toQueryParameters(),
                request,
                PAGINATED_FILES_PAGE_SPEC,
                workspace,
                repoSlug,
                commit,
                path);
    }

    /**
     * List root directory of main branch ({@code GET /repositories/{workspace}/{repo_slug}/src}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketTreeEntry> listRootDirectoryOfMainBranch(
            final String workspace, final String repoSlug) throws IOException {
        return listRootDirectoryOfMainBranch(workspace, repoSlug, BitbucketPageRequest.byPage());
    }

    /**
     * List root directory of main branch ({@code GET /repositories/{workspace}/{repo_slug}/src}).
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
    public BitbucketPage<BitbucketTreeEntry> listRootDirectoryOfMainBranch(
            final String workspace, final String repoSlug, final BitbucketPageRequest request) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ROOT_DIRECTORY_OF_MAIN_BRANCH,
                Map.of(),
                request,
                PAGINATED_TREE_ENTRIES_PAGE_SPEC,
                workspace,
                repoSlug);
    }

    /**
     * Create commit by uploading file ({@code POST /repositories/{workspace}/{repo_slug}/src}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param form the form to send
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code form} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void createCommitByUploadingFile(final String workspace, final String repoSlug, final MultipartFormData form)
            throws IOException {
        createCommitByUploadingFile(workspace, repoSlug, form, BitbucketCreateCommitByUploadingFileFilter.empty());
    }

    /**
     * Create commit by uploading file ({@code POST /repositories/{workspace}/{repo_slug}/src}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param form the form to send
     * @param filter the optional query parameters
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code form} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void createCommitByUploadingFile(
            final String workspace,
            final String repoSlug,
            final MultipartFormData form,
            final BitbucketCreateCommitByUploadingFileFilter filter)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(form, "form");
        requireNonNull(filter, PARAM_FILTER);
        caller.send(caller.multipart(
                post(LIST_ROOT_DIRECTORY_OF_MAIN_BRANCH, workspace, repoSlug).withQuery(filter.toQueryParameters()),
                form));
    }

    /**
     * Create commit by uploading file ({@code POST /repositories/{workspace}/{repo_slug}/src}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void createCommitByUploadingFile(final String workspace, final String repoSlug) throws IOException {
        createCommitByUploadingFile(workspace, repoSlug, BitbucketCreateCommitByUploadingFileFilter.empty());
    }

    /**
     * Create commit by uploading file ({@code POST /repositories/{workspace}/{repo_slug}/src}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param filter the optional query parameters
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void createCommitByUploadingFile(
            final String workspace, final String repoSlug, final BitbucketCreateCommitByUploadingFileFilter filter)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(filter, PARAM_FILTER);
        caller.send(
                post(LIST_ROOT_DIRECTORY_OF_MAIN_BRANCH, workspace, repoSlug).withQuery(filter.toQueryParameters()));
    }

    /**
     * List directory contents ({@code GET /repositories/{workspace}/{repo_slug}/src/{commit}/{path}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param path the path
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit} or {@code path} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketTreeEntry> listDirectoryContents(
            final String workspace, final String repoSlug, final String commit, final String path) throws IOException {
        return listDirectoryContents(
                workspace,
                repoSlug,
                commit,
                path,
                BitbucketListDirectoryContentsFilter.empty(),
                BitbucketPageRequest.byPage());
    }

    /**
     * List directory contents ({@code GET /repositories/{workspace}/{repo_slug}/src/{commit}/{path}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param path the path
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit} or {@code path} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketTreeEntry> listDirectoryContents(
            final String workspace,
            final String repoSlug,
            final String commit,
            final String path,
            final BitbucketPageRequest request)
            throws IOException {
        return listDirectoryContents(
                workspace, repoSlug, commit, path, BitbucketListDirectoryContentsFilter.empty(), request);
    }

    /**
     * List directory contents ({@code GET /repositories/{workspace}/{repo_slug}/src/{commit}/{path}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param path the path
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit} or {@code path} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketTreeEntry> listDirectoryContents(
            final String workspace,
            final String repoSlug,
            final String commit,
            final String path,
            final BitbucketListDirectoryContentsFilter filter)
            throws IOException {
        return listDirectoryContents(workspace, repoSlug, commit, path, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List directory contents ({@code GET /repositories/{workspace}/{repo_slug}/src/{commit}/{path}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param path the path
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit} or {@code path} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketTreeEntry> listDirectoryContents(
            final String workspace,
            final String repoSlug,
            final String commit,
            final String path,
            final BitbucketListDirectoryContentsFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNotBlank(path, "path");
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_DIRECTORY_CONTENTS,
                filter.toQueryParameters(),
                request,
                PAGINATED_TREE_ENTRIES_PAGE_SPEC,
                workspace,
                repoSlug,
                commit,
                path);
    }

    /**
     * List directory contents ({@code GET /repositories/{workspace}/{repo_slug}/src/{commit}/}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code commit} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketTreeEntry> listDirectoryContents(
            final String workspace, final String repoSlug, final String commit) throws IOException {
        return listDirectoryContents(
                workspace,
                repoSlug,
                commit,
                BitbucketListDirectoryContentsFilter.empty(),
                BitbucketPageRequest.byPage());
    }

    /**
     * List directory contents ({@code GET /repositories/{workspace}/{repo_slug}/src/{commit}/}).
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
    public BitbucketPage<BitbucketTreeEntry> listDirectoryContents(
            final String workspace, final String repoSlug, final String commit, final BitbucketPageRequest request)
            throws IOException {
        return listDirectoryContents(
                workspace, repoSlug, commit, BitbucketListDirectoryContentsFilter.empty(), request);
    }

    /**
     * List directory contents ({@code GET /repositories/{workspace}/{repo_slug}/src/{commit}/}).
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
    public BitbucketPage<BitbucketTreeEntry> listDirectoryContents(
            final String workspace,
            final String repoSlug,
            final String commit,
            final BitbucketListDirectoryContentsFilter filter)
            throws IOException {
        return listDirectoryContents(workspace, repoSlug, commit, filter, BitbucketPageRequest.byPage());
    }

    /**
     * List directory contents ({@code GET /repositories/{workspace}/{repo_slug}/src/{commit}/}).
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
    public BitbucketPage<BitbucketTreeEntry> listDirectoryContents(
            final String workspace,
            final String repoSlug,
            final String commit,
            final BitbucketListDirectoryContentsFilter filter,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return caller.list(
                HttpCall.of(HttpMethod.GET, LIST_DIRECTORY_CONTENTS_2.expand(workspace, repoSlug, commit) + "/")
                        .withQuery(filter.toQueryParameters()),
                request,
                PAGINATED_TREE_ENTRIES_PAGE_SPEC);
    }

    /**
     * Get raw content ({@code GET /repositories/{workspace}/{repo_slug}/src/{commit}/{file_path}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param filePath the file path
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit} or {@code filePath} is
     *     blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public long getRawContent(
            final String workspace,
            final String repoSlug,
            final String commit,
            final String filePath,
            final OutputStream out)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNotBlank(filePath, "filePath");
        requireNonNull(out, "out");
        return caller.download(
                get(GET_RAW_CONTENT, workspace, repoSlug, commit, filePath).withHeader("Accept", "*/*"), out);
    }

    /**
     * Get raw content ({@code GET /repositories/{workspace}/{repo_slug}/src/{commit}/{file_path}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param filePath the file path
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit} or {@code filePath} is
     *     blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Path getRawContent(
            final String workspace,
            final String repoSlug,
            final String commit,
            final String filePath,
            final Path target)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNotBlank(filePath, "filePath");
        requireNonNull(target, "target");
        return caller.download(
                get(GET_RAW_CONTENT, workspace, repoSlug, commit, filePath).withHeader("Accept", "*/*"), target);
    }
}
