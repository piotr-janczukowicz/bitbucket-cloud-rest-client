package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class BitbucketRefMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final BitbucketRef decoded = decode("ref-unknown.json", BitbucketRef.class);

        assertThat(decoded).isInstanceOf(BitbucketRefUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("ref-unknown.json", BitbucketRef.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText("{\"items\":[" + tree("ref-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(BitbucketRefUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("ref-unknown.json"));
    }

    private record ListOf(List<BitbucketRef> items) {}
}
