package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class BitbucketPullRequestMergeabilityCheckMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final BitbucketPullRequestMergeabilityCheck decoded =
                decode("pull-request-mergeability-check-unknown.json", BitbucketPullRequestMergeabilityCheck.class);

        assertThat(decoded).isInstanceOf(BitbucketPullRequestMergeabilityCheckUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("pull-request-mergeability-check-unknown.json", BitbucketPullRequestMergeabilityCheck.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("pull-request-mergeability-check-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(BitbucketPullRequestMergeabilityCheckUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("pull-request-mergeability-check-unknown.json"));
    }

    private record ListOf(List<BitbucketPullRequestMergeabilityCheck> items) {}
}
