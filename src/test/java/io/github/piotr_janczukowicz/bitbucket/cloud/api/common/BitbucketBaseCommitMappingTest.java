package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class BitbucketBaseCommitMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final BitbucketBaseCommit decoded = decode("base-commit-unknown.json", BitbucketBaseCommit.class);

        assertThat(decoded).isInstanceOf(BitbucketBaseCommitUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("base-commit-unknown.json", BitbucketBaseCommit.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText("{\"items\":[" + tree("base-commit-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(BitbucketBaseCommitUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("base-commit-unknown.json"));
    }

    private record ListOf(List<BitbucketBaseCommit> items) {}
}
