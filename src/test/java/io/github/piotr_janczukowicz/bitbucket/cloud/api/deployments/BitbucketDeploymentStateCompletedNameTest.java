package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketDeploymentStateCompletedNameTest
        extends AbstractOpenStringEnumTest<BitbucketDeploymentStateCompletedName> {

    BitbucketDeploymentStateCompletedNameTest() {
        super(
                BitbucketDeploymentStateCompletedName.class,
                BitbucketDeploymentStateCompletedName::of,
                BitbucketDeploymentStateCompletedName::value,
                "unknown-value",
                BitbucketDeploymentStateCompletedName.UNRECOGNIZED);
    }
}
