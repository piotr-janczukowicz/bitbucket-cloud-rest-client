package io.github.piotr_janczukowicz.bitbucket.cloud.api.ssh;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class BitbucketCreateSshKeyPayloadMappingTest extends BaseMappingTest {

    @Test
    void encode_shouldLeaveOutExpiresOn_whenItIsNull() {
        final BitbucketCreateSshKeyPayload value = BitbucketCreateSshKeyPayloadBuilder.builder(
                        SshCatalogFixtures.createSshKeyPayload())
                .expiresOn(null)
                .build();
        final JsonNode expected = tree("create-ssh-key-payload-expires-on-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenExpiresOnIsAbsent() {
        final BitbucketCreateSshKeyPayload decoded =
                decode("create-ssh-key-payload-expires-on-absent.json", BitbucketCreateSshKeyPayload.class);

        assertThat(decoded.expiresOn()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenExpiresOnIsOfNull() {
        final BitbucketCreateSshKeyPayload value = BitbucketCreateSshKeyPayloadBuilder.builder(
                        SshCatalogFixtures.createSshKeyPayload())
                .expiresOn(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-ssh-key-payload-expires-on-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenExpiresOnIsJsonNull() {
        final BitbucketCreateSshKeyPayload decoded =
                decode("create-ssh-key-payload-expires-on-null.json", BitbucketCreateSshKeyPayload.class);

        assertThat(decoded.expiresOn()).isEqualTo(OptionalNull.ofNull());
    }
}
