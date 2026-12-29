package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineStepStateInProgressNameTest
        extends AbstractOpenStringEnumTest<BitbucketPipelineStepStateInProgressName> {

    BitbucketPipelineStepStateInProgressNameTest() {
        super(
                BitbucketPipelineStepStateInProgressName.class,
                BitbucketPipelineStepStateInProgressName::of,
                BitbucketPipelineStepStateInProgressName::value,
                "unknown-value",
                BitbucketPipelineStepStateInProgressName.UNRECOGNIZED);
    }
}
