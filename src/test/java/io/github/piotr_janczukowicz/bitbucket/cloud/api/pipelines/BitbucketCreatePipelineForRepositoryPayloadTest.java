package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineConfigurationSource;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineVariable;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCreatePipelineForRepositoryPayloadTest {

    @Test
    void constructor_shouldCopyVariables_whenSourceChanges() {
        final List<BitbucketPipelineVariable> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.pipelineVariable()));
        final BitbucketCreatePipelineForRepositoryPayload value =
                BitbucketCreatePipelineForRepositoryPayloadBuilder.builder(
                                PipelinesCatalogFixtures.createPipelineForRepositoryPayload())
                        .variables(source)
                        .build();

        source.clear();

        assertThat(value.variables()).isEqualTo(List.of(CommonCatalogFixtures.pipelineVariable()));
    }

    @Test
    void constructor_shouldCopyConfigurationSources_whenSourceChanges() {
        final List<BitbucketPipelineConfigurationSource> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.pipelineConfigurationSource()));
        final BitbucketCreatePipelineForRepositoryPayload value =
                BitbucketCreatePipelineForRepositoryPayloadBuilder.builder(
                                PipelinesCatalogFixtures.createPipelineForRepositoryPayload())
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

        final BitbucketCreatePipelineForRepositoryPayload value =
                BitbucketCreatePipelineForRepositoryPayloadBuilder.builder(
                                PipelinesCatalogFixtures.createPipelineForRepositoryPayload())
                        .additionalProperties(values)
                        .build();

        assertThat(value.additionalProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyAdditionalProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final BitbucketCreatePipelineForRepositoryPayload value =
                BitbucketCreatePipelineForRepositoryPayloadBuilder.builder(
                                PipelinesCatalogFixtures.createPipelineForRepositoryPayload())
                        .additionalProperties(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.additionalProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketCreatePipelineForRepositoryPayload value =
                BitbucketCreatePipelineForRepositoryPayloadBuilder.builder(
                                PipelinesCatalogFixtures.createPipelineForRepositoryPayload())
                        .additionalProperties(null)
                        .build();

        assertThat(value.additionalProperties()).isEmpty();
    }

    @Test
    void constructor_shouldRefuseANamedKey_whenAdditionalPropertiesHoldsType() {
        final BitbucketCreatePipelineForRepositoryPayloadBuilder builder =
                BitbucketCreatePipelineForRepositoryPayloadBuilder.builder(
                                PipelinesCatalogFixtures.createPipelineForRepositoryPayload())
                        .additionalProperties(Map.of("type", "value"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("type");
    }
}
