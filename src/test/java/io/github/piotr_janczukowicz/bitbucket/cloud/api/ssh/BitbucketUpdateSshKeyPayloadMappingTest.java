package io.github.piotr_janczukowicz.bitbucket.cloud.api.ssh;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class BitbucketUpdateSshKeyPayloadMappingTest extends BaseMappingTest {

    @Test
    void encode_shouldLeaveOutExpiresOn_whenItIsNull() {
        final BitbucketUpdateSshKeyPayload value = BitbucketUpdateSshKeyPayloadBuilder.builder(
                        SshCatalogFixtures.updateSshKeyPayload())
                .expiresOn(null)
                .build();
        final JsonNode expected = tree("update-ssh-key-payload-expires-on-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenExpiresOnIsAbsent() {
        final BitbucketUpdateSshKeyPayload decoded =
                decode("update-ssh-key-payload-expires-on-absent.json", BitbucketUpdateSshKeyPayload.class);

        assertThat(decoded.expiresOn()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenExpiresOnIsOfNull() {
        final BitbucketUpdateSshKeyPayload value = BitbucketUpdateSshKeyPayloadBuilder.builder(
                        SshCatalogFixtures.updateSshKeyPayload())
                .expiresOn(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-ssh-key-payload-expires-on-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenExpiresOnIsJsonNull() {
        final BitbucketUpdateSshKeyPayload decoded =
                decode("update-ssh-key-payload-expires-on-null.json", BitbucketUpdateSshKeyPayload.class);

        assertThat(decoded.expiresOn()).isEqualTo(OptionalNull.ofNull());
    }
}
