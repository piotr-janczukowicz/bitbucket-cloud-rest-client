package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class BitbucketPipelineStepStateCompletedResultMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final BitbucketPipelineStepStateCompletedResult decoded = decode(
                "pipeline-step-state-completed-result-unknown.json", BitbucketPipelineStepStateCompletedResult.class);

        assertThat(decoded).isInstanceOf(BitbucketPipelineStepStateCompletedResultUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "pipeline-step-state-completed-result-unknown.json", BitbucketPipelineStepStateCompletedResult.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("pipeline-step-state-completed-result-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items())
                .singleElement()
                .isInstanceOf(BitbucketPipelineStepStateCompletedResultUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("pipeline-step-state-completed-result-unknown.json"));
    }

    private record ListOf(List<BitbucketPipelineStepStateCompletedResult> items) {}
}
