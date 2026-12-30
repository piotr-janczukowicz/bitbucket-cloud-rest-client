package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineStateCompletedErrorNameTest
        extends AbstractOpenStringEnumTest<BitbucketPipelineStateCompletedErrorName> {

    BitbucketPipelineStateCompletedErrorNameTest() {
        super(
                BitbucketPipelineStateCompletedErrorName.class,
                BitbucketPipelineStateCompletedErrorName::of,
                BitbucketPipelineStateCompletedErrorName::value,
                "unknown-value",
                BitbucketPipelineStateCompletedErrorName.UNRECOGNIZED);
    }
}
