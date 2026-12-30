package io.github.piotr_janczukowicz.bitbucket.cloud.api.ssh;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class SshCatalogFixtures {

    private SshCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketCreateSshKeyPayload createSshKeyPayload() {
        return BitbucketCreateSshKeyPayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .key("key")
                .comment("comment")
                .label("label")
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsed(Instant.parse("2026-01-01T00:00:00Z"))
                .links(sshAccountKeyLinks())
                .owner(CommonCatalogFixtures.account())
                .expiresOn(OptionalNull.of(Instant.parse("2026-01-01T00:00:00Z")))
                .fingerprint("fingerprint")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketPaginatedSshUserKeys paginatedSshUserKeys() {
        return BitbucketPaginatedSshUserKeysBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(sshAccountKey()))
                .build();
    }

    public static BitbucketSshAccountKey sshAccountKey() {
        return BitbucketSshAccountKeyBuilder.builder()
                .type("type")
                .uuid("uuid")
                .key("key")
                .comment("comment")
                .label("label")
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsed(Instant.parse("2026-01-01T00:00:00Z"))
                .links(sshAccountKeyLinks())
                .owner(CommonCatalogFixtures.account())
                .expiresOn(Instant.parse("2026-01-01T00:00:00Z"))
                .fingerprint("fingerprint")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketSshAccountKeyLinks sshAccountKeyLinks() {
        return BitbucketSshAccountKeyLinksBuilder.builder()
                .self(sshAccountKeyLinksSelf())
                .build();
    }

    public static BitbucketSshAccountKeyLinksSelf sshAccountKeyLinksSelf() {
        return BitbucketSshAccountKeyLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketUpdateSshKeyPayload updateSshKeyPayload() {
        return BitbucketUpdateSshKeyPayloadBuilder.builder()
                .type("type")
                .uuid("uuid")
                .key("key")
                .comment("comment")
                .label("label")
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsed(Instant.parse("2026-01-01T00:00:00Z"))
                .links(sshAccountKeyLinks())
                .owner(CommonCatalogFixtures.account())
                .expiresOn(OptionalNull.of(Instant.parse("2026-01-01T00:00:00Z")))
                .fingerprint("fingerprint")
                .additionalProperties(Map.of())
                .build();
    }
}
