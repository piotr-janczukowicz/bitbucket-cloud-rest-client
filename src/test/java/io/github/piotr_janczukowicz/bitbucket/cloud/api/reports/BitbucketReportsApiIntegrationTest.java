package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class BitbucketReportsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketReportsApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketReportsApi(BitbucketCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<BitbucketReportsApi> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            request.accept(new BitbucketReportsApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void listReportsForCommit_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedReports page = BitbucketPaginatedReportsBuilder.builder(
                        ReportsCatalogFixtures.paginatedReports())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketReport> items = call(api ->
                api.listReportsForCommit("workspace", "repo_slug", "commit").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/reports");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/reports", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/reports");
    }

    @Test
    void listReportsForCommit_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/commit/commit/reports?page=2";
        final BitbucketPaginatedReports last = BitbucketPaginatedReportsBuilder.builder(
                        ReportsCatalogFixtures.paginatedReports())
                .next(null)
                .build();
        final BitbucketPaginatedReports first =
                BitbucketPaginatedReportsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketReport> items = call(api ->
                api.listReportsForCommit("workspace", "repo_slug", "commit").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/reports", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/reports", "page", "2");
    }

    @Test
    void getReport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketReport.class, "report.json")));

        final Optional<BitbucketReport> result =
                call(api -> api.getReport("workspace", "repo_slug", "commit", "reportId"));

        assertThat(result).contains(ReportsCatalogFixtures.report());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId");
    }

    @Test
    void getReport_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketReport> result =
                call(api -> api.getReport("workspace", "repo_slug", "commit", "reportId"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId");
    }

    @Test
    void createOrUpdateReport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketReport.class, "report.json")));

        final BitbucketReport result = call(api -> api.createOrUpdateReport(
                "workspace", "repo_slug", "commit", "reportId", ReportsCatalogFixtures.createOrUpdateReportPayload()));

        assertThat(result).isEqualTo(ReportsCatalogFixtures.report());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId",
                BitbucketApiStubSupport.json(ReportsCatalogFixtures.createOrUpdateReportPayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId",
                "Content-Type",
                "application/json");
    }

    @Test
    void createOrUpdateReport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketReportsApi, Object> request = api -> api.createOrUpdateReport(
                "workspace", "repo_slug", "commit", "reportId", ReportsCatalogFixtures.createOrUpdateReportPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId");
    }

    @Test
    void deleteReport_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteReport("workspace", "repo_slug", "commit", "reportId"));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId");
    }

    @Test
    void deleteReport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketReportsApi> request =
                api -> api.deleteReport("workspace", "repo_slug", "commit", "reportId");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId");
    }

    @Test
    void listAnnotationsForReport_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedAnnotations page = BitbucketPaginatedAnnotationsBuilder.builder(
                        ReportsCatalogFixtures.paginatedAnnotations())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketReportAnnotation> items =
                call(api -> api.listAnnotationsForReport("workspace", "repo_slug", "commit", "reportId")
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations");
        HTTP.verifyQueryParam(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations",
                "pagelen",
                "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations");
    }

    @Test
    void listAnnotationsForReport_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations?page=2";
        final BitbucketPaginatedAnnotations last = BitbucketPaginatedAnnotationsBuilder.builder(
                        ReportsCatalogFixtures.paginatedAnnotations())
                .next(null)
                .build();
        final BitbucketPaginatedAnnotations first =
                BitbucketPaginatedAnnotationsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketReportAnnotation> items =
                call(api -> api.listAnnotationsForReport("workspace", "repo_slug", "commit", "reportId")
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(
                GET, "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations", 2);
        HTTP.verifyQueryParam(
                GET, "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations", "page", "2");
    }

    @Test
    void bulkCreateOrUpdateAnnotations_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations",
                BitbucketApiStubSupport.okJson(
                        "[" + FileUtils.readString(BitbucketReportAnnotation.class, "report-annotation.json") + "]"));

        final List<BitbucketReportAnnotation> result = call(api -> api.bulkCreateOrUpdateAnnotations(
                "workspace", "repo_slug", "commit", "reportId", List.of(ReportsCatalogFixtures.reportAnnotation())));

        assertThat(result).containsExactly(ReportsCatalogFixtures.reportAnnotation());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations",
                BitbucketApiStubSupport.json(List.of(ReportsCatalogFixtures.reportAnnotation())));
        HTTP.verifyHeader(
                POST,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations",
                "Content-Type",
                "application/json");
    }

    @Test
    void getAnnotation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations/annotationId",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketReportAnnotation.class, "report-annotation.json")));

        final Optional<BitbucketReportAnnotation> result =
                call(api -> api.getAnnotation("workspace", "repo_slug", "commit", "reportId", "annotationId"));

        assertThat(result).contains(ReportsCatalogFixtures.reportAnnotation());
        HTTP.verifyRequested(
                GET, "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations/annotationId");
        HTTP.verifyAbsentBody(
                GET, "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations/annotationId");
    }

    @Test
    void getAnnotation_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations/annotationId",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketReportAnnotation> result =
                call(api -> api.getAnnotation("workspace", "repo_slug", "commit", "reportId", "annotationId"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations/annotationId");
    }

    @Test
    void createOrUpdateAnnotation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations/annotationId",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketReportAnnotation.class, "report-annotation.json")));

        final BitbucketReportAnnotation result = call(api -> api.createOrUpdateAnnotation(
                "workspace",
                "repo_slug",
                "commit",
                "reportId",
                "annotationId",
                ReportsCatalogFixtures.createOrUpdateAnnotationPayload()));

        assertThat(result).isEqualTo(ReportsCatalogFixtures.reportAnnotation());
        HTTP.verifyRequested(
                PUT, "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations/annotationId");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations/annotationId",
                BitbucketApiStubSupport.json(ReportsCatalogFixtures.createOrUpdateAnnotationPayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations/annotationId",
                "Content-Type",
                "application/json");
    }

    @Test
    void createOrUpdateAnnotation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations/annotationId",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketReportsApi, Object> request = api -> api.createOrUpdateAnnotation(
                "workspace",
                "repo_slug",
                "commit",
                "reportId",
                "annotationId",
                ReportsCatalogFixtures.createOrUpdateAnnotationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations/annotationId");
    }

    @Test
    void deleteAnnotation_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations/annotationId",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteAnnotation("workspace", "repo_slug", "commit", "reportId", "annotationId"));

        HTTP.verifyRequested(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations/annotationId");
        HTTP.verifyAbsentBody(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations/annotationId");
    }

    @Test
    void deleteAnnotation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations/annotationId",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketReportsApi> request =
                api -> api.deleteAnnotation("workspace", "repo_slug", "commit", "reportId", "annotationId");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/commit/commit/reports/reportId/annotations/annotationId");
    }
}
