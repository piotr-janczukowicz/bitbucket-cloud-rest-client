package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCommitFileAttributeTest extends AbstractOpenStringEnumTest<BitbucketCommitFileAttribute> {

    BitbucketCommitFileAttributeTest() {
        super(
                BitbucketCommitFileAttribute.class,
                BitbucketCommitFileAttribute::of,
                BitbucketCommitFileAttribute::value,
                "unknown-value",
                BitbucketCommitFileAttribute.UNRECOGNIZED);
    }
}
