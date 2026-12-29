package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class BitbucketReportsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private BitbucketReportsApi api() {
        return new BitbucketReportsApi(BitbucketApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketReportsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listReportsForCommit_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPaginatedReports.class, "paginated-reports.json")));

        final BitbucketPage<BitbucketReport> page = api().listReportsForCommit("workspace", "repo_slug", "commit");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ReportsCatalogFixtures.paginatedReports().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commit/commit/reports");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listReportsForCommit_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketPaginatedReports.class, "paginated-reports.json")));

        final BitbucketPage<BitbucketReport> page =
                api().listReportsForCommit("workspace", "repo_slug", "commit", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ReportsCatalogFixtures.paginatedReports().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commit/commit/reports");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listReportsForCommit_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketReportsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listReportsForCommit("workspace", "repo_slug", "commit", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listReportsForCommit_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketReportsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listReportsForCommit(value, "repo_slug", "commit"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getReport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketReport.class, "report.json")));

        final Optional<BitbucketReport> result = api().getReport("workspace", "repo_slug", "commit", "reportId");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ReportsCatalogFixtures.report());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getReport_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketReport> result = api().getReport("workspace", "repo_slug", "commit", "reportId");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getReport_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketReportsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getReport(value, "repo_slug", "commit", "reportId"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createOrUpdateReport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketReport.class, "report.json")));

        final BitbucketReport result = api().createOrUpdateReport(
                        "workspace",
                        "repo_slug",
                        "commit",
                        "reportId",
                        ReportsCatalogFixtures.createOrUpdateReportPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ReportsCatalogFixtures.report());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createOrUpdateReport_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createOrUpdateReport(
                        "workspace",
                        "repo_slug",
                        "commit",
                        "reportId",
                        ReportsCatalogFixtures.createOrUpdateReportPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createOrUpdateReport_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketReportsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createOrUpdateReport("workspace", "repo_slug", "commit", "reportId", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createOrUpdateReport_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketReportsApi api = api();
        final BitbucketCreateOrUpdateReportPayload payload = ReportsCatalogFixtures.createOrUpdateReportPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createOrUpdateReport(value, "repo_slug", "commit", "reportId", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteReport_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteReport("workspace", "repo_slug", "commit", "reportId");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteReport_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteReport("workspace", "repo_slug", "commit", "reportId"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteReport_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketReportsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteReport(value, "repo_slug", "commit", "reportId"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAnnotationsForReport_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedAnnotations.class, "paginated-annotations.json")));

        final BitbucketPage<BitbucketReportAnnotation> page =
                api().listAnnotationsForReport("workspace", "repo_slug", "commit", "reportId");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ReportsCatalogFixtures.paginatedAnnotations().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listAnnotationsForReport_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedAnnotations.class, "paginated-annotations.json")));

        final BitbucketPage<BitbucketReportAnnotation> page = api().listAnnotationsForReport(
                        "workspace", "repo_slug", "commit", "reportId", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ReportsCatalogFixtures.paginatedAnnotations().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listAnnotationsForReport_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketReportsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listAnnotationsForReport("workspace", "repo_slug", "commit", "reportId", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listAnnotationsForReport_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketReportsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listAnnotationsForReport(value, "repo_slug", "commit", "reportId"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bulkCreateOrUpdateAnnotations_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(BitbucketReportAnnotation.class, "report-annotation.json") + "]"));

        final List<BitbucketReportAnnotation> result = api().bulkCreateOrUpdateAnnotations(
                        "workspace",
                        "repo_slug",
                        "commit",
                        "reportId",
                        List.of(ReportsCatalogFixtures.reportAnnotation()));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(ReportsCatalogFixtures.reportAnnotation());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations");
        });
    }

    @Test
    void bulkCreateOrUpdateAnnotations_shouldRefuseNull_whenBodyIsNull() throws Exception {
        final BitbucketReportsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.bulkCreateOrUpdateAnnotations("workspace", "repo_slug", "commit", "reportId", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bulkCreateOrUpdateAnnotations_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketReportsApi api = api();
        final List<BitbucketReportAnnotation> body = List.of(ReportsCatalogFixtures.reportAnnotation());

        final Throwable thrown =
                catchThrowable(() -> api.bulkCreateOrUpdateAnnotations(value, "repo_slug", "commit", "reportId", body));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAnnotation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketReportAnnotation.class, "report-annotation.json")));

        final Optional<BitbucketReportAnnotation> result =
                api().getAnnotation("workspace", "repo_slug", "commit", "reportId", "annotationId");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ReportsCatalogFixtures.reportAnnotation());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "GET /2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations/annotationId");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAnnotation_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketReportAnnotation> result =
                api().getAnnotation("workspace", "repo_slug", "commit", "reportId", "annotationId");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAnnotation_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketReportsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getAnnotation(value, "repo_slug", "commit", "reportId", "annotationId"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createOrUpdateAnnotation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(BitbucketReportAnnotation.class, "report-annotation.json")));

        final BitbucketReportAnnotation result = api().createOrUpdateAnnotation(
                        "workspace",
                        "repo_slug",
                        "commit",
                        "reportId",
                        "annotationId",
                        ReportsCatalogFixtures.createOrUpdateAnnotationPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ReportsCatalogFixtures.reportAnnotation());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations/annotationId");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createOrUpdateAnnotation_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createOrUpdateAnnotation(
                        "workspace",
                        "repo_slug",
                        "commit",
                        "reportId",
                        "annotationId",
                        ReportsCatalogFixtures.createOrUpdateAnnotationPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createOrUpdateAnnotation_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketReportsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.createOrUpdateAnnotation("workspace", "repo_slug", "commit", "reportId", "annotationId", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createOrUpdateAnnotation_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketReportsApi api = api();
        final BitbucketCreateOrUpdateAnnotationPayload payload =
                ReportsCatalogFixtures.createOrUpdateAnnotationPayload();

        final Throwable thrown = catchThrowable(
                () -> api.createOrUpdateAnnotation(value, "repo_slug", "commit", "reportId", "annotationId", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteAnnotation_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteAnnotation("workspace", "repo_slug", "commit", "reportId", "annotationId");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations/annotationId");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteAnnotation_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteAnnotation("workspace", "repo_slug", "commit", "reportId", "annotationId"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteAnnotation_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketReportsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteAnnotation(value, "repo_slug", "commit", "reportId", "annotationId"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }
}
