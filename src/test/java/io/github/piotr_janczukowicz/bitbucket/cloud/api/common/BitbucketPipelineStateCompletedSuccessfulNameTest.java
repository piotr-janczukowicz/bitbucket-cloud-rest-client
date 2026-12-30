package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineStateCompletedSuccessfulNameTest
        extends AbstractOpenStringEnumTest<BitbucketPipelineStateCompletedSuccessfulName> {

    BitbucketPipelineStateCompletedSuccessfulNameTest() {
        super(
                BitbucketPipelineStateCompletedSuccessfulName.class,
                BitbucketPipelineStateCompletedSuccessfulName::of,
                BitbucketPipelineStateCompletedSuccessfulName::value,
                "unknown-value",
                BitbucketPipelineStateCompletedSuccessfulName.UNRECOGNIZED);
    }
}
