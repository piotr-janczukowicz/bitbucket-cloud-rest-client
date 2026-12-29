package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class BitbucketUpdateExplicitGroupPermissionForRepositoryPermissionTest
        extends AbstractClosedStringEnumTest<BitbucketUpdateExplicitGroupPermissionForRepositoryPermission> {

    BitbucketUpdateExplicitGroupPermissionForRepositoryPermissionTest() {
        super(
                BitbucketUpdateExplicitGroupPermissionForRepositoryPermission.class,
                BitbucketUpdateExplicitGroupPermissionForRepositoryPermission::of,
                BitbucketUpdateExplicitGroupPermissionForRepositoryPermission::value,
                "unknown-value");
    }
}
