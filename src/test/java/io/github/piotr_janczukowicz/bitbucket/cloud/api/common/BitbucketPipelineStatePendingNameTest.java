package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineStatePendingNameTest extends AbstractOpenStringEnumTest<BitbucketPipelineStatePendingName> {

    BitbucketPipelineStatePendingNameTest() {
        super(
                BitbucketPipelineStatePendingName.class,
                BitbucketPipelineStatePendingName::of,
                BitbucketPipelineStatePendingName::value,
                "unknown-value",
                BitbucketPipelineStatePendingName.UNRECOGNIZED);
    }
}
