package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class BitbucketListRepositoriesInWorkspaceRoleTest
        extends AbstractClosedStringEnumTest<BitbucketListRepositoriesInWorkspaceRole> {

    BitbucketListRepositoriesInWorkspaceRoleTest() {
        super(
                BitbucketListRepositoriesInWorkspaceRole.class,
                BitbucketListRepositoriesInWorkspaceRole::of,
                BitbucketListRepositoriesInWorkspaceRole::value,
                "unknown-value");
    }
}
