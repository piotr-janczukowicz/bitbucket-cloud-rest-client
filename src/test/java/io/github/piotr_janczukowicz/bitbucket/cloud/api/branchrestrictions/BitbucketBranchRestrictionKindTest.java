package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketBranchRestrictionKindTest extends AbstractOpenStringEnumTest<BitbucketBranchRestrictionKind> {

    BitbucketBranchRestrictionKindTest() {
        super(
                BitbucketBranchRestrictionKind.class,
                BitbucketBranchRestrictionKind::of,
                BitbucketBranchRestrictionKind::value,
                "unknown-value",
                BitbucketBranchRestrictionKind.UNRECOGNIZED);
    }
}
