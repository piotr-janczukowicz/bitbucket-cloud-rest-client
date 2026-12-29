package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCreateRepositoryRunnerPayloadTest {

    @Test
    void constructor_shouldCopyLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final BitbucketCreateRepositoryRunnerPayload value = BitbucketCreateRepositoryRunnerPayloadBuilder.builder(
                        PipelinesCatalogFixtures.createRepositoryRunnerPayload())
                .labels(source)
                .build();

        source.clear();

        assertThat(value.labels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldKeepANullValue_whenAdditionalPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketCreateRepositoryRunnerPayload value = BitbucketCreateRepositoryRunnerPayloadBuilder.builder(
                        PipelinesCatalogFixtures.createRepositoryRunnerPayload())
                .additionalProperties(values)
                .build();

        assertThat(value.additionalProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyAdditionalProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final BitbucketCreateRepositoryRunnerPayload value = BitbucketCreateRepositoryRunnerPayloadBuilder.builder(
                        PipelinesCatalogFixtures.createRepositoryRunnerPayload())
                .additionalProperties(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.additionalProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketCreateRepositoryRunnerPayload value = BitbucketCreateRepositoryRunnerPayloadBuilder.builder(
                        PipelinesCatalogFixtures.createRepositoryRunnerPayload())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }

    @Test
    void constructor_shouldRefuseANamedKey_whenAdditionalPropertiesHoldsType() {
        final BitbucketCreateRepositoryRunnerPayloadBuilder builder =
                BitbucketCreateRepositoryRunnerPayloadBuilder.builder(
                                PipelinesCatalogFixtures.createRepositoryRunnerPayload())
                        .additionalProperties(Map.of("type", "value"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("type");
    }
}
