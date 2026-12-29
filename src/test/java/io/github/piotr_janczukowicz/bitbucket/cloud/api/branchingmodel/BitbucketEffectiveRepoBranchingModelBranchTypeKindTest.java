package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketEffectiveRepoBranchingModelBranchTypeKindTest
        extends AbstractOpenStringEnumTest<BitbucketEffectiveRepoBranchingModelBranchTypeKind> {

    BitbucketEffectiveRepoBranchingModelBranchTypeKindTest() {
        super(
                BitbucketEffectiveRepoBranchingModelBranchTypeKind.class,
                BitbucketEffectiveRepoBranchingModelBranchTypeKind::of,
                BitbucketEffectiveRepoBranchingModelBranchTypeKind::value,
                "unknown-value",
                BitbucketEffectiveRepoBranchingModelBranchTypeKind.UNRECOGNIZED);
    }
}
