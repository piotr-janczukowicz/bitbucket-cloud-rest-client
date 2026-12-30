package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketDiffStatStatusTest extends AbstractOpenStringEnumTest<BitbucketDiffStatStatus> {

    BitbucketDiffStatStatusTest() {
        super(
                BitbucketDiffStatStatus.class,
                BitbucketDiffStatStatus::of,
                BitbucketDiffStatStatus::value,
                "unknown-value",
                BitbucketDiffStatStatus.UNRECOGNIZED);
    }
}
