package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketRepositoryScmTest extends AbstractOpenStringEnumTest<BitbucketRepositoryScm> {

    BitbucketRepositoryScmTest() {
        super(
                BitbucketRepositoryScm.class,
                BitbucketRepositoryScm::of,
                BitbucketRepositoryScm::value,
                "unknown-value",
                BitbucketRepositoryScm.UNRECOGNIZED);
    }
}
