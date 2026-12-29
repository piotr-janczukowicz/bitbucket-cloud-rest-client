package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineStateCompletedExpiredNameTest
        extends AbstractOpenStringEnumTest<BitbucketPipelineStateCompletedExpiredName> {

    BitbucketPipelineStateCompletedExpiredNameTest() {
        super(
                BitbucketPipelineStateCompletedExpiredName.class,
                BitbucketPipelineStateCompletedExpiredName::of,
                BitbucketPipelineStateCompletedExpiredName::value,
                "unknown-value",
                BitbucketPipelineStateCompletedExpiredName.UNRECOGNIZED);
    }
}
