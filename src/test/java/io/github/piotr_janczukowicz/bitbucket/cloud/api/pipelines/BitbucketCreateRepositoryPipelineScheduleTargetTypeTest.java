package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class BitbucketCreateRepositoryPipelineScheduleTargetTypeTest
        extends AbstractClosedStringEnumTest<BitbucketCreateRepositoryPipelineScheduleTargetType> {

    BitbucketCreateRepositoryPipelineScheduleTargetTypeTest() {
        super(
                BitbucketCreateRepositoryPipelineScheduleTargetType.class,
                BitbucketCreateRepositoryPipelineScheduleTargetType::of,
                BitbucketCreateRepositoryPipelineScheduleTargetType::value,
                "unknown-value");
    }
}
