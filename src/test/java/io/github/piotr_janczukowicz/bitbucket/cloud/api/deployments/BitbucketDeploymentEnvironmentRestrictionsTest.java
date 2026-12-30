package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketDeploymentEnvironmentRestrictionsTest {

    @Test
    void constructor_shouldKeepANullValue_whenAdditionalPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketDeploymentEnvironmentRestrictions value =
                BitbucketDeploymentEnvironmentRestrictionsBuilder.builder(
                                DeploymentsCatalogFixtures.deploymentEnvironmentRestrictions())
                        .additionalProperties(values)
                        .build();

        assertThat(value.additionalProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyAdditionalProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final BitbucketDeploymentEnvironmentRestrictions value =
                BitbucketDeploymentEnvironmentRestrictionsBuilder.builder(
                                DeploymentsCatalogFixtures.deploymentEnvironmentRestrictions())
                        .additionalProperties(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.additionalProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketDeploymentEnvironmentRestrictions value =
                BitbucketDeploymentEnvironmentRestrictionsBuilder.builder(
                                DeploymentsCatalogFixtures.deploymentEnvironmentRestrictions())
                        .additionalProperties(null)
                        .build();

        assertThat(value.additionalProperties()).isEmpty();
    }

    @Test
    void constructor_shouldRefuseANamedKey_whenAdditionalPropertiesHoldsAdminOnly() {
        final BitbucketDeploymentEnvironmentRestrictionsBuilder builder =
                BitbucketDeploymentEnvironmentRestrictionsBuilder.builder(
                                DeploymentsCatalogFixtures.deploymentEnvironmentRestrictions())
                        .additionalProperties(Map.of("admin_only", "value"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("admin_only");
    }
}
