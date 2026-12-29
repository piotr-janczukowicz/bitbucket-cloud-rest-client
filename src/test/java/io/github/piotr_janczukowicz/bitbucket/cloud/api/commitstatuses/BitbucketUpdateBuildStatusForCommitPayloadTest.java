package io.github.piotr_janczukowicz.bitbucket.cloud.api.commitstatuses;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketUpdateBuildStatusForCommitPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final BitbucketUpdateBuildStatusForCommitPayloadBuilder builder =
                BitbucketUpdateBuildStatusForCommitPayloadBuilder.builder(
                                CommitStatusesCatalogFixtures.updateBuildStatusForCommitPayload())
                        .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }

    @Test
    void constructor_shouldRefuseNull_whenStateIsNull() {
        final BitbucketUpdateBuildStatusForCommitPayloadBuilder builder =
                BitbucketUpdateBuildStatusForCommitPayloadBuilder.builder(
                                CommitStatusesCatalogFixtures.updateBuildStatusForCommitPayload())
                        .state(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("state");
    }

    @Test
    void constructor_shouldKeepANullValue_whenAdditionalPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketUpdateBuildStatusForCommitPayload value =
                BitbucketUpdateBuildStatusForCommitPayloadBuilder.builder(
                                CommitStatusesCatalogFixtures.updateBuildStatusForCommitPayload())
                        .additionalProperties(values)
                        .build();

        assertThat(value.additionalProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyAdditionalProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key2", nested));
        final BitbucketUpdateBuildStatusForCommitPayload value =
                BitbucketUpdateBuildStatusForCommitPayloadBuilder.builder(
                                CommitStatusesCatalogFixtures.updateBuildStatusForCommitPayload())
                        .additionalProperties(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.additionalProperties()).isEqualTo(Map.of("key2", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketUpdateBuildStatusForCommitPayload value =
                BitbucketUpdateBuildStatusForCommitPayloadBuilder.builder(
                                CommitStatusesCatalogFixtures.updateBuildStatusForCommitPayload())
                        .additionalProperties(null)
                        .build();

        assertThat(value.additionalProperties()).isEmpty();
    }

    @Test
    void constructor_shouldRefuseANamedKey_whenAdditionalPropertiesHoldsType() {
        final BitbucketUpdateBuildStatusForCommitPayloadBuilder builder =
                BitbucketUpdateBuildStatusForCommitPayloadBuilder.builder(
                                CommitStatusesCatalogFixtures.updateBuildStatusForCommitPayload())
                        .additionalProperties(Map.of("type", "value"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("type");
    }
}
