package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketBranchingModelBranchTypeKindTest
        extends AbstractOpenStringEnumTest<BitbucketBranchingModelBranchTypeKind> {

    BitbucketBranchingModelBranchTypeKindTest() {
        super(
                BitbucketBranchingModelBranchTypeKind.class,
                BitbucketBranchingModelBranchTypeKind::of,
                BitbucketBranchingModelBranchTypeKind::value,
                "unknown-value",
                BitbucketBranchingModelBranchTypeKind.UNRECOGNIZED);
    }
}
