package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class BitbucketPipelineStateCompletedResultMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final BitbucketPipelineStateCompletedResult decoded =
                decode("pipeline-state-completed-result-unknown.json", BitbucketPipelineStateCompletedResult.class);

        assertThat(decoded).isInstanceOf(BitbucketPipelineStateCompletedResultUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("pipeline-state-completed-result-unknown.json", BitbucketPipelineStateCompletedResult.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("pipeline-state-completed-result-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(BitbucketPipelineStateCompletedResultUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("pipeline-state-completed-result-unknown.json"));
    }

    private record ListOf(List<BitbucketPipelineStateCompletedResult> items) {}
}
