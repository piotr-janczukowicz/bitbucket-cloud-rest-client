package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCurrentUserPermissionCheckStatusTest
        extends AbstractOpenStringEnumTest<BitbucketCurrentUserPermissionCheckStatus> {

    BitbucketCurrentUserPermissionCheckStatusTest() {
        super(
                BitbucketCurrentUserPermissionCheckStatus.class,
                BitbucketCurrentUserPermissionCheckStatus::of,
                BitbucketCurrentUserPermissionCheckStatus::value,
                "unknown-value",
                BitbucketCurrentUserPermissionCheckStatus.UNRECOGNIZED);
    }
}
