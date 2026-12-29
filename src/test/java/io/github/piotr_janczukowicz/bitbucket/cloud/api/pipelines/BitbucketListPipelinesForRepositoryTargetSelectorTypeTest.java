package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class BitbucketListPipelinesForRepositoryTargetSelectorTypeTest
        extends AbstractClosedStringEnumTest<BitbucketListPipelinesForRepositoryTargetSelectorType> {

    BitbucketListPipelinesForRepositoryTargetSelectorTypeTest() {
        super(
                BitbucketListPipelinesForRepositoryTargetSelectorType.class,
                BitbucketListPipelinesForRepositoryTargetSelectorType::of,
                BitbucketListPipelinesForRepositoryTargetSelectorType::value,
                "unknown-value");
    }
}
