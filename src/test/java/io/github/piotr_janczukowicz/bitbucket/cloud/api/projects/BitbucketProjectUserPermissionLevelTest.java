package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketProjectUserPermissionLevelTest extends AbstractOpenStringEnumTest<BitbucketProjectUserPermissionLevel> {

    BitbucketProjectUserPermissionLevelTest() {
        super(
                BitbucketProjectUserPermissionLevel.class,
                BitbucketProjectUserPermissionLevel::of,
                BitbucketProjectUserPermissionLevel::value,
                "unknown-value",
                BitbucketProjectUserPermissionLevel.UNRECOGNIZED);
    }
}
