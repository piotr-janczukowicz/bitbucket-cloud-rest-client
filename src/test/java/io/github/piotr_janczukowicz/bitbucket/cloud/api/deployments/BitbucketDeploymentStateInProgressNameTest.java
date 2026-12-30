package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketDeploymentStateInProgressNameTest
        extends AbstractOpenStringEnumTest<BitbucketDeploymentStateInProgressName> {

    BitbucketDeploymentStateInProgressNameTest() {
        super(
                BitbucketDeploymentStateInProgressName.class,
                BitbucketDeploymentStateInProgressName::of,
                BitbucketDeploymentStateInProgressName::value,
                "unknown-value",
                BitbucketDeploymentStateInProgressName.UNRECOGNIZED);
    }
}
