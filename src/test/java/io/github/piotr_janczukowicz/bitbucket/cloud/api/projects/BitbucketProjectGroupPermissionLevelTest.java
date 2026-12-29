package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketProjectGroupPermissionLevelTest
        extends AbstractOpenStringEnumTest<BitbucketProjectGroupPermissionLevel> {

    BitbucketProjectGroupPermissionLevelTest() {
        super(
                BitbucketProjectGroupPermissionLevel.class,
                BitbucketProjectGroupPermissionLevel::of,
                BitbucketProjectGroupPermissionLevel::value,
                "unknown-value",
                BitbucketProjectGroupPermissionLevel.UNRECOGNIZED);
    }
}
