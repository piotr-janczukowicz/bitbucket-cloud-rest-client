package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCustomOnMergeCheckTypeTest extends AbstractOpenStringEnumTest<BitbucketCustomOnMergeCheckType> {

    BitbucketCustomOnMergeCheckTypeTest() {
        super(
                BitbucketCustomOnMergeCheckType.class,
                BitbucketCustomOnMergeCheckType::of,
                BitbucketCustomOnMergeCheckType::value,
                "unknown-value",
                BitbucketCustomOnMergeCheckType.UNRECOGNIZED);
    }
}
