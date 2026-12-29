package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketStandardMergeCheckStatusTest extends AbstractOpenStringEnumTest<BitbucketStandardMergeCheckStatus> {

    BitbucketStandardMergeCheckStatusTest() {
        super(
                BitbucketStandardMergeCheckStatus.class,
                BitbucketStandardMergeCheckStatus::of,
                BitbucketStandardMergeCheckStatus::value,
                "unknown-value",
                BitbucketStandardMergeCheckStatus.UNRECOGNIZED);
    }
}
