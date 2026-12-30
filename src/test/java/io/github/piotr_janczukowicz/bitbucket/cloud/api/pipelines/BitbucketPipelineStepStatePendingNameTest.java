package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineStepStatePendingNameTest
        extends AbstractOpenStringEnumTest<BitbucketPipelineStepStatePendingName> {

    BitbucketPipelineStepStatePendingNameTest() {
        super(
                BitbucketPipelineStepStatePendingName.class,
                BitbucketPipelineStepStatePendingName::of,
                BitbucketPipelineStepStatePendingName::value,
                "unknown-value",
                BitbucketPipelineStepStatePendingName.UNRECOGNIZED);
    }
}
