package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineStateCompletedFailedNameTest
        extends AbstractOpenStringEnumTest<BitbucketPipelineStateCompletedFailedName> {

    BitbucketPipelineStateCompletedFailedNameTest() {
        super(
                BitbucketPipelineStateCompletedFailedName.class,
                BitbucketPipelineStateCompletedFailedName::of,
                BitbucketPipelineStateCompletedFailedName::value,
                "unknown-value",
                BitbucketPipelineStateCompletedFailedName.UNRECOGNIZED);
    }
}
