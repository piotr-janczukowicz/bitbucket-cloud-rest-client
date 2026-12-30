package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketDeploymentEnvironmentTypeTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final BitbucketDeploymentEnvironmentTypeBuilder builder = BitbucketDeploymentEnvironmentTypeBuilder.builder(
                        DeploymentsCatalogFixtures.deploymentEnvironmentType())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldKeepANullValue_whenAdditionalPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketDeploymentEnvironmentType value = BitbucketDeploymentEnvironmentTypeBuilder.builder(
                        DeploymentsCatalogFixtures.deploymentEnvironmentType())
                .additionalProperties(values)
                .build();

        assertThat(value.additionalProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyAdditionalProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final BitbucketDeploymentEnvironmentType value = BitbucketDeploymentEnvironmentTypeBuilder.builder(
                        DeploymentsCatalogFixtures.deploymentEnvironmentType())
                .additionalProperties(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.additionalProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketDeploymentEnvironmentType value = BitbucketDeploymentEnvironmentTypeBuilder.builder(
                        DeploymentsCatalogFixtures.deploymentEnvironmentType())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }

    @Test
    void constructor_shouldRefuseANamedKey_whenAdditionalPropertiesHoldsName() {
        final BitbucketDeploymentEnvironmentTypeBuilder builder = BitbucketDeploymentEnvironmentTypeBuilder.builder(
                        DeploymentsCatalogFixtures.deploymentEnvironmentType())
                .additionalProperties(Map.of("name", "value"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("name");
    }
}
