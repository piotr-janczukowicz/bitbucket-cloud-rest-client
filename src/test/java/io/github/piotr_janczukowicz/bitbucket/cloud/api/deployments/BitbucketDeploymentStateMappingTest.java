package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class BitbucketDeploymentStateMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final BitbucketDeploymentState decoded =
                decode("deployment-state-unknown.json", BitbucketDeploymentState.class);

        assertThat(decoded).isInstanceOf(BitbucketDeploymentStateUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("deployment-state-unknown.json", BitbucketDeploymentState.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText("{\"items\":[" + tree("deployment-state-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(BitbucketDeploymentStateUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("deployment-state-unknown.json"));
    }

    private record ListOf(List<BitbucketDeploymentState> items) {}
}
