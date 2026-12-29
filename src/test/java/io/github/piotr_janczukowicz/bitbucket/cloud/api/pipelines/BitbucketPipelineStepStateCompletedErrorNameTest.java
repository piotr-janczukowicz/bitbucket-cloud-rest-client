package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineStepStateCompletedErrorNameTest
        extends AbstractOpenStringEnumTest<BitbucketPipelineStepStateCompletedErrorName> {

    BitbucketPipelineStepStateCompletedErrorNameTest() {
        super(
                BitbucketPipelineStepStateCompletedErrorName.class,
                BitbucketPipelineStepStateCompletedErrorName::of,
                BitbucketPipelineStepStateCompletedErrorName::value,
                "unknown-value",
                BitbucketPipelineStepStateCompletedErrorName.UNRECOGNIZED);
    }
}
