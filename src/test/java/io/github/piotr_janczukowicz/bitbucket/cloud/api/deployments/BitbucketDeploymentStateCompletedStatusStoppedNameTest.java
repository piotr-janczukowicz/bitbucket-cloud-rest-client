package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketDeploymentStateCompletedStatusStoppedNameTest
        extends AbstractOpenStringEnumTest<BitbucketDeploymentStateCompletedStatusStoppedName> {

    BitbucketDeploymentStateCompletedStatusStoppedNameTest() {
        super(
                BitbucketDeploymentStateCompletedStatusStoppedName.class,
                BitbucketDeploymentStateCompletedStatusStoppedName::of,
                BitbucketDeploymentStateCompletedStatusStoppedName::value,
                "unknown-value",
                BitbucketDeploymentStateCompletedStatusStoppedName.UNRECOGNIZED);
    }
}
