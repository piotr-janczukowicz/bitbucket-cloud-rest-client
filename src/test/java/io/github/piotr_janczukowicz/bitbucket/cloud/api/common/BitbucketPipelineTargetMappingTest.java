package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class BitbucketPipelineTargetMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final BitbucketPipelineTarget decoded = decode("pipeline-target-unknown.json", BitbucketPipelineTarget.class);

        assertThat(decoded).isInstanceOf(BitbucketPipelineTargetUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("pipeline-target-unknown.json", BitbucketPipelineTarget.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText("{\"items\":[" + tree("pipeline-target-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(BitbucketPipelineTargetUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("pipeline-target-unknown.json"));
    }

    private record ListOf(List<BitbucketPipelineTarget> items) {}
}
