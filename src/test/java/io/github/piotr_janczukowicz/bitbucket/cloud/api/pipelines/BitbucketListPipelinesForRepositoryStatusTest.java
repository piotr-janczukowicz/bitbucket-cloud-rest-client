package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class BitbucketListPipelinesForRepositoryStatusTest
        extends AbstractClosedStringEnumTest<BitbucketListPipelinesForRepositoryStatus> {

    BitbucketListPipelinesForRepositoryStatusTest() {
        super(
                BitbucketListPipelinesForRepositoryStatus.class,
                BitbucketListPipelinesForRepositoryStatus::of,
                BitbucketListPipelinesForRepositoryStatus::value,
                "unknown-value");
    }
}
