package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class BitbucketPipelineStepStateMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final BitbucketPipelineStepState decoded =
                decode("pipeline-step-state-unknown.json", BitbucketPipelineStepState.class);

        assertThat(decoded).isInstanceOf(BitbucketPipelineStepStateUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("pipeline-step-state-unknown.json", BitbucketPipelineStepState.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("pipeline-step-state-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(BitbucketPipelineStepStateUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("pipeline-step-state-unknown.json"));
    }

    private record ListOf(List<BitbucketPipelineStepState> items) {}
}
