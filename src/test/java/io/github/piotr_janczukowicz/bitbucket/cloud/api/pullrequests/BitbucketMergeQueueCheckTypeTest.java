package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketMergeQueueCheckTypeTest extends AbstractOpenStringEnumTest<BitbucketMergeQueueCheckType> {

    BitbucketMergeQueueCheckTypeTest() {
        super(
                BitbucketMergeQueueCheckType.class,
                BitbucketMergeQueueCheckType::of,
                BitbucketMergeQueueCheckType::value,
                "unknown-value",
                BitbucketMergeQueueCheckType.UNRECOGNIZED);
    }
}
