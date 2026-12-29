package io.github.piotr_janczukowicz.bitbucket.cloud.api.addon;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketUpdateInstalledAppPayloadTest {

    @Test
    void constructor_shouldLeaveDescriptorNull_whenDescriptorIsNull() {
        final BitbucketUpdateInstalledAppPayload value = BitbucketUpdateInstalledAppPayloadBuilder.builder(
                        AddonCatalogFixtures.updateInstalledAppPayload())
                .descriptor(null)
                .build();

        assertThat(value.descriptor()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenDescriptorHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketUpdateInstalledAppPayload value = BitbucketUpdateInstalledAppPayloadBuilder.builder(
                        AddonCatalogFixtures.updateInstalledAppPayload())
                .descriptor(values)
                .build();

        assertThat(value.descriptor()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyDescriptor_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final BitbucketUpdateInstalledAppPayload value = BitbucketUpdateInstalledAppPayloadBuilder.builder(
                        AddonCatalogFixtures.updateInstalledAppPayload())
                .descriptor(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.descriptor()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
