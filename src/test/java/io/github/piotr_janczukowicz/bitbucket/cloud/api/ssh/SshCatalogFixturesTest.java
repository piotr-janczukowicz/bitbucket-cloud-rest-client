package io.github.piotr_janczukowicz.bitbucket.cloud.api.ssh;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SshCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreateSshKeyPayloadIsCopied() {
        final BitbucketCreateSshKeyPayload fixture = SshCatalogFixtures.createSshKeyPayload();

        assertThat(BitbucketCreateSshKeyPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedSshUserKeysIsCopied() {
        final BitbucketPaginatedSshUserKeys fixture = SshCatalogFixtures.paginatedSshUserKeys();

        assertThat(BitbucketPaginatedSshUserKeysBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSshAccountKeyIsCopied() {
        final BitbucketSshAccountKey fixture = SshCatalogFixtures.sshAccountKey();

        assertThat(BitbucketSshAccountKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSshAccountKeyLinksIsCopied() {
        final BitbucketSshAccountKeyLinks fixture = SshCatalogFixtures.sshAccountKeyLinks();

        assertThat(BitbucketSshAccountKeyLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSshAccountKeyLinksSelfIsCopied() {
        final BitbucketSshAccountKeyLinksSelf fixture = SshCatalogFixtures.sshAccountKeyLinksSelf();

        assertThat(BitbucketSshAccountKeyLinksSelfBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateSshKeyPayloadIsCopied() {
        final BitbucketUpdateSshKeyPayload fixture = SshCatalogFixtures.updateSshKeyPayload();

        assertThat(BitbucketUpdateSshKeyPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
