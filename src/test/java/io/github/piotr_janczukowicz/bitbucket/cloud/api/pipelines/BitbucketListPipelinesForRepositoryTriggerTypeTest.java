package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class BitbucketListPipelinesForRepositoryTriggerTypeTest
        extends AbstractClosedStringEnumTest<BitbucketListPipelinesForRepositoryTriggerType> {

    BitbucketListPipelinesForRepositoryTriggerTypeTest() {
        super(
                BitbucketListPipelinesForRepositoryTriggerType.class,
                BitbucketListPipelinesForRepositoryTriggerType::of,
                BitbucketListPipelinesForRepositoryTriggerType::value,
                "unknown-value");
    }
}
