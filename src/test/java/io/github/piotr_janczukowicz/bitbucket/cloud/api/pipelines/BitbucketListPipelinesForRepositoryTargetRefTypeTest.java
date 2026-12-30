package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class BitbucketListPipelinesForRepositoryTargetRefTypeTest
        extends AbstractClosedStringEnumTest<BitbucketListPipelinesForRepositoryTargetRefType> {

    BitbucketListPipelinesForRepositoryTargetRefTypeTest() {
        super(
                BitbucketListPipelinesForRepositoryTargetRefType.class,
                BitbucketListPipelinesForRepositoryTargetRefType::of,
                BitbucketListPipelinesForRepositoryTargetRefType::value,
                "unknown-value");
    }
}
