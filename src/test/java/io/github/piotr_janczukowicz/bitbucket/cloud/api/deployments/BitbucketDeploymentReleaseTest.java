package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketDeploymentReleaseTest {

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketDeploymentRelease value = BitbucketDeploymentReleaseBuilder.builder(
                        DeploymentsCatalogFixtures.deploymentRelease())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
