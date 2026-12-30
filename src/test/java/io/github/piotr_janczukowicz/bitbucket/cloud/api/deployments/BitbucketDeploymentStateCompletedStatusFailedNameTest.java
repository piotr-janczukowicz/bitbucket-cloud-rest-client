package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketDeploymentStateCompletedStatusFailedNameTest
        extends AbstractOpenStringEnumTest<BitbucketDeploymentStateCompletedStatusFailedName> {

    BitbucketDeploymentStateCompletedStatusFailedNameTest() {
        super(
                BitbucketDeploymentStateCompletedStatusFailedName.class,
                BitbucketDeploymentStateCompletedStatusFailedName::of,
                BitbucketDeploymentStateCompletedStatusFailedName::value,
                "unknown-value",
                BitbucketDeploymentStateCompletedStatusFailedName.UNRECOGNIZED);
    }
}
