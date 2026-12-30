package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import java.util.List;
import java.util.Map;

public final class BranchRestrictionsCatalogFixtures {

    private BranchRestrictionsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketBranchRestriction branchRestriction() {
        return BitbucketBranchRestrictionBuilder.builder()
                .type("type")
                .links(branchRestrictionLinks())
                .id(3_000_000_000L)
                .kind(BitbucketBranchRestrictionKind.PUSH)
                .branchMatchKind(BitbucketBranchRestrictionBranchMatchKind.BRANCHING_MODEL)
                .branchType(BitbucketBranchRestrictionBranchType.FEATURE)
                .pattern("pattern")
                .pipelinesSourceBranches(List.of("pipelines_source_branch"))
                .value(1)
                .users(List.of(CommonCatalogFixtures.account()))
                .groups(List.of(CommonCatalogFixtures.group()))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketBranchRestrictionLinks branchRestrictionLinks() {
        return BitbucketBranchRestrictionLinksBuilder.builder()
                .self(branchRestrictionLinksSelf())
                .build();
    }

    public static BitbucketBranchRestrictionLinksSelf branchRestrictionLinksSelf() {
        return BitbucketBranchRestrictionLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCreateBranchRestrictionRulePayload createBranchRestrictionRulePayload() {
        return BitbucketCreateBranchRestrictionRulePayloadBuilder.builder()
                .type("type")
                .links(branchRestrictionLinks())
                .id(3_000_000_000L)
                .kind(BitbucketBranchRestrictionKind.PUSH)
                .branchMatchKind(BitbucketBranchRestrictionBranchMatchKind.BRANCHING_MODEL)
                .branchType(BitbucketBranchRestrictionBranchType.FEATURE)
                .pattern("pattern")
                .pipelinesSourceBranches(List.of("pipelines_source_branch"))
                .value(1)
                .users(List.of(CommonCatalogFixtures.account()))
                .groups(List.of(CommonCatalogFixtures.group()))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketListBranchRestrictionsFilter listBranchRestrictionsFilter() {
        return BitbucketListBranchRestrictionsFilterBuilder.builder()
                .kind("kind")
                .pattern("pattern")
                .build();
    }

    public static BitbucketPaginatedBranchRestrictions paginatedBranchRestrictions() {
        return BitbucketPaginatedBranchRestrictionsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(branchRestriction()))
                .build();
    }

    public static BitbucketUpdateBranchRestrictionRulePayload updateBranchRestrictionRulePayload() {
        return BitbucketUpdateBranchRestrictionRulePayloadBuilder.builder()
                .type("type")
                .links(branchRestrictionLinks())
                .id(3_000_000_000L)
                .kind(BitbucketBranchRestrictionKind.PUSH)
                .branchMatchKind(BitbucketBranchRestrictionBranchMatchKind.BRANCHING_MODEL)
                .branchType(BitbucketBranchRestrictionBranchType.FEATURE)
                .pattern("pattern")
                .pipelinesSourceBranches(List.of("pipelines_source_branch"))
                .value(1)
                .users(List.of(CommonCatalogFixtures.account()))
                .groups(List.of(CommonCatalogFixtures.group()))
                .additionalProperties(Map.of())
                .build();
    }
}
