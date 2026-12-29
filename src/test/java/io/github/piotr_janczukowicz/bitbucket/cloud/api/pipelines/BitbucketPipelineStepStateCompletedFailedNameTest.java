package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineStepStateCompletedFailedNameTest
        extends AbstractOpenStringEnumTest<BitbucketPipelineStepStateCompletedFailedName> {

    BitbucketPipelineStepStateCompletedFailedNameTest() {
        super(
                BitbucketPipelineStepStateCompletedFailedName.class,
                BitbucketPipelineStepStateCompletedFailedName::of,
                BitbucketPipelineStepStateCompletedFailedName::value,
                "unknown-value",
                BitbucketPipelineStepStateCompletedFailedName.UNRECOGNIZED);
    }
}
