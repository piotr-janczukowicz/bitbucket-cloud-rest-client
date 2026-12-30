package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketRepositoryGroupPermissionLevelTest
        extends AbstractOpenStringEnumTest<BitbucketRepositoryGroupPermissionLevel> {

    BitbucketRepositoryGroupPermissionLevelTest() {
        super(
                BitbucketRepositoryGroupPermissionLevel.class,
                BitbucketRepositoryGroupPermissionLevel::of,
                BitbucketRepositoryGroupPermissionLevel::value,
                "unknown-value",
                BitbucketRepositoryGroupPermissionLevel.UNRECOGNIZED);
    }
}
