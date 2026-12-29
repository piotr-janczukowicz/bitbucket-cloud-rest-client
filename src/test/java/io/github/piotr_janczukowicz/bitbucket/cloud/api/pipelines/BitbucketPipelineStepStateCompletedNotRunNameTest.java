package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineStepStateCompletedNotRunNameTest
        extends AbstractOpenStringEnumTest<BitbucketPipelineStepStateCompletedNotRunName> {

    BitbucketPipelineStepStateCompletedNotRunNameTest() {
        super(
                BitbucketPipelineStepStateCompletedNotRunName.class,
                BitbucketPipelineStepStateCompletedNotRunName::of,
                BitbucketPipelineStepStateCompletedNotRunName::value,
                "unknown-value",
                BitbucketPipelineStepStateCompletedNotRunName.UNRECOGNIZED);
    }
}
