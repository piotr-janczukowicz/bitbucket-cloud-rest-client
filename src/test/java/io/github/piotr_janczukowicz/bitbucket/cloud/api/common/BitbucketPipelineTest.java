package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPipelineTest {

    @Test
    void constructor_shouldCopyVariables_whenSourceChanges() {
        final List<BitbucketPipelineVariable> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.pipelineVariable()));
        final BitbucketPipeline value = BitbucketPipelineBuilder.builder(CommonCatalogFixtures.pipeline())
                .variables(source)
                .build();

        source.clear();

        assertThat(value.variables()).isEqualTo(List.of(CommonCatalogFixtures.pipelineVariable()));
    }

    @Test
    void constructor_shouldCopyConfigurationSources_whenSourceChanges() {
        final List<BitbucketPipelineConfigurationSource> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.pipelineConfigurationSource()));
        final BitbucketPipeline value = BitbucketPipelineBuilder.builder(CommonCatalogFixtures.pipeline())
                .configurationSources(source)
                .build();

        source.clear();

        assertThat(value.configurationSources())
                .isEqualTo(List.of(CommonCatalogFixtures.pipelineConfigurationSource()));
    }

    @Test
    void constructor_shouldKeepANullValue_whenAdditionalPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketPipeline value = BitbucketPipelineBuilder.builder(CommonCatalogFixtures.pipeline())
                .additionalProperties(values)
                .build();

        assertThat(value.additionalProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyAdditionalProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final BitbucketPipeline value = BitbucketPipelineBuilder.builder(CommonCatalogFixtures.pipeline())
                .additionalProperties(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.additionalProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketPipeline value = BitbucketPipelineBuilder.builder(CommonCatalogFixtures.pipeline())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }

    @Test
    void constructor_shouldRefuseANamedKey_whenAdditionalPropertiesHoldsType() {
        final BitbucketPipelineBuilder builder = BitbucketPipelineBuilder.builder(CommonCatalogFixtures.pipeline())
                .additionalProperties(Map.of("type", "value"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("type");
    }
}
