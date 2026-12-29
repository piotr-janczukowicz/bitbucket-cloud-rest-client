package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketListSpec;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketResourceApi;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketApiException;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class BitbucketReportsApi extends BitbucketResourceApi {
    private static final String PARAM_ANNOTATIONID = "annotationId";
    private static final String PARAM_COMMIT = "commit";
    private static final String PARAM_REPOSLUG = "repoSlug";
    private static final String PARAM_REPORTID = "reportId";
    private static final String PARAM_WORKSPACE = "workspace";
    private static final PathTemplate LIST_REPORTS_FOR_COMMIT =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/commit/{commit}/reports");
    private static final PathTemplate GET_REPORT =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/commit/{commit}/reports/{reportId}");
    private static final PathTemplate LIST_ANNOTATIONS_FOR_REPORT =
            PathTemplate.of("/repositories/{workspace}/{repo_slug}/commit/{commit}/reports/{reportId}/annotations");
    private static final PathTemplate GET_ANNOTATION = PathTemplate.of(
            "/repositories/{workspace}/{repo_slug}/commit/{commit}/reports/{reportId}/annotations/{annotationId}");
    private static final JsonType<List<BitbucketReportAnnotation>> REPORT_ANNOTATION_LIST_TYPE =
            JsonTypes.listOf(BitbucketReportAnnotation.class);
    private static final BitbucketListSpec<BitbucketReport> PAGINATED_REPORTS_PAGE_SPEC = BitbucketListSpec.cloud(
            JsonTypes.of(BitbucketPaginatedReports.class),
            BitbucketPaginatedReports::values,
            BitbucketPaginatedReports::next,
            BitbucketPaginatedReports::size);
    private static final BitbucketListSpec<BitbucketReportAnnotation> PAGINATED_ANNOTATIONS_PAGE_SPEC =
            BitbucketListSpec.cloud(
                    JsonTypes.of(BitbucketPaginatedAnnotations.class),
                    BitbucketPaginatedAnnotations::values,
                    BitbucketPaginatedAnnotations::next,
                    BitbucketPaginatedAnnotations::size);

    public BitbucketReportsApi(final BitbucketCaller caller) {
        super(caller, BitbucketFlavor.CLOUD);
    }

    /**
     * List reports for commit ({@code GET /repositories/{workspace}/{repo_slug}/commit/{commit}/reports}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug} or {@code commit} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketReport> listReportsForCommit(
            final String workspace, final String repoSlug, final String commit) throws IOException {
        return listReportsForCommit(workspace, repoSlug, commit, BitbucketPageRequest.byPage());
    }

    /**
     * List reports for commit ({@code GET /repositories/{workspace}/{repo_slug}/commit/{commit}/reports}).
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
    public BitbucketPage<BitbucketReport> listReportsForCommit(
            final String workspace, final String repoSlug, final String commit, final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNonNull(request, "request");
        return list(
                LIST_REPORTS_FOR_COMMIT, Map.of(), request, PAGINATED_REPORTS_PAGE_SPEC, workspace, repoSlug, commit);
    }

    /**
     * Get report ({@code GET /repositories/{workspace}/{repo_slug}/commit/{commit}/reports/{reportId}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param reportId the report id
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit} or {@code reportId} is
     *     blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketReport> getReport(
            final String workspace, final String repoSlug, final String commit, final String reportId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNotBlank(reportId, PARAM_REPORTID);
        return caller.find(get(GET_REPORT, workspace, repoSlug, commit, reportId), BitbucketReport.class);
    }

    /**
     * Create or update report ({@code PUT /repositories/{workspace}/{repo_slug}/commit/{commit}/reports/{reportId}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param reportId the report id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit} or {@code reportId} is
     *     blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketReport createOrUpdateReport(
            final String workspace,
            final String repoSlug,
            final String commit,
            final String reportId,
            final BitbucketCreateOrUpdateReportPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNotBlank(reportId, PARAM_REPORTID);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_REPORT, workspace, repoSlug, commit, reportId), payload), BitbucketReport.class);
    }

    /**
     * Delete report ({@code DELETE /repositories/{workspace}/{repo_slug}/commit/{commit}/reports/{reportId}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param reportId the report id
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit} or {@code reportId} is
     *     blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteReport(final String workspace, final String repoSlug, final String commit, final String reportId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNotBlank(reportId, PARAM_REPORTID);
        caller.send(delete(GET_REPORT, workspace, repoSlug, commit, reportId));
    }

    /**
     * List annotations for report ({@code GET
     * /repositories/{workspace}/{repo_slug}/commit/{commit}/reports/{reportId}/annotations}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param reportId the report id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit} or {@code reportId} is
     *     blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketReportAnnotation> listAnnotationsForReport(
            final String workspace, final String repoSlug, final String commit, final String reportId)
            throws IOException {
        return listAnnotationsForReport(workspace, repoSlug, commit, reportId, BitbucketPageRequest.byPage());
    }

    /**
     * List annotations for report ({@code GET
     * /repositories/{workspace}/{repo_slug}/commit/{commit}/reports/{reportId}/annotations}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param reportId the report id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit} or {@code reportId} is
     *     blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketPage<BitbucketReportAnnotation> listAnnotationsForReport(
            final String workspace,
            final String repoSlug,
            final String commit,
            final String reportId,
            final BitbucketPageRequest request)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNotBlank(reportId, PARAM_REPORTID);
        requireNonNull(request, "request");
        return list(
                LIST_ANNOTATIONS_FOR_REPORT,
                Map.of(),
                request,
                PAGINATED_ANNOTATIONS_PAGE_SPEC,
                workspace,
                repoSlug,
                commit,
                reportId);
    }

    /**
     * Bulk create or update annotations ({@code POST
     * /repositories/{workspace}/{repo_slug}/commit/{commit}/reports/{reportId}/annotations}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param reportId the report id
     * @param body the request body
     * @return the items
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit} or {@code reportId} is
     *     blank
     * @throws NullPointerException if {@code body} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public List<BitbucketReportAnnotation> bulkCreateOrUpdateAnnotations(
            final String workspace,
            final String repoSlug,
            final String commit,
            final String reportId,
            final List<BitbucketReportAnnotation> body)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNotBlank(reportId, PARAM_REPORTID);
        requireNonNull(body, "body");
        return caller.fetch(
                caller.json(post(LIST_ANNOTATIONS_FOR_REPORT, workspace, repoSlug, commit, reportId), body),
                REPORT_ANNOTATION_LIST_TYPE);
    }

    /**
     * Get annotation ({@code GET
     * /repositories/{workspace}/{repo_slug}/commit/{commit}/reports/{reportId}/annotations/{annotationId}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param reportId the report id
     * @param annotationId the annotation id
     * @return the resource, or empty when Bitbucket answers 404
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit}, {@code reportId} or
     *     {@code annotationId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public Optional<BitbucketReportAnnotation> getAnnotation(
            final String workspace,
            final String repoSlug,
            final String commit,
            final String reportId,
            final String annotationId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNotBlank(reportId, PARAM_REPORTID);
        requireNotBlank(annotationId, PARAM_ANNOTATIONID);
        return caller.find(
                get(GET_ANNOTATION, workspace, repoSlug, commit, reportId, annotationId),
                BitbucketReportAnnotation.class);
    }

    /**
     * Create or update annotation ({@code PUT
     * /repositories/{workspace}/{repo_slug}/commit/{commit}/reports/{reportId}/annotations/{annotationId}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param reportId the report id
     * @param annotationId the annotation id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit}, {@code reportId} or
     *     {@code annotationId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public BitbucketReportAnnotation createOrUpdateAnnotation(
            final String workspace,
            final String repoSlug,
            final String commit,
            final String reportId,
            final String annotationId,
            final BitbucketCreateOrUpdateAnnotationPayload payload)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNotBlank(reportId, PARAM_REPORTID);
        requireNotBlank(annotationId, PARAM_ANNOTATIONID);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_ANNOTATION, workspace, repoSlug, commit, reportId, annotationId), payload),
                BitbucketReportAnnotation.class);
    }

    /**
     * Delete annotation ({@code DELETE
     * /repositories/{workspace}/{repo_slug}/commit/{commit}/reports/{reportId}/annotations/{annotationId}}).
     *
     * @param workspace the workspace
     * @param repoSlug the repo slug
     * @param commit the commit
     * @param reportId the report id
     * @param annotationId the annotation id
     * @throws IllegalArgumentException if {@code workspace}, {@code repoSlug}, {@code commit}, {@code reportId} or
     *     {@code annotationId} is blank
     * @throws IOException if the transport fails
     * @throws BitbucketApiException if the response is unsuccessful
     */
    public void deleteAnnotation(
            final String workspace,
            final String repoSlug,
            final String commit,
            final String reportId,
            final String annotationId)
            throws IOException {
        requireNotBlank(workspace, PARAM_WORKSPACE);
        requireNotBlank(repoSlug, PARAM_REPOSLUG);
        requireNotBlank(commit, PARAM_COMMIT);
        requireNotBlank(reportId, PARAM_REPORTID);
        requireNotBlank(annotationId, PARAM_ANNOTATIONID);
        caller.send(delete(GET_ANNOTATION, workspace, repoSlug, commit, reportId, annotationId));
    }
}
