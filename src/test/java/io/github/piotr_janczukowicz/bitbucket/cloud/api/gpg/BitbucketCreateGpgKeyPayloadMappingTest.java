package io.github.piotr_janczukowicz.bitbucket.cloud.api.gpg;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class BitbucketCreateGpgKeyPayloadMappingTest extends BaseMappingTest {

    @Test
    void encode_shouldLeaveOutExpiresOn_whenItIsNull() {
        final BitbucketCreateGpgKeyPayload value = BitbucketCreateGpgKeyPayloadBuilder.builder(
                        GpgCatalogFixtures.createGpgKeyPayload())
                .expiresOn(null)
                .build();
        final JsonNode expected = tree("create-gpg-key-payload-expires-on-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenExpiresOnIsAbsent() {
        final BitbucketCreateGpgKeyPayload decoded =
                decode("create-gpg-key-payload-expires-on-absent.json", BitbucketCreateGpgKeyPayload.class);

        assertThat(decoded.expiresOn()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenExpiresOnIsOfNull() {
        final BitbucketCreateGpgKeyPayload value = BitbucketCreateGpgKeyPayloadBuilder.builder(
                        GpgCatalogFixtures.createGpgKeyPayload())
                .expiresOn(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-gpg-key-payload-expires-on-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenExpiresOnIsJsonNull() {
        final BitbucketCreateGpgKeyPayload decoded =
                decode("create-gpg-key-payload-expires-on-null.json", BitbucketCreateGpgKeyPayload.class);

        assertThat(decoded.expiresOn()).isEqualTo(OptionalNull.ofNull());
    }
}
