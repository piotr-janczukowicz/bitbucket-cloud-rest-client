package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketBranchMergeStrategyTest extends AbstractOpenStringEnumTest<BitbucketBranchMergeStrategy> {

    BitbucketBranchMergeStrategyTest() {
        super(
                BitbucketBranchMergeStrategy.class,
                BitbucketBranchMergeStrategy::of,
                BitbucketBranchMergeStrategy::value,
                "unknown-value",
                BitbucketBranchMergeStrategy.UNRECOGNIZED);
    }
}
