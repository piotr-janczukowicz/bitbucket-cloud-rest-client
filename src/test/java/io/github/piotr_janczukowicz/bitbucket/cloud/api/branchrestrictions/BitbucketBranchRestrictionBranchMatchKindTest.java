package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketBranchRestrictionBranchMatchKindTest
        extends AbstractOpenStringEnumTest<BitbucketBranchRestrictionBranchMatchKind> {

    BitbucketBranchRestrictionBranchMatchKindTest() {
        super(
                BitbucketBranchRestrictionBranchMatchKind.class,
                BitbucketBranchRestrictionBranchMatchKind::of,
                BitbucketBranchRestrictionBranchMatchKind::value,
                "unknown-value",
                BitbucketBranchRestrictionBranchMatchKind.UNRECOGNIZED);
    }
}
