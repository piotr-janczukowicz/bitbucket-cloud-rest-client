package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineStateInProgressRunningNameTest
        extends AbstractOpenStringEnumTest<BitbucketPipelineStateInProgressRunningName> {

    BitbucketPipelineStateInProgressRunningNameTest() {
        super(
                BitbucketPipelineStateInProgressRunningName.class,
                BitbucketPipelineStateInProgressRunningName::of,
                BitbucketPipelineStateInProgressRunningName::value,
                "unknown-value",
                BitbucketPipelineStateInProgressRunningName.UNRECOGNIZED);
    }
}
