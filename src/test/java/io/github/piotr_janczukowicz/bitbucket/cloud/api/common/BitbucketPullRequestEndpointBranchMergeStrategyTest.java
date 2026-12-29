package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPullRequestEndpointBranchMergeStrategyTest
        extends AbstractOpenStringEnumTest<BitbucketPullRequestEndpointBranchMergeStrategy> {

    BitbucketPullRequestEndpointBranchMergeStrategyTest() {
        super(
                BitbucketPullRequestEndpointBranchMergeStrategy.class,
                BitbucketPullRequestEndpointBranchMergeStrategy::of,
                BitbucketPullRequestEndpointBranchMergeStrategy::value,
                "unknown-value",
                BitbucketPullRequestEndpointBranchMergeStrategy.UNRECOGNIZED);
    }
}
