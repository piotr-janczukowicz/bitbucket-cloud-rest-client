package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class BitbucketDeploymentStateCompletedStatusMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final BitbucketDeploymentStateCompletedStatus decoded =
                decode("deployment-state-completed-status-unknown.json", BitbucketDeploymentStateCompletedStatus.class);

        assertThat(decoded).isInstanceOf(BitbucketDeploymentStateCompletedStatusUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "deployment-state-completed-status-unknown.json", BitbucketDeploymentStateCompletedStatus.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("deployment-state-completed-status-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(BitbucketDeploymentStateCompletedStatusUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("deployment-state-completed-status-unknown.json"));
    }

    private record ListOf(List<BitbucketDeploymentStateCompletedStatus> items) {}
}
