package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineStateInProgressNameTest
        extends AbstractOpenStringEnumTest<BitbucketPipelineStateInProgressName> {

    BitbucketPipelineStateInProgressNameTest() {
        super(
                BitbucketPipelineStateInProgressName.class,
                BitbucketPipelineStateInProgressName::of,
                BitbucketPipelineStateInProgressName::value,
                "unknown-value",
                BitbucketPipelineStateInProgressName.UNRECOGNIZED);
    }
}
