package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ReportsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateAnnotationPayloadIsCopied() {
        final BitbucketCreateOrUpdateAnnotationPayload fixture =
                ReportsCatalogFixtures.createOrUpdateAnnotationPayload();

        assertThat(BitbucketCreateOrUpdateAnnotationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrUpdateReportPayloadIsCopied() {
        final BitbucketCreateOrUpdateReportPayload fixture = ReportsCatalogFixtures.createOrUpdateReportPayload();

        assertThat(BitbucketCreateOrUpdateReportPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedAnnotationsIsCopied() {
        final BitbucketPaginatedAnnotations fixture = ReportsCatalogFixtures.paginatedAnnotations();

        assertThat(BitbucketPaginatedAnnotationsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedReportsIsCopied() {
        final BitbucketPaginatedReports fixture = ReportsCatalogFixtures.paginatedReports();

        assertThat(BitbucketPaginatedReportsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReportIsCopied() {
        final BitbucketReport fixture = ReportsCatalogFixtures.report();

        assertThat(BitbucketReportBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReportAnnotationIsCopied() {
        final BitbucketReportAnnotation fixture = ReportsCatalogFixtures.reportAnnotation();

        assertThat(BitbucketReportAnnotationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReportDataIsCopied() {
        final BitbucketReportData fixture = ReportsCatalogFixtures.reportData();

        assertThat(BitbucketReportDataBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReportDataValueLinkIsCopied() {
        final BitbucketReportDataValueLink fixture = ReportsCatalogFixtures.reportDataValueLink();

        assertThat(BitbucketReportDataValueLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
