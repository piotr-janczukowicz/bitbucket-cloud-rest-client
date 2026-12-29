package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class BitbucketPipelineScheduleExecutionMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final BitbucketPipelineScheduleExecution decoded =
                decode("pipeline-schedule-execution-unknown.json", BitbucketPipelineScheduleExecution.class);

        assertThat(decoded).isInstanceOf(BitbucketPipelineScheduleExecutionUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("pipeline-schedule-execution-unknown.json", BitbucketPipelineScheduleExecution.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("pipeline-schedule-execution-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(BitbucketPipelineScheduleExecutionUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("pipeline-schedule-execution-unknown.json"));
    }

    private record ListOf(List<BitbucketPipelineScheduleExecution> items) {}
}
