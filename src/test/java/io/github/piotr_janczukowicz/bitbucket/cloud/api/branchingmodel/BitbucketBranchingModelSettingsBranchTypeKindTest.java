package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketBranchingModelSettingsBranchTypeKindTest
        extends AbstractOpenStringEnumTest<BitbucketBranchingModelSettingsBranchTypeKind> {

    BitbucketBranchingModelSettingsBranchTypeKindTest() {
        super(
                BitbucketBranchingModelSettingsBranchTypeKind.class,
                BitbucketBranchingModelSettingsBranchTypeKind::of,
                BitbucketBranchingModelSettingsBranchTypeKind::value,
                "unknown-value",
                BitbucketBranchingModelSettingsBranchTypeKind.UNRECOGNIZED);
    }
}
