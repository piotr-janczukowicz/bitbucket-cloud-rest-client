package io.github.piotr_janczukowicz.bitbucket.cloud.api.gpg;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class GpgCatalogFixtures {

    private GpgCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketCreateGpgKeyPayload createGpgKeyPayload() {
        return BitbucketCreateGpgKeyPayloadBuilder.builder()
                .type("type")
                .owner(CommonCatalogFixtures.account())
                .key("key")
                .keyId("key_id")
                .fingerprint("fingerprint")
                .parentFingerprint("parent_fingerprint")
                .name("name")
                .expiresOn(OptionalNull.of(Instant.parse("2026-01-01T00:00:00Z")))
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .addedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsed(Instant.parse("2026-01-01T00:00:00Z"))
                .subkeys(List.of(gpgAccountKey()))
                .links(gpgAccountKeyLinks())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketGpgAccountKey gpgAccountKey() {
        return BitbucketGpgAccountKeyBuilder.builder()
                .type("type")
                .owner(CommonCatalogFixtures.account())
                .key("key")
                .keyId("key_id")
                .fingerprint("fingerprint")
                .parentFingerprint("parent_fingerprint")
                .name("name")
                .expiresOn(Instant.parse("2026-01-01T00:00:00Z"))
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .addedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsed(Instant.parse("2026-01-01T00:00:00Z"))
                .subkeys(List.of())
                .links(gpgAccountKeyLinks())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketGpgAccountKeyLinks gpgAccountKeyLinks() {
        return BitbucketGpgAccountKeyLinksBuilder.builder()
                .self(gpgAccountKeyLinksSelf())
                .build();
    }

    public static BitbucketGpgAccountKeyLinksSelf gpgAccountKeyLinksSelf() {
        return BitbucketGpgAccountKeyLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketPaginatedGpgUserKeys paginatedGpgUserKeys() {
        return BitbucketPaginatedGpgUserKeysBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(gpgAccountKey()))
                .build();
    }
}
