package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class BitbucketCreateRepositoryDeployKeyPayloadMappingTest extends BaseMappingTest {

    @Test
    void encode_shouldLeaveOutLastUsed_whenItIsNull() {
        final BitbucketCreateRepositoryDeployKeyPayload value =
                BitbucketCreateRepositoryDeployKeyPayloadBuilder.builder(
                                DeploymentsCatalogFixtures.createRepositoryDeployKeyPayload())
                        .lastUsed(null)
                        .build();
        final JsonNode expected = tree("create-repository-deploy-key-payload-last-used-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenLastUsedIsAbsent() {
        final BitbucketCreateRepositoryDeployKeyPayload decoded = decode(
                "create-repository-deploy-key-payload-last-used-absent.json",
                BitbucketCreateRepositoryDeployKeyPayload.class);

        assertThat(decoded.lastUsed()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenLastUsedIsOfNull() {
        final BitbucketCreateRepositoryDeployKeyPayload value =
                BitbucketCreateRepositoryDeployKeyPayloadBuilder.builder(
                                DeploymentsCatalogFixtures.createRepositoryDeployKeyPayload())
                        .lastUsed(OptionalNull.ofNull())
                        .build();
        final JsonNode expected = tree("create-repository-deploy-key-payload-last-used-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenLastUsedIsJsonNull() {
        final BitbucketCreateRepositoryDeployKeyPayload decoded = decode(
                "create-repository-deploy-key-payload-last-used-null.json",
                BitbucketCreateRepositoryDeployKeyPayload.class);

        assertThat(decoded.lastUsed()).isEqualTo(OptionalNull.ofNull());
    }
}
