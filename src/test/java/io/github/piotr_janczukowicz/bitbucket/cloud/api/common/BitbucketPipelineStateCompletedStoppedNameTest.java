package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineStateCompletedStoppedNameTest
        extends AbstractOpenStringEnumTest<BitbucketPipelineStateCompletedStoppedName> {

    BitbucketPipelineStateCompletedStoppedNameTest() {
        super(
                BitbucketPipelineStateCompletedStoppedName.class,
                BitbucketPipelineStateCompletedStoppedName::of,
                BitbucketPipelineStateCompletedStoppedName::value,
                "unknown-value",
                BitbucketPipelineStateCompletedStoppedName.UNRECOGNIZED);
    }
}
