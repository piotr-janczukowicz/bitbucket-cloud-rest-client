package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketDeploymentStateCompletedStatusSuccessfulNameTest
        extends AbstractOpenStringEnumTest<BitbucketDeploymentStateCompletedStatusSuccessfulName> {

    BitbucketDeploymentStateCompletedStatusSuccessfulNameTest() {
        super(
                BitbucketDeploymentStateCompletedStatusSuccessfulName.class,
                BitbucketDeploymentStateCompletedStatusSuccessfulName::of,
                BitbucketDeploymentStateCompletedStatusSuccessfulName::value,
                "unknown-value",
                BitbucketDeploymentStateCompletedStatusSuccessfulName.UNRECOGNIZED);
    }
}
