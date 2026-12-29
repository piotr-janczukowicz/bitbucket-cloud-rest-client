package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketReportDataTest {

    @Test
    void constructor_shouldLeaveValueNull_whenValueIsNull() {
        final BitbucketReportData value = BitbucketReportDataBuilder.builder(ReportsCatalogFixtures.reportData())
                .value(null)
                .build();

        assertThat(value.value()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenValueHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketReportData value = BitbucketReportDataBuilder.builder(ReportsCatalogFixtures.reportData())
                .value(values)
                .build();

        assertThat(value.value()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyValue_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final BitbucketReportData value = BitbucketReportDataBuilder.builder(ReportsCatalogFixtures.reportData())
                .value(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.value()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
