package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketRepositoryUserPermissionLevelTest
        extends AbstractOpenStringEnumTest<BitbucketRepositoryUserPermissionLevel> {

    BitbucketRepositoryUserPermissionLevelTest() {
        super(
                BitbucketRepositoryUserPermissionLevel.class,
                BitbucketRepositoryUserPermissionLevel::of,
                BitbucketRepositoryUserPermissionLevel::value,
                "unknown-value",
                BitbucketRepositoryUserPermissionLevel.UNRECOGNIZED);
    }
}
