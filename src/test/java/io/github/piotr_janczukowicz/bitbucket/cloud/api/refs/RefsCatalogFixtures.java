package io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class RefsCatalogFixtures {

    private RefsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketCreateBranchPayload createBranchPayload() {
        return BitbucketCreateBranchPayloadBuilder.builder()
                .name("name")
                .target(createBranchTarget())
                .build();
    }

    public static BitbucketCreateBranchTarget createBranchTarget() {
        return BitbucketCreateBranchTargetBuilder.builder().hash("hash").build();
    }

    public static BitbucketCreateTagPayload createTagPayload() {
        return BitbucketCreateTagPayloadBuilder.builder()
                .type("type")
                .links(CommonCatalogFixtures.tagLinks())
                .name("name")
                .target(CommonCatalogFixtures.commit())
                .message("message")
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .tagger(CommonCatalogFixtures.author())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketListBranchesFilter listBranchesFilter() {
        return BitbucketListBranchesFilterBuilder.builder().q("q").sort("sort").build();
    }

    public static BitbucketListRefsFilter listRefsFilter() {
        return BitbucketListRefsFilterBuilder.builder().q("q").sort("sort").build();
    }

    public static BitbucketListTagsFilter listTagsFilter() {
        return BitbucketListTagsFilterBuilder.builder().q("q").sort("sort").build();
    }

    public static BitbucketPaginatedBranches paginatedBranches() {
        return BitbucketPaginatedBranchesBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(CommonCatalogFixtures.branch()))
                .build();
    }

    public static BitbucketPaginatedRefs paginatedRefs() {
        return BitbucketPaginatedRefsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(CommonCatalogFixtures.branch()))
                .build();
    }

    public static BitbucketPaginatedTags paginatedTags() {
        return BitbucketPaginatedTagsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(CommonCatalogFixtures.tag()))
                .build();
    }
}
