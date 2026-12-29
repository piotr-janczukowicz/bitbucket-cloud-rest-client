package io.github.piotr_janczukowicz.bitbucket.cloud.api.addon;

import java.util.Map;

public final class AddonCatalogFixtures {

    private AddonCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketUpdateInstalledAppPayload updateInstalledAppPayload() {
        return BitbucketUpdateInstalledAppPayloadBuilder.builder()
                .descriptor(Map.of("key", "value"))
                .descriptorUrl("descriptor_url")
                .build();
    }
}
