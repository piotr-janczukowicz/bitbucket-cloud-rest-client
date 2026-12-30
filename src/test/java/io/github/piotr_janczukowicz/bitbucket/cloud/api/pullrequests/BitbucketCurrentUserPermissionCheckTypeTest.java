package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCurrentUserPermissionCheckTypeTest
        extends AbstractOpenStringEnumTest<BitbucketCurrentUserPermissionCheckType> {

    BitbucketCurrentUserPermissionCheckTypeTest() {
        super(
                BitbucketCurrentUserPermissionCheckType.class,
                BitbucketCurrentUserPermissionCheckType::of,
                BitbucketCurrentUserPermissionCheckType::value,
                "unknown-value",
                BitbucketCurrentUserPermissionCheckType.UNRECOGNIZED);
    }
}
