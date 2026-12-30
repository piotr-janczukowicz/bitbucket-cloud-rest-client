package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketProjectBranchingModelBranchTypeKindTest
        extends AbstractOpenStringEnumTest<BitbucketProjectBranchingModelBranchTypeKind> {

    BitbucketProjectBranchingModelBranchTypeKindTest() {
        super(
                BitbucketProjectBranchingModelBranchTypeKind.class,
                BitbucketProjectBranchingModelBranchTypeKind::of,
                BitbucketProjectBranchingModelBranchTypeKind::value,
                "unknown-value",
                BitbucketProjectBranchingModelBranchTypeKind.UNRECOGNIZED);
    }
}
