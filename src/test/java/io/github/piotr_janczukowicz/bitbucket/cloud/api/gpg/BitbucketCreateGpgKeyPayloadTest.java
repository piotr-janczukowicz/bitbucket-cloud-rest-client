package io.github.piotr_janczukowicz.bitbucket.cloud.api.gpg;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCreateGpgKeyPayloadTest {

    @Test
    void constructor_shouldLeaveSubkeysNull_whenSubkeysIsNull() {
        final BitbucketCreateGpgKeyPayload value = BitbucketCreateGpgKeyPayloadBuilder.builder(
                        GpgCatalogFixtures.createGpgKeyPayload())
                .subkeys(null)
                .build();

        assertThat(value.subkeys()).isNull();
    }

    @Test
    void constructor_shouldCopySubkeys_whenSourceChanges() {
        final List<BitbucketGpgAccountKey> source = new ArrayList<>(List.of(GpgCatalogFixtures.gpgAccountKey()));
        final BitbucketCreateGpgKeyPayload value = BitbucketCreateGpgKeyPayloadBuilder.builder(
                        GpgCatalogFixtures.createGpgKeyPayload())
                .subkeys(source)
                .build();

        source.clear();

        assertThat(value.subkeys()).isEqualTo(List.of(GpgCatalogFixtures.gpgAccountKey()));
    }

    @Test
    void constructor_shouldKeepANullValue_whenAdditionalPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketCreateGpgKeyPayload value = BitbucketCreateGpgKeyPayloadBuilder.builder(
                        GpgCatalogFixtures.createGpgKeyPayload())
                .additionalProperties(values)
                .build();

        assertThat(value.additionalProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyAdditionalProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key2", nested));
        final BitbucketCreateGpgKeyPayload value = BitbucketCreateGpgKeyPayloadBuilder.builder(
                        GpgCatalogFixtures.createGpgKeyPayload())
                .additionalProperties(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.additionalProperties()).isEqualTo(Map.of("key2", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketCreateGpgKeyPayload value = BitbucketCreateGpgKeyPayloadBuilder.builder(
                        GpgCatalogFixtures.createGpgKeyPayload())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }

    @Test
    void constructor_shouldRefuseANamedKey_whenAdditionalPropertiesHoldsType() {
        final BitbucketCreateGpgKeyPayloadBuilder builder = BitbucketCreateGpgKeyPayloadBuilder.builder(
                        GpgCatalogFixtures.createGpgKeyPayload())
                .additionalProperties(Map.of("type", "value"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("type");
    }
}
