package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketReportAnnotationTest {

    @Test
    void constructor_shouldRefuse_whenLineIsBelowTheMinimum() {
        final BitbucketReportAnnotationBuilder builder = BitbucketReportAnnotationBuilder.builder(
                        ReportsCatalogFixtures.reportAnnotation())
                .line(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenLineIsTheMinimum() {
        final BitbucketReportAnnotationBuilder builder = BitbucketReportAnnotationBuilder.builder(
                        ReportsCatalogFixtures.reportAnnotation())
                .line(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenAdditionalPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketReportAnnotation value = BitbucketReportAnnotationBuilder.builder(
                        ReportsCatalogFixtures.reportAnnotation())
                .additionalProperties(values)
                .build();

        assertThat(value.additionalProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyAdditionalProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final BitbucketReportAnnotation value = BitbucketReportAnnotationBuilder.builder(
                        ReportsCatalogFixtures.reportAnnotation())
                .additionalProperties(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.additionalProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketReportAnnotation value = BitbucketReportAnnotationBuilder.builder(
                        ReportsCatalogFixtures.reportAnnotation())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }

    @Test
    void constructor_shouldRefuseANamedKey_whenAdditionalPropertiesHoldsType() {
        final BitbucketReportAnnotationBuilder builder = BitbucketReportAnnotationBuilder.builder(
                        ReportsCatalogFixtures.reportAnnotation())
                .additionalProperties(Map.of("type", "value"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("type");
    }
}
