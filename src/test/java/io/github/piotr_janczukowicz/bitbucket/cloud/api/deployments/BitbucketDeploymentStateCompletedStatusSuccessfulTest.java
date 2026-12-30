package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketDeploymentStateCompletedStatusSuccessfulTest {

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketDeploymentStateCompletedStatusSuccessful value =
                BitbucketDeploymentStateCompletedStatusSuccessfulBuilder.builder(
                                DeploymentsCatalogFixtures.deploymentStateCompletedStatusSuccessful())
                        .additionalProperties(null)
                        .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
