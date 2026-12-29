package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class BitbucketPipelineStateMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final BitbucketPipelineState decoded = decode("pipeline-state-unknown.json", BitbucketPipelineState.class);

        assertThat(decoded).isInstanceOf(BitbucketPipelineStateUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("pipeline-state-unknown.json", BitbucketPipelineState.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText("{\"items\":[" + tree("pipeline-state-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(BitbucketPipelineStateUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("pipeline-state-unknown.json"));
    }

    private record ListOf(List<BitbucketPipelineState> items) {}
}
