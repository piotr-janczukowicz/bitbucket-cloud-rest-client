package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketMergeQueueCheckStatusTest extends AbstractOpenStringEnumTest<BitbucketMergeQueueCheckStatus> {

    BitbucketMergeQueueCheckStatusTest() {
        super(
                BitbucketMergeQueueCheckStatus.class,
                BitbucketMergeQueueCheckStatus::of,
                BitbucketMergeQueueCheckStatus::value,
                "unknown-value",
                BitbucketMergeQueueCheckStatus.UNRECOGNIZED);
    }
}
