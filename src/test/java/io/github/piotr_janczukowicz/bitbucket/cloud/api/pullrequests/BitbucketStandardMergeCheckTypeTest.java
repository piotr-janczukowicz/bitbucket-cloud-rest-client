package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketStandardMergeCheckTypeTest extends AbstractOpenStringEnumTest<BitbucketStandardMergeCheckType> {

    BitbucketStandardMergeCheckTypeTest() {
        super(
                BitbucketStandardMergeCheckType.class,
                BitbucketStandardMergeCheckType::of,
                BitbucketStandardMergeCheckType::value,
                "unknown-value",
                BitbucketStandardMergeCheckType.UNRECOGNIZED);
    }
}
