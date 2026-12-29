package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketBranchRestrictionBranchTypeTest
        extends AbstractOpenStringEnumTest<BitbucketBranchRestrictionBranchType> {

    BitbucketBranchRestrictionBranchTypeTest() {
        super(
                BitbucketBranchRestrictionBranchType.class,
                BitbucketBranchRestrictionBranchType::of,
                BitbucketBranchRestrictionBranchType::value,
                "unknown-value",
                BitbucketBranchRestrictionBranchType.UNRECOGNIZED);
    }
}
