package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class ReportsCatalogFixtures {

    private ReportsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketCreateOrUpdateAnnotationPayload createOrUpdateAnnotationPayload() {
        return BitbucketCreateOrUpdateAnnotationPayloadBuilder.builder()
                .type("type")
                .externalId("external_id")
                .uuid("uuid")
                .annotationType(BitbucketReportAnnotationType.VULNERABILITY)
                .path("path")
                .line(1)
                .summary("summary")
                .details("details")
                .result(BitbucketReportAnnotationResult.PASSED)
                .severity(BitbucketReportAnnotationSeverity.CRITICAL)
                .link("link")
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCreateOrUpdateReportPayload createOrUpdateReportPayload() {
        return BitbucketCreateOrUpdateReportPayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .title("title")
                .details("details")
                .externalId("external_id")
                .reporter("reporter")
                .link("link")
                .remoteLinkEnabled(true)
                .logoUrl("logo_url")
                .reportType(BitbucketReportType.SECURITY)
                .result(BitbucketReportResult.PASSED)
                .data(List.of(reportData()))
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPaginatedAnnotations paginatedAnnotations() {
        return BitbucketPaginatedAnnotationsBuilder.builder()
                .page(1)
                .values(List.of(reportAnnotation()))
                .size(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .build();
    }

    public static BitbucketPaginatedReports paginatedReports() {
        return BitbucketPaginatedReportsBuilder.builder()
                .page(1)
                .values(List.of(report()))
                .size(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .build();
    }

    public static BitbucketReport report() {
        return BitbucketReportBuilder.builder()
                .type("type")
                .uuid("uuid")
                .title("title")
                .details("details")
                .externalId("external_id")
                .reporter("reporter")
                .link("link")
                .remoteLinkEnabled(true)
                .logoUrl("logo_url")
                .reportType(BitbucketReportType.SECURITY)
                .result(BitbucketReportResult.PASSED)
                .data(List.of(reportData()))
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketReportAnnotation reportAnnotation() {
        return BitbucketReportAnnotationBuilder.builder()
                .type("type")
                .externalId("external_id")
                .uuid("uuid")
                .annotationType(BitbucketReportAnnotationType.VULNERABILITY)
                .path("path")
                .line(1)
                .summary("summary")
                .details("details")
                .result(BitbucketReportAnnotationResult.PASSED)
                .severity(BitbucketReportAnnotationSeverity.CRITICAL)
                .link("link")
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketReportData reportData() {
        return BitbucketReportDataBuilder.builder()
                .type(BitbucketReportDataType.BOOLEAN)
                .title("title")
                .value(BitbucketReportDataValue.of("text"))
                .build();
    }

    public static BitbucketReportDataValueLink reportDataValueLink() {
        return BitbucketReportDataValueLinkBuilder.builder()
                .text("text")
                .href("href")
                .build();
    }
}
