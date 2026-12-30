package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class BitbucketUpdateExplicitGroupPermissionForProjectPermissionTest
        extends AbstractClosedStringEnumTest<BitbucketUpdateExplicitGroupPermissionForProjectPermission> {

    BitbucketUpdateExplicitGroupPermissionForProjectPermissionTest() {
        super(
                BitbucketUpdateExplicitGroupPermissionForProjectPermission.class,
                BitbucketUpdateExplicitGroupPermissionForProjectPermission::of,
                BitbucketUpdateExplicitGroupPermissionForProjectPermission::value,
                "unknown-value");
    }
}
