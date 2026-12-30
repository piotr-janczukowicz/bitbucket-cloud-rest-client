package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketRepositoryPermissionLevelTest extends AbstractOpenStringEnumTest<BitbucketRepositoryPermissionLevel> {

    BitbucketRepositoryPermissionLevelTest() {
        super(
                BitbucketRepositoryPermissionLevel.class,
                BitbucketRepositoryPermissionLevel::of,
                BitbucketRepositoryPermissionLevel::value,
                "unknown-value",
                BitbucketRepositoryPermissionLevel.UNRECOGNIZED);
    }
}
