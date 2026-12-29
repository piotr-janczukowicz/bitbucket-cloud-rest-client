package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class BitbucketCreateRepositoryPipelineScheduleTargetRefTypeTest
        extends AbstractClosedStringEnumTest<BitbucketCreateRepositoryPipelineScheduleTargetRefType> {

    BitbucketCreateRepositoryPipelineScheduleTargetRefTypeTest() {
        super(
                BitbucketCreateRepositoryPipelineScheduleTargetRefType.class,
                BitbucketCreateRepositoryPipelineScheduleTargetRefType::of,
                BitbucketCreateRepositoryPipelineScheduleTargetRefType::value,
                "unknown-value");
    }
}
