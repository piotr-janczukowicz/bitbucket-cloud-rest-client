package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineStepStateCompletedSuccessfulNameTest
        extends AbstractOpenStringEnumTest<BitbucketPipelineStepStateCompletedSuccessfulName> {

    BitbucketPipelineStepStateCompletedSuccessfulNameTest() {
        super(
                BitbucketPipelineStepStateCompletedSuccessfulName.class,
                BitbucketPipelineStepStateCompletedSuccessfulName::of,
                BitbucketPipelineStepStateCompletedSuccessfulName::value,
                "unknown-value",
                BitbucketPipelineStepStateCompletedSuccessfulName.UNRECOGNIZED);
    }
}
