package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class BitbucketPipelineTriggerMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final BitbucketPipelineTrigger decoded =
                decode("pipeline-trigger-unknown.json", BitbucketPipelineTrigger.class);

        assertThat(decoded).isInstanceOf(BitbucketPipelineTriggerUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("pipeline-trigger-unknown.json", BitbucketPipelineTrigger.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText("{\"items\":[" + tree("pipeline-trigger-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(BitbucketPipelineTriggerUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("pipeline-trigger-unknown.json"));
    }

    private record ListOf(List<BitbucketPipelineTrigger> items) {}
}
