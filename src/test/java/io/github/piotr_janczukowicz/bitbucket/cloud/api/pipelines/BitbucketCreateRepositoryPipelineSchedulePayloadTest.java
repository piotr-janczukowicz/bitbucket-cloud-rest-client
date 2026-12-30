package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCreateRepositoryPipelineSchedulePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenTargetIsNull() {
        final BitbucketCreateRepositoryPipelineSchedulePayloadBuilder builder =
                BitbucketCreateRepositoryPipelineSchedulePayloadBuilder.builder(
                                PipelinesCatalogFixtures.createRepositoryPipelineSchedulePayload())
                        .target(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("target");
    }

    @Test
    void constructor_shouldRefuseNull_whenCronPatternIsNull() {
        final BitbucketCreateRepositoryPipelineSchedulePayloadBuilder builder =
                BitbucketCreateRepositoryPipelineSchedulePayloadBuilder.builder(
                                PipelinesCatalogFixtures.createRepositoryPipelineSchedulePayload())
                        .cronPattern(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("cronPattern");
    }

    @Test
    void constructor_shouldKeepANullValue_whenAdditionalPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketCreateRepositoryPipelineSchedulePayload value =
                BitbucketCreateRepositoryPipelineSchedulePayloadBuilder.builder(
                                PipelinesCatalogFixtures.createRepositoryPipelineSchedulePayload())
                        .additionalProperties(values)
                        .build();

        assertThat(value.additionalProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyAdditionalProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final BitbucketCreateRepositoryPipelineSchedulePayload value =
                BitbucketCreateRepositoryPipelineSchedulePayloadBuilder.builder(
                                PipelinesCatalogFixtures.createRepositoryPipelineSchedulePayload())
                        .additionalProperties(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.additionalProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketCreateRepositoryPipelineSchedulePayload value =
                BitbucketCreateRepositoryPipelineSchedulePayloadBuilder.builder(
                                PipelinesCatalogFixtures.createRepositoryPipelineSchedulePayload())
                        .additionalProperties(null)
                        .build();

        assertThat(value.additionalProperties()).isEmpty();
    }

    @Test
    void constructor_shouldRefuseANamedKey_whenAdditionalPropertiesHoldsType() {
        final BitbucketCreateRepositoryPipelineSchedulePayloadBuilder builder =
                BitbucketCreateRepositoryPipelineSchedulePayloadBuilder.builder(
                                PipelinesCatalogFixtures.createRepositoryPipelineSchedulePayload())
                        .additionalProperties(Map.of("type", "value"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("type");
    }
}
