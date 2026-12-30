package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketMergeQueuePullRequestStatusTest
        extends AbstractOpenStringEnumTest<BitbucketMergeQueuePullRequestStatus> {

    BitbucketMergeQueuePullRequestStatusTest() {
        super(
                BitbucketMergeQueuePullRequestStatus.class,
                BitbucketMergeQueuePullRequestStatus::of,
                BitbucketMergeQueuePullRequestStatus::value,
                "unknown-value",
                BitbucketMergeQueuePullRequestStatus.UNRECOGNIZED);
    }
}
