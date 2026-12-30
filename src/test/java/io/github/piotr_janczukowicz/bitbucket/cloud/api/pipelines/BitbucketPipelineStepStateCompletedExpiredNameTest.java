package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineStepStateCompletedExpiredNameTest
        extends AbstractOpenStringEnumTest<BitbucketPipelineStepStateCompletedExpiredName> {

    BitbucketPipelineStepStateCompletedExpiredNameTest() {
        super(
                BitbucketPipelineStepStateCompletedExpiredName.class,
                BitbucketPipelineStepStateCompletedExpiredName::of,
                BitbucketPipelineStepStateCompletedExpiredName::value,
                "unknown-value",
                BitbucketPipelineStepStateCompletedExpiredName.UNRECOGNIZED);
    }
}
