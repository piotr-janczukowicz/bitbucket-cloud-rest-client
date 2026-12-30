package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineStepStatePendingStageNameTest
        extends AbstractOpenStringEnumTest<BitbucketPipelineStepStatePendingStageName> {

    BitbucketPipelineStepStatePendingStageNameTest() {
        super(
                BitbucketPipelineStepStatePendingStageName.class,
                BitbucketPipelineStepStatePendingStageName::of,
                BitbucketPipelineStepStatePendingStageName::value,
                "unknown-value",
                BitbucketPipelineStepStatePendingStageName.UNRECOGNIZED);
    }
}
