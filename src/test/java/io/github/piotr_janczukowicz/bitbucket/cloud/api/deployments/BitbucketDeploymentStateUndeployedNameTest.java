package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketDeploymentStateUndeployedNameTest
        extends AbstractOpenStringEnumTest<BitbucketDeploymentStateUndeployedName> {

    BitbucketDeploymentStateUndeployedNameTest() {
        super(
                BitbucketDeploymentStateUndeployedName.class,
                BitbucketDeploymentStateUndeployedName::of,
                BitbucketDeploymentStateUndeployedName::value,
                "unknown-value",
                BitbucketDeploymentStateUndeployedName.UNRECOGNIZED);
    }
}
