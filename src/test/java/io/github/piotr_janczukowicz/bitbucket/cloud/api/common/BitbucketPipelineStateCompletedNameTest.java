package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineStateCompletedNameTest extends AbstractOpenStringEnumTest<BitbucketPipelineStateCompletedName> {

    BitbucketPipelineStateCompletedNameTest() {
        super(
                BitbucketPipelineStateCompletedName.class,
                BitbucketPipelineStateCompletedName::of,
                BitbucketPipelineStateCompletedName::value,
                "unknown-value",
                BitbucketPipelineStateCompletedName.UNRECOGNIZED);
    }
}
