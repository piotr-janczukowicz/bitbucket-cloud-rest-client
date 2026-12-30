package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPullRequestEndpointBranchTest {

    @Test
    void constructor_shouldCopyMergeStrategies_whenSourceChanges() {
        final List<BitbucketPullRequestEndpointBranchMergeStrategy> source =
                new ArrayList<>(List.of(BitbucketPullRequestEndpointBranchMergeStrategy.MERGE_COMMIT));
        final BitbucketPullRequestEndpointBranch value = BitbucketPullRequestEndpointBranchBuilder.builder(
                        CommonCatalogFixtures.pullRequestEndpointBranch())
                .mergeStrategies(source)
                .build();

        source.clear();

        assertThat(value.mergeStrategies())
                .isEqualTo(List.of(BitbucketPullRequestEndpointBranchMergeStrategy.MERGE_COMMIT));
    }
}
