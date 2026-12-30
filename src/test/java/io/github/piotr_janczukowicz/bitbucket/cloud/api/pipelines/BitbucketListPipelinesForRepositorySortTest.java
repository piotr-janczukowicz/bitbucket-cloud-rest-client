package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class BitbucketListPipelinesForRepositorySortTest
        extends AbstractClosedStringEnumTest<BitbucketListPipelinesForRepositorySort> {

    BitbucketListPipelinesForRepositorySortTest() {
        super(
                BitbucketListPipelinesForRepositorySort.class,
                BitbucketListPipelinesForRepositorySort::of,
                BitbucketListPipelinesForRepositorySort::value,
                "unknown-value");
    }
}
