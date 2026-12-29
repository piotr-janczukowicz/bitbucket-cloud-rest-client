package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketRepositoryInheritanceStateTest {

    @Test
    void constructor_shouldLeaveOverrideSettingsNull_whenOverrideSettingsIsNull() {
        final BitbucketRepositoryInheritanceState value = BitbucketRepositoryInheritanceStateBuilder.builder(
                        RepositoriesCatalogFixtures.repositoryInheritanceState())
                .overrideSettings(null)
                .build();

        assertThat(value.overrideSettings()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenOverrideSettingsHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketRepositoryInheritanceState value = BitbucketRepositoryInheritanceStateBuilder.builder(
                        RepositoriesCatalogFixtures.repositoryInheritanceState())
                .overrideSettings(values)
                .build();

        assertThat(value.overrideSettings()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyOverrideSettings_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final BitbucketRepositoryInheritanceState value = BitbucketRepositoryInheritanceStateBuilder.builder(
                        RepositoriesCatalogFixtures.repositoryInheritanceState())
                .overrideSettings(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.overrideSettings()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldKeepANullValue_whenAdditionalPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketRepositoryInheritanceState value = BitbucketRepositoryInheritanceStateBuilder.builder(
                        RepositoriesCatalogFixtures.repositoryInheritanceState())
                .additionalProperties(values)
                .build();

        assertThat(value.additionalProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyAdditionalProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final BitbucketRepositoryInheritanceState value = BitbucketRepositoryInheritanceStateBuilder.builder(
                        RepositoriesCatalogFixtures.repositoryInheritanceState())
                .additionalProperties(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.additionalProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketRepositoryInheritanceState value = BitbucketRepositoryInheritanceStateBuilder.builder(
                        RepositoriesCatalogFixtures.repositoryInheritanceState())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }

    @Test
    void constructor_shouldRefuseANamedKey_whenAdditionalPropertiesHoldsType() {
        final BitbucketRepositoryInheritanceStateBuilder builder = BitbucketRepositoryInheritanceStateBuilder.builder(
                        RepositoriesCatalogFixtures.repositoryInheritanceState())
                .additionalProperties(Map.of("type", "value"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("type");
    }
}
