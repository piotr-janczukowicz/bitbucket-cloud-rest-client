package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class BitbucketReportDataValueMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final BitbucketReportDataValue decoded =
                decode("report-data-value-as-unknown.json", BitbucketReportDataValue.class);

        assertThat(decoded).isInstanceOf(BitbucketReportDataValueUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("report-data-value-as-unknown.json", BitbucketReportDataValue.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("report-data-value-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(BitbucketReportDataValueUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("report-data-value-as-unknown.json"));
    }

    private record ListOf(List<BitbucketReportDataValue> items) {}
}
