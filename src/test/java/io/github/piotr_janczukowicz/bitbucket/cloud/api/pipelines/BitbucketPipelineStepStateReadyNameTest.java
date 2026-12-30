package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineStepStateReadyNameTest extends AbstractOpenStringEnumTest<BitbucketPipelineStepStateReadyName> {

    BitbucketPipelineStepStateReadyNameTest() {
        super(
                BitbucketPipelineStepStateReadyName.class,
                BitbucketPipelineStepStateReadyName::of,
                BitbucketPipelineStepStateReadyName::value,
                "unknown-value",
                BitbucketPipelineStepStateReadyName.UNRECOGNIZED);
    }
}
