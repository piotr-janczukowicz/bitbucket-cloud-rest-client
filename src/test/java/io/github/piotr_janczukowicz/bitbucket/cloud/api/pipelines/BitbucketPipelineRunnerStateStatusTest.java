package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPipelineRunnerStateStatusTest extends AbstractOpenStringEnumTest<BitbucketPipelineRunnerStateStatus> {

    BitbucketPipelineRunnerStateStatusTest() {
        super(
                BitbucketPipelineRunnerStateStatus.class,
                BitbucketPipelineRunnerStateStatus::of,
                BitbucketPipelineRunnerStateStatus::value,
                "unknown-value",
                BitbucketPipelineRunnerStateStatus.UNRECOGNIZED);
    }
}
