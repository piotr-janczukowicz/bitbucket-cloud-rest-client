package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineRefTargetRefTypeTest extends AbstractOpenStringEnumTest<BitbucketPipelineRefTargetRefType> {

    BitbucketPipelineRefTargetRefTypeTest() {
        super(
                BitbucketPipelineRefTargetRefType.class,
                BitbucketPipelineRefTargetRefType::of,
                BitbucketPipelineRefTargetRefType::value,
                "unknown-value",
                BitbucketPipelineRefTargetRefType.UNRECOGNIZED);
    }
}
