package io.github.piotr_janczukowicz.bitbucket.cloud.api.commitstatuses;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitStatusState;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.Map;

public final class CommitStatusesCatalogFixtures {

    private CommitStatusesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketCreateBuildStatusForCommitPayload createBuildStatusForCommitPayload() {
        return BitbucketCreateBuildStatusForCommitPayloadBuilder.builder()
                .type("type")
                .links(CommonCatalogFixtures.commitStatusLinks())
                .key("key")
                .refname("refname")
                .url("url")
                .state(BitbucketCommitStatusState.FAILED)
                .name("name")
                .description("description")
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketListCommitStatusesForCommitFilter listCommitStatusesForCommitFilter() {
        return BitbucketListCommitStatusesForCommitFilterBuilder.builder()
                .refname("refname")
                .q("q")
                .sort("sort")
                .build();
    }

    public static BitbucketUpdateBuildStatusForCommitPayload updateBuildStatusForCommitPayload() {
        return BitbucketUpdateBuildStatusForCommitPayloadBuilder.builder()
                .type("type")
                .links(CommonCatalogFixtures.commitStatusLinks())
                .key("key")
                .refname("refname")
                .url("url")
                .state(BitbucketCommitStatusState.FAILED)
                .name("name")
                .description("description")
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .additionalProperties(Map.of())
                .build();
    }
}
