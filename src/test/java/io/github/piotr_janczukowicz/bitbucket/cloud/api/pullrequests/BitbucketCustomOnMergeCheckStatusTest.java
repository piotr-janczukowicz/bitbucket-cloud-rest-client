package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCustomOnMergeCheckStatusTest extends AbstractOpenStringEnumTest<BitbucketCustomOnMergeCheckStatus> {

    BitbucketCustomOnMergeCheckStatusTest() {
        super(
                BitbucketCustomOnMergeCheckStatus.class,
                BitbucketCustomOnMergeCheckStatus::of,
                BitbucketCustomOnMergeCheckStatus::value,
                "unknown-value",
                BitbucketCustomOnMergeCheckStatus.UNRECOGNIZED);
    }
}
