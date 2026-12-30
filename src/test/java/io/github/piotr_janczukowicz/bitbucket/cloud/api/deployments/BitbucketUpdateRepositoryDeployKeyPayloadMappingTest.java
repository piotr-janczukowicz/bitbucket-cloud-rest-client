package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class BitbucketUpdateRepositoryDeployKeyPayloadMappingTest extends BaseMappingTest {

    @Test
    void encode_shouldLeaveOutLastUsed_whenItIsNull() {
        final BitbucketUpdateRepositoryDeployKeyPayload value =
                BitbucketUpdateRepositoryDeployKeyPayloadBuilder.builder(
                                DeploymentsCatalogFixtures.updateRepositoryDeployKeyPayload())
                        .lastUsed(null)
                        .build();
        final JsonNode expected = tree("update-repository-deploy-key-payload-last-used-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenLastUsedIsAbsent() {
        final BitbucketUpdateRepositoryDeployKeyPayload decoded = decode(
                "update-repository-deploy-key-payload-last-used-absent.json",
                BitbucketUpdateRepositoryDeployKeyPayload.class);

        assertThat(decoded.lastUsed()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenLastUsedIsOfNull() {
        final BitbucketUpdateRepositoryDeployKeyPayload value =
                BitbucketUpdateRepositoryDeployKeyPayloadBuilder.builder(
                                DeploymentsCatalogFixtures.updateRepositoryDeployKeyPayload())
                        .lastUsed(OptionalNull.ofNull())
                        .build();
        final JsonNode expected = tree("update-repository-deploy-key-payload-last-used-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenLastUsedIsJsonNull() {
        final BitbucketUpdateRepositoryDeployKeyPayload decoded = decode(
                "update-repository-deploy-key-payload-last-used-null.json",
                BitbucketUpdateRepositoryDeployKeyPayload.class);

        assertThat(decoded.lastUsed()).isEqualTo(OptionalNull.ofNull());
    }
}
