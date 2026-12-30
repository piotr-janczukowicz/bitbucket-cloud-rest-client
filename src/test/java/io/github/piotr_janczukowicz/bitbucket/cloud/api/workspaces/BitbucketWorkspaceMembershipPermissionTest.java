package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketWorkspaceMembershipPermissionTest
        extends AbstractOpenStringEnumTest<BitbucketWorkspaceMembershipPermission> {

    BitbucketWorkspaceMembershipPermissionTest() {
        super(
                BitbucketWorkspaceMembershipPermission.class,
                BitbucketWorkspaceMembershipPermission::of,
                BitbucketWorkspaceMembershipPermission::value,
                "unknown-value",
                BitbucketWorkspaceMembershipPermission.UNRECOGNIZED);
    }
}
