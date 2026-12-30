package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineStateInProgressPausedNameTest
        extends AbstractOpenStringEnumTest<BitbucketPipelineStateInProgressPausedName> {

    BitbucketPipelineStateInProgressPausedNameTest() {
        super(
                BitbucketPipelineStateInProgressPausedName.class,
                BitbucketPipelineStateInProgressPausedName::of,
                BitbucketPipelineStateInProgressPausedName::value,
                "unknown-value",
                BitbucketPipelineStateInProgressPausedName.UNRECOGNIZED);
    }
}
