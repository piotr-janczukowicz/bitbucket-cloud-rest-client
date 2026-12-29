package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketRepositoryForkPolicyTest extends AbstractOpenStringEnumTest<BitbucketRepositoryForkPolicy> {

    BitbucketRepositoryForkPolicyTest() {
        super(
                BitbucketRepositoryForkPolicy.class,
                BitbucketRepositoryForkPolicy::of,
                BitbucketRepositoryForkPolicy::value,
                "unknown-value",
                BitbucketRepositoryForkPolicy.UNRECOGNIZED);
    }
}
