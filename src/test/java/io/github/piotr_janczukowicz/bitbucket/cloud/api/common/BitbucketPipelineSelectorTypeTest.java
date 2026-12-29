package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineSelectorTypeTest extends AbstractOpenStringEnumTest<BitbucketPipelineSelectorType> {

    BitbucketPipelineSelectorTypeTest() {
        super(
                BitbucketPipelineSelectorType.class,
                BitbucketPipelineSelectorType::of,
                BitbucketPipelineSelectorType::value,
                "unknown-value",
                BitbucketPipelineSelectorType.UNRECOGNIZED);
    }
}
