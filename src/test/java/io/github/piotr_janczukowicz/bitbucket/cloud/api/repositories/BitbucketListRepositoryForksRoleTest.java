package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class BitbucketListRepositoryForksRoleTest extends AbstractClosedStringEnumTest<BitbucketListRepositoryForksRole> {

    BitbucketListRepositoryForksRoleTest() {
        super(
                BitbucketListRepositoryForksRole.class,
                BitbucketListRepositoryForksRole::of,
                BitbucketListRepositoryForksRole::value,
                "unknown-value");
    }
}
