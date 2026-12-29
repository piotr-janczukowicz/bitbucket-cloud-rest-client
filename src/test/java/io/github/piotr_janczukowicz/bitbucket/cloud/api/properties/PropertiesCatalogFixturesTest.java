package io.github.piotr_janczukowicz.bitbucket.cloud.api.properties;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PropertiesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenApplicationPropertyIsCopied() {
        final BitbucketApplicationProperty fixture = PropertiesCatalogFixtures.applicationProperty();

        assertThat(BitbucketApplicationPropertyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCommitHostedPropertyValuePayloadIsCopied() {
        final BitbucketUpdateCommitHostedPropertyValuePayload fixture =
                PropertiesCatalogFixtures.updateCommitHostedPropertyValuePayload();

        assertThat(BitbucketUpdateCommitHostedPropertyValuePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdatePullRequestHostedPropertyValuePayloadIsCopied() {
        final BitbucketUpdatePullRequestHostedPropertyValuePayload fixture =
                PropertiesCatalogFixtures.updatePullRequestHostedPropertyValuePayload();

        assertThat(BitbucketUpdatePullRequestHostedPropertyValuePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryHostedPropertyValuePayloadIsCopied() {
        final BitbucketUpdateRepositoryHostedPropertyValuePayload fixture =
                PropertiesCatalogFixtures.updateRepositoryHostedPropertyValuePayload();

        assertThat(BitbucketUpdateRepositoryHostedPropertyValuePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateUserHostedPropertyValuePayloadIsCopied() {
        final BitbucketUpdateUserHostedPropertyValuePayload fixture =
                PropertiesCatalogFixtures.updateUserHostedPropertyValuePayload();

        assertThat(BitbucketUpdateUserHostedPropertyValuePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
