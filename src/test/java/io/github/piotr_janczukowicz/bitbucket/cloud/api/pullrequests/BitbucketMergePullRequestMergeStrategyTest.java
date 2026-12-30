package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class BitbucketMergePullRequestMergeStrategyTest
        extends AbstractClosedStringEnumTest<BitbucketMergePullRequestMergeStrategy> {

    BitbucketMergePullRequestMergeStrategyTest() {
        super(
                BitbucketMergePullRequestMergeStrategy.class,
                BitbucketMergePullRequestMergeStrategy::of,
                BitbucketMergePullRequestMergeStrategy::value,
                "unknown-value");
    }
}
