package io.github.piotr_janczukowicz.bitbucket.cloud.api.addon;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class AddonCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenUpdateInstalledAppPayloadIsCopied() {
        final BitbucketUpdateInstalledAppPayload fixture = AddonCatalogFixtures.updateInstalledAppPayload();

        assertThat(BitbucketUpdateInstalledAppPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
