package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class BitbucketCreateProjectDeployKeyPayloadMappingTest extends BaseMappingTest {

    @Test
    void encode_shouldLeaveOutLastUsed_whenItIsNull() {
        final BitbucketCreateProjectDeployKeyPayload value = BitbucketCreateProjectDeployKeyPayloadBuilder.builder(
                        DeploymentsCatalogFixtures.createProjectDeployKeyPayload())
                .lastUsed(null)
                .build();
        final JsonNode expected = tree("create-project-deploy-key-payload-last-used-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenLastUsedIsAbsent() {
        final BitbucketCreateProjectDeployKeyPayload decoded = decode(
                "create-project-deploy-key-payload-last-used-absent.json",
                BitbucketCreateProjectDeployKeyPayload.class);

        assertThat(decoded.lastUsed()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenLastUsedIsOfNull() {
        final BitbucketCreateProjectDeployKeyPayload value = BitbucketCreateProjectDeployKeyPayloadBuilder.builder(
                        DeploymentsCatalogFixtures.createProjectDeployKeyPayload())
                .lastUsed(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-project-deploy-key-payload-last-used-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenLastUsedIsJsonNull() {
        final BitbucketCreateProjectDeployKeyPayload decoded = decode(
                "create-project-deploy-key-payload-last-used-null.json", BitbucketCreateProjectDeployKeyPayload.class);

        assertThat(decoded.lastUsed()).isEqualTo(OptionalNull.ofNull());
    }
}
