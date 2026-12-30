package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class BitbucketPipelineStateInProgressStageMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final BitbucketPipelineStateInProgressStage decoded =
                decode("pipeline-state-in-progress-stage-unknown.json", BitbucketPipelineStateInProgressStage.class);

        assertThat(decoded).isInstanceOf(BitbucketPipelineStateInProgressStageUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("pipeline-state-in-progress-stage-unknown.json", BitbucketPipelineStateInProgressStage.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("pipeline-state-in-progress-stage-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(BitbucketPipelineStateInProgressStageUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("pipeline-state-in-progress-stage-unknown.json"));
    }

    private record ListOf(List<BitbucketPipelineStateInProgressStage> items) {}
}
