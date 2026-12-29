package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineStepStateCompletedNameTest
        extends AbstractOpenStringEnumTest<BitbucketPipelineStepStateCompletedName> {

    BitbucketPipelineStepStateCompletedNameTest() {
        super(
                BitbucketPipelineStepStateCompletedName.class,
                BitbucketPipelineStepStateCompletedName::of,
                BitbucketPipelineStepStateCompletedName::value,
                "unknown-value",
                BitbucketPipelineStepStateCompletedName.UNRECOGNIZED);
    }
}
