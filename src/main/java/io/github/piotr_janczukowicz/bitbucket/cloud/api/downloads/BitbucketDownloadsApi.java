package io.github.piotr_janczukowicz.bitbucket.cloud.api.downloads;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketResourceApi;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketApiException;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.nio.file.Path;

public final class BitbucketDownloadsApi extends BitbucketResourceApi {
    private static final String PARAM_ACCEPT = "Accept";
    private static final String PARAM_FILENAME = "filename";
    private static final String PARAM_REPOSLUG = "repoSlug";
    private static final String PARAM_WORKSPACE = "workspace";
    private static final PathTemplate GET_DOWNLOAD_ARTIFACTS =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/downloads");
    private static final PathTemplate GET_DOWNLOAD_ARTIFACT_LINK =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/downloads/{filename}");

    public BitbucketDownloadsApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * Get download artifacts ({@code GET /repositories/{workspace}/{repo_slug}/downloads}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @return the text of the body
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public String getDownloadArtifacts(final String workspace, final String repoSlug) throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        return fetchText(get(GET_DOWNLOAD_ARTIFACTS, workspace, repoSlug)
                .withHeader(PARAM_ACCEPT, "application/json, */*;q=0.1"));
    }

    /**
     * Create download artifact ({@code POST /repositories/{workspace}/{repo_slug}/downloads}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param form the form to send
     * @throws IllegalArgumentException if {@code workspace} or {@code repoSlug} is blank
     * @throws NullPointerException if {@code form} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void createDownloadArtifact(final String workspace, final String repoSlug, final MultipartFormData form)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNonNull(form, "form");
        caller.send(caller.multipart(post(GET_DOWNLOAD_ARTIFACTS, workspace, repoSlug), form));
    }

    /**
     * Get download artifact link ({@code GET /repositories/{workspace}/{repo_slug}/downloads/{filename}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param filename the filename
     * @return the location Bitbucket redirects to
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code filename} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public URI getDownloadArtifactLink(final String workspace, final String repoSlug, final String filename)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(filename, PARAM_FILENAME);
        return caller.location(get(GET_DOWNLOAD_ARTIFACT_LINK, workspace, repoSlug, filename));
    }

    /**
     * Get download artifact link ({@code GET /repositories/{workspace}/{repo_slug}/downloads/{filename}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param filename the filename
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code filename} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public long getDownloadArtifactLink(
            final String workspace, final String repoSlug, final String filename, final OutputStream out)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(filename, PARAM_FILENAME);
        requireNonNull(out, "out");
        return caller.download(
                get(GET_DOWNLOAD_ARTIFACT_LINK, workspace, repoSlug, filename).withHeader(PARAM_ACCEPT, "*/*"), out);
    }

    /**
     * Get download artifact link ({@code GET /repositories/{workspace}/{repo_slug}/downloads/{filename}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param filename the filename
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code filename} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Path getDownloadArtifactLink(
            final String workspace, final String repoSlug, final String filename, final Path target)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(filename, PARAM_FILENAME);
        requireNonNull(target, "target");
        return caller.download(
                get(GET_DOWNLOAD_ARTIFACT_LINK, workspace, repoSlug, filename).withHeader(PARAM_ACCEPT, "*/*"), target);
    }

    /**
     * Delete download artifact ({@code DELETE /repositories/{workspace}/{repo_slug}/downloads/{filename}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param filename the filename
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code filename} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteDownloadArtifact(final String workspace, final String repoSlug, final String filename)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(filename, PARAM_FILENAME);
        caller.send(delete(GET_DOWNLOAD_ARTIFACT_LINK, workspace, repoSlug, filename));
    }
}
