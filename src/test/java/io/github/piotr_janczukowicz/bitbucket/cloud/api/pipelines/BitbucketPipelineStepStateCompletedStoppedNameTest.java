package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineStepStateCompletedStoppedNameTest
        extends AbstractOpenStringEnumTest<BitbucketPipelineStepStateCompletedStoppedName> {

    BitbucketPipelineStepStateCompletedStoppedNameTest() {
        super(
                BitbucketPipelineStepStateCompletedStoppedName.class,
                BitbucketPipelineStepStateCompletedStoppedName::of,
                BitbucketPipelineStepStateCompletedStoppedName::value,
                "unknown-value",
                BitbucketPipelineStepStateCompletedStoppedName.UNRECOGNIZED);
    }
}
