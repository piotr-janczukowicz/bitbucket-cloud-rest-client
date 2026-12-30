package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketMergeQueuePullRequestTypeTest extends AbstractOpenStringEnumTest<BitbucketMergeQueuePullRequestType> {

    BitbucketMergeQueuePullRequestTypeTest() {
        super(
                BitbucketMergeQueuePullRequestType.class,
                BitbucketMergeQueuePullRequestType::of,
                BitbucketMergeQueuePullRequestType::value,
                "unknown-value",
                BitbucketMergeQueuePullRequestType.UNRECOGNIZED);
    }
}
