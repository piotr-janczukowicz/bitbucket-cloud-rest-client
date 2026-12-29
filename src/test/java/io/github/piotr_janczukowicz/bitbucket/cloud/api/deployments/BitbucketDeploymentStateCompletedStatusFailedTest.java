package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketDeploymentStateCompletedStatusFailedTest {

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketDeploymentStateCompletedStatusFailed value =
                BitbucketDeploymentStateCompletedStatusFailedBuilder.builder(
                                DeploymentsCatalogFixtures.deploymentStateCompletedStatusFailed())
                        .additionalProperties(null)
                        .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
