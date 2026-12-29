package io.github.piotr_janczukowicz.bitbucket.cloud.api.gpg;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GpgCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreateGpgKeyPayloadIsCopied() {
        final BitbucketCreateGpgKeyPayload fixture = GpgCatalogFixtures.createGpgKeyPayload();

        assertThat(BitbucketCreateGpgKeyPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGpgAccountKeyIsCopied() {
        final BitbucketGpgAccountKey fixture = GpgCatalogFixtures.gpgAccountKey();

        assertThat(BitbucketGpgAccountKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGpgAccountKeyLinksIsCopied() {
        final BitbucketGpgAccountKeyLinks fixture = GpgCatalogFixtures.gpgAccountKeyLinks();

        assertThat(BitbucketGpgAccountKeyLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGpgAccountKeyLinksSelfIsCopied() {
        final BitbucketGpgAccountKeyLinksSelf fixture = GpgCatalogFixtures.gpgAccountKeyLinksSelf();

        assertThat(BitbucketGpgAccountKeyLinksSelfBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedGpgUserKeysIsCopied() {
        final BitbucketPaginatedGpgUserKeys fixture = GpgCatalogFixtures.paginatedGpgUserKeys();

        assertThat(BitbucketPaginatedGpgUserKeysBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
