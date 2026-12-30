package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCustomPreMergeCheckTypeTest extends AbstractOpenStringEnumTest<BitbucketCustomPreMergeCheckType> {

    BitbucketCustomPreMergeCheckTypeTest() {
        super(
                BitbucketCustomPreMergeCheckType.class,
                BitbucketCustomPreMergeCheckType::of,
                BitbucketCustomPreMergeCheckType::value,
                "unknown-value",
                BitbucketCustomPreMergeCheckType.UNRECOGNIZED);
    }
}
